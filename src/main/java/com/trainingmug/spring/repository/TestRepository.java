package com.trainingmug.spring.repository;

import com.trainingmug.spring.util.CsvParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TestRepository {

    CsvParser csvParser;

    @Autowired
    public TestRepository(CsvParser csvParser) {
        this.csvParser = csvParser;
    }
}
