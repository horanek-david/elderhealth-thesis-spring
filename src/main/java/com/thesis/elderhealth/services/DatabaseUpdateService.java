package com.thesis.elderhealth.services;

import java.io.StringReader;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import com.opencsv.CSVReader;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReaderBuilder;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.thesis.elderhealth.models.Medicine;
import com.thesis.elderhealth.repository.MedicineRepository;

@Service
public class DatabaseUpdateService {

    private final WebClient webClient;
    private final MedicineRepository medicineRepository;

    public DatabaseUpdateService(@Qualifier("ogyeiWebClient") WebClient webClient,
            MedicineRepository medicineRepository) {
        this.webClient = webClient;
        this.medicineRepository = medicineRepository;
    }

    @Scheduled(cron = "0 0 3 * * MON", zone = "Europe/Budapest")
    public void downloadMedicineCSV() {
        byte[] bites = webClient.get()
                .uri("https://ogyei.gov.hu/generalt_listak/tk_lista.csv")
                .retrieve()
                .bodyToMono(byte[].class)
                .block();

        if (bites == null || bites.length == 0) {
            throw new IllegalStateException("Üres fájl érkezett.");
        }

        String raw = new String(bites, java.nio.charset.Charset.forName("Windows-1250"));
        
        String cleaned = raw
                .replace("\uFEFF", "")
                .replace('\u00A0', ' ')
                .replace("\u2007", " ")
                .replace("\u202F", " ")
                .replace("\u200B", "")
                .trim();

        Map<String, Integer> headerIndex = new HashMap<>();
        long lineNo = 0;
        String[] actualRow = null;

        try (CSVReader csvReader = new CSVReaderBuilder(new StringReader(cleaned))
                .withCSVParser(new CSVParserBuilder()
                        .withSeparator(';')
                        .withQuoteChar('"')
                        .build())
                .build()) {

            String[] headerNames = csvReader.readNext();
            if (headerNames == null)
                throw new RuntimeException("Üres CSV!");

            for (int i = 0; i < headerNames.length; i++) {
                headerIndex.put(headerNames[i].trim(), i);
            }

            System.out.println(headerIndex);

            String[] values;
            while ((values = csvReader.readNext()) != null) {
                // ezt egy belső try/catch be, hogy ne álljon meg csak dobja a rossz sort
                try {

                    lineNo++;
                    actualRow = values;

                    boolean allEmpty = true;
                    for (String s : values)
                        if (!s.trim().isEmpty())
                            allEmpty = false;
                    if (allEmpty)
                        continue;

                    String nev = values[headerIndex.get("Név")];
                    LocalDate tk_datum = convertToDate(values[headerIndex.get("TK dátum")]);
                    String tk_szam = values[headerIndex.get("TK-szám")];
                    String kiszereles = values[headerIndex.get("Kiszerelés")];
                    String csomagolas_reszletezese = values[headerIndex.get("Csomagolás részletezése")];
                    String inn = values[headerIndex.get("INN")];
                    String atckod = values[headerIndex.get("ATC kód 1/ATC kód 2")];
                    String forg_eng_jog = values[headerIndex.get("Forg_Eng_Jog")];
                    String kiadhatosag = values[headerIndex.get("Kiadhatóság")];
                    String kiadalcsop = values[headerIndex.get("Kiad_alcsop")];
                    boolean biztonsagi_elem = convertToBoolean(values[headerIndex.get("Biztonsági elemek")]);
                    boolean veglegminta = convertToBoolean(values[headerIndex.get("véglegminta")]);
                    boolean alaki_hiba = convertToBoolean(values[headerIndex.get("alaki hiba")]);
                    boolean termekhiannyal_erintett = convertToBoolean(
                            values[headerIndex.get("termékhiánnyal érintett")]);

                    var optional = medicineRepository.findByTkSzam(tk_szam);
                    if (optional.isEmpty()) {
                        Medicine newRecord = new Medicine(tk_szam, nev, kiszereles,
                                csomagolas_reszletezese, inn,
                                atckod, forg_eng_jog, kiadhatosag,
                                kiadalcsop, biztonsagi_elem, tk_datum, veglegminta, alaki_hiba,
                                termekhiannyal_erintett);
                        medicineRepository.save(newRecord);
                        System.out.println("New record ID: " + lineNo + ", TKSZAM: " + tk_szam +
                                ", NEV: " + nev);
                        continue;
                    }

                    Medicine db = optional.get();
                    boolean changed = false;

                    if (!db.getName().equals(nev)) {
                        changed = true;
                        System.out.println("Name change: " + "|" + db.getName() + "| ==> |" + nev + "|");
                    }
                    if (!db.getPackaging().equals(kiszereles)) {
                        changed = true;
                        System.out.println("Kiszereles change: " + "|" + db.getPackaging() + "| ==> |" + kiszereles + "|");
                    }
                    if (!db.getPackagingDetails().equals(csomagolas_reszletezese)) {
                        changed = true;
                        System.out.println("Csomgresz change: " + "|" + db.getPackagingDetails() + "| ==> |" + csomagolas_reszletezese + "|");
                    }
                    if (!db.getInn().equals(inn)) {
                        changed = true;
                        System.out.println("INN change: " + "|" + db.getInn() + "| ==> |" + inn + "|");
                    }
                    if (!db.getAtcCodes().equals(atckod)) {
                        changed = true;
                        System.out.println("ATC change: " + "|" + db.getAtcCodes() + "| ==> |" + atckod + "|");
                    }
                    if (!db.getDistributor().equals(forg_eng_jog)) {
                        changed = true;
                        System.out.println("Distr change: " + "|" + db.getDistributor() + "| ==> |" + forg_eng_jog + "|");
                    }
                    if (!db.getDispensingStatus().equals(kiadhatosag)) {
                        changed = true;
                        System.out.println("Dispensin change: " + "|" + db.getDispensingStatus() + "| ==> |" + kiadhatosag + "|");
                    }
                    if (db.getSafetyFeatures() != biztonsagi_elem) {
                        changed = true;
                        System.out.println("Safety change: " + "|" + db.getSafetyFeatures() + "| ==> |" + biztonsagi_elem + "|");
                    }
                    if (db.getTkDate() == null ? tk_datum != null : !db.getTkDate().equals(tk_datum)) {
                        changed = true;
                        System.out.println("TkDate change: " + "|" + db.getTkDate() + "| ==> |" + tk_datum + "|");
                    }
                    if (db.getReferenceSample() != veglegminta) {
                        changed = true;
                        System.out.println("ReferenceS change: " + "|" + db.getReferenceSample() + "| ==> |" + veglegminta + "|");
                    }
                    if (db.getAppearanceDefect() != alaki_hiba) {
                        changed = true;
                        System.out.println("AppearanceD change: " + "|" + db.getAppearanceDefect() + "| ==> |" + alaki_hiba + "|");
                    }
                    if (db.getAffectedBy() != termekhiannyal_erintett) {
                        changed = true;
                        System.out.println("Affected change: " + "|" + db.getAffectedBy() + "| ==> |" + termekhiannyal_erintett + "|");
                    }

                    if (changed) {
                        Medicine updateRecord = new Medicine(db.getId(), tk_szam, nev, kiszereles, csomagolas_reszletezese, inn, atckod, 
                                forg_eng_jog, kiadhatosag, kiadalcsop, biztonsagi_elem, tk_datum, veglegminta, alaki_hiba, termekhiannyal_erintett);
                        medicineRepository.save(updateRecord);
                        System.out.println("Same record ID: " + lineNo + ", TKSZAM: " + tk_szam + ", NEV: " + nev);
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println("Hibás sor: " + Arrays.toString(actualRow));
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private boolean convertToBoolean(String value) {
        return value == "igen";
    }

    private LocalDate convertToDate(String value) {
        try {
            return LocalDate.parse(value.substring(0, 10));
        } catch (Exception e) {
            return null;
        }
    }

}
