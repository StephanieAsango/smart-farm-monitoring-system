package com.smartfarm.storage;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * In-memory record store for Smart Farm Monitoring and Management System (SFMMS).
 */
public class FarmDatabase {

    public static final class RecordEntry {
        private final LocalDateTime timestamp;
        private final String category;
        private final String details;

        public RecordEntry(LocalDateTime timestamp, String category, String details) {
            this.timestamp = timestamp;
            this.category = category;
            this.details = details;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public String getCategory() {
            return category;
        }

        public String getDetails() {
            return details;
        }

        @Override
        public String toString() {
            return "[" + timestamp + "] (" + category + ") " + details;
        }
    }

    private final List<RecordEntry> records = new ArrayList<>();

    public void saveRecord(String details) {
        saveRecord("GENERAL", details);
    }

    public void saveRecord(String category, String details) {
        String cleanCategory = (category == null || category.isBlank()) ? "GENERAL" : category.trim();
        String cleanDetails = (details == null) ? "" : details.trim();
        records.add(new RecordEntry(LocalDateTime.now(), cleanCategory, cleanDetails));
    }

    public List<RecordEntry> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public void displayRecords() {
        if (records.isEmpty()) {
            System.out.println("No farm monitoring records stored yet.");
            return;
        }
        System.out.println("\n===== STORED FARM RECORDS (" + records.size() + ") =====");
        for (int i = 0; i < records.size(); i++) {
            System.out.println((i + 1) + ". " + records.get(i));
        }
        System.out.println("==========================================");
    }

    public void clearRecords() {
        records.clear();
    }
}