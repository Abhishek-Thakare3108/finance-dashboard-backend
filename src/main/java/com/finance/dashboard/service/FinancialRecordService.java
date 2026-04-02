package com.finance.dashboard.service;

import com.finance.dashboard.dto.FinancialRecordDto;
import com.finance.dashboard.entity.FinancialRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface FinancialRecordService {
    FinancialRecordDto.Response createRecord(FinancialRecordDto.Request request, String createdBy);
    FinancialRecordDto.Response updateRecord(Long id, FinancialRecordDto.Request request);
    FinancialRecordDto.Response getRecordById(Long id);
    Page<FinancialRecordDto.Response> getAllRecords(
            FinancialRecord.RecordType type, String category,
            LocalDate startDate, LocalDate endDate,
            String search, Pageable pageable);
    void deleteRecord(Long id);
}
