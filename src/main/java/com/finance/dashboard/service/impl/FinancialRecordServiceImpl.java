package com.finance.dashboard.service.impl;

import com.finance.dashboard.dto.FinancialRecordDto;
import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.exception.ResourceNotFoundException;
import com.finance.dashboard.repository.FinancialRecordRepository;
import com.finance.dashboard.service.FinancialRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class FinancialRecordServiceImpl implements FinancialRecordService {

    private final FinancialRecordRepository repository;

    @Autowired
    public FinancialRecordServiceImpl(FinancialRecordRepository repository) {
        this.repository = repository;
    }

    @Override
    public FinancialRecordDto.Response createRecord(FinancialRecordDto.Request request, String createdBy) {
        FinancialRecord record = FinancialRecord.builder()
                .amount(request.getAmount())
                .type(request.getType())
                .category(request.getCategory())
                .transactionDate(request.getTransactionDate())
                .description(request.getDescription())
                .createdBy(createdBy)
                .isDeleted(false)
                .build();
        return toResponse(repository.save(record));
    }

    @Override
    public FinancialRecordDto.Response updateRecord(Long id, FinancialRecordDto.Request request) {
        FinancialRecord record = findActive(id);
        record.setAmount(request.getAmount());
        record.setType(request.getType());
        record.setCategory(request.getCategory());
        record.setTransactionDate(request.getTransactionDate());
        record.setDescription(request.getDescription());
        return toResponse(repository.save(record));
    }

    @Override
    public FinancialRecordDto.Response getRecordById(Long id) {
        return toResponse(findActive(id));
    }

    @Override
    public Page<FinancialRecordDto.Response> getAllRecords(
            FinancialRecord.RecordType type, String category,
            LocalDate startDate, LocalDate endDate,
            String search, Pageable pageable) {
        return repository.findWithFilters(type, category, startDate, endDate, search, pageable)
                .map(this::toResponse);
    }

    @Override
    public void deleteRecord(Long id) {
        FinancialRecord record = findActive(id);
        record.setIsDeleted(true);
        repository.save(record);
    }

    private FinancialRecord findActive(Long id) {
        return repository.findById(id)
                .filter(r -> !r.getIsDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Record not found with id: " + id));
    }

    private FinancialRecordDto.Response toResponse(FinancialRecord r) {
        return FinancialRecordDto.Response.builder()
                .id(r.getId())
                .amount(r.getAmount())
                .type(r.getType())
                .category(r.getCategory())
                .transactionDate(r.getTransactionDate())
                .description(r.getDescription())
                .createdBy(r.getCreatedBy())
                .createdAt(r.getCreatedAt())
                .updatedAt(r.getUpdatedAt())
                .build();
    }
}
