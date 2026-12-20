
package com.ClaimFlow.ClaimCore.service;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

public class ClientDataLoader {

    public void loadClientFile() throws IOException {

        Path inputFile = Path.of(
                System.getProperty("user.home"),
                "Downloads",
                "AMT_MEMBERS_17NOV.csv"
        );

        Path reportFile = Path.of(
                System.getProperty("user.home"),
                "Downloads",
                "AMT_MEMBERS_17NOV_row_report.csv"
        );

        Set<String> memberIds = new HashSet<>();

        long loaded = 0;
        long corrected = 0;
        long leftOut = 0;

        try (Reader reader = Files.newBufferedReader(inputFile);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreEmptyLines(true)
                     .get()
                     .parse(reader);

             Writer writer = Files.newBufferedWriter(reportFile);
             CSVPrinter printer = new CSVPrinter(
                     writer,
                     CSVFormat.DEFAULT.builder()
                             .setHeader("ROW_NUMBER", "MEMBER_ID",
                                     "STATUS", "REASON")
                             .get())) {

            for (CSVRecord record : parser) {

                String memberId = record.get("MEMBER_ID").trim();

                String status;
                String reason = "";

                if (memberId.isEmpty()) {

                    status = "left out";
                    reason = "Missing MEMBER_ID";
                    leftOut++;

                } else {

                    if (!memberIds.add(memberId)) {
                        reason = "Duplicate MEMBER_ID - review required";
                    }

                    status = "loaded";
                    loaded++;
                }

                printer.printRecord(
                        record.getRecordNumber() + 1,
                        memberId,
                        status,
                        reason
                );
            }
        }

        System.out.println("Report generated: " + reportFile);
        System.out.println("Loaded: " + loaded);
        System.out.println("Corrected: " + corrected);
        System.out.println("Left out: " + leftOut);
        System.out.println("Total: " + (loaded + corrected + leftOut));
    }

    public static void main(String[] args) throws IOException {

        ClientDataLoader loader = new ClientDataLoader();
        loader.loadClientFile();
    }
}
