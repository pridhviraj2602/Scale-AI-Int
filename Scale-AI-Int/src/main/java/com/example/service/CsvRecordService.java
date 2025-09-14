package com.example.service;

import com.example.model.CsvModelRecord;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CsvRecordService {

    private final List<CsvModelRecord> records = new ArrayList<>();

    public List<CsvModelRecord> getAllRecords() {
        return new ArrayList<>(records);
    }

    public CsvModelRecord addRecord(CsvModelRecord record) {
        records.add(record);
        return record;
    }

    public CsvModelRecord getRecord(int index) {
        if (index < 0 || index >= records.size()) {
            return null;
        }
        return records.get(index);
    }

    public CsvModelRecord updateRecord(int index, CsvModelRecord updatedRecord) {
        if (index < 0 || index >= records.size()) {
            return null;
        }
        records.set(index, updatedRecord);
        return updatedRecord;
    }

    public boolean deleteRecord(int index) {
        if (index < 0 || index >= records.size()) {
            return false;
        }
        records.remove(index);
        return true;
    }
}
