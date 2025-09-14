package com.example.controller;

import com.example.model.CsvModelRecord;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/csv-records")
public class CsvRecordController {

    private final List<CsvModelRecord> records = new ArrayList<>();

    @GetMapping
    public List<CsvModelRecord> getAllRecords() {
        return records;
    }

    @PostMapping
    public ResponseEntity<CsvModelRecord> addRecord(@RequestBody CsvModelRecord record) {
        records.add(record);
        return new ResponseEntity<>(record, HttpStatus.CREATED);
    }

    @GetMapping("/{index}")
    public ResponseEntity<CsvModelRecord> getRecord(@PathVariable int index) {
        if (index < 0 || index >= records.size()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(records.get(index), HttpStatus.OK);
    }

    @PutMapping("/{index}")
    public ResponseEntity<CsvModelRecord> updateRecord(@PathVariable int index, @RequestBody CsvModelRecord updatedRecord) {
        if (index < 0 || index >= records.size()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        records.set(index, updatedRecord);
        return new ResponseEntity<>(updatedRecord, HttpStatus.OK);
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deleteRecord(@PathVariable int index) {
        if (index < 0 || index >= records.size()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        records.remove(index);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
