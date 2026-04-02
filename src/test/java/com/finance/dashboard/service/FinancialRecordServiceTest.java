package com.finance.dashboard.service;

import com.finance.dashboard.dto.FinancialRecordDto;
import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.exception.ResourceNotFoundException;
import com.finance.dashboard.repository.FinancialRecordRepository;
import com.finance.dashboard.service.impl.FinancialRecordServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FinancialRecordServiceTest {

    @Mock FinancialRecordRepository repository;
    @InjectMocks FinancialRecordServiceImpl service;

    private FinancialRecord record;

    @BeforeEach
    void setUp() {
        record = FinancialRecord.builder()
                .id(1L).amount(BigDecimal.valueOf(500))
                .type(FinancialRecord.RecordType.INCOME)
                .category("Salary").transactionDate(LocalDate.now())
                .isDeleted(false).build();
    }

    @Test
    void createRecord_success() {
        FinancialRecordDto.Request req = new FinancialRecordDto.Request();
        req.setAmount(BigDecimal.valueOf(500)); req.setType(FinancialRecord.RecordType.INCOME);
        req.setCategory("Salary"); req.setTransactionDate(LocalDate.now());

        when(repository.save(any())).thenReturn(record);
        FinancialRecordDto.Response res = service.createRecord(req, "alice@test.com");
        assertThat(res.getAmount()).isEqualByComparingTo("500");
    }

    @Test
    void getRecordById_notFound_throws() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.getRecordById(99L)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void deleteRecord_softDeletes() {
        when(repository.findById(1L)).thenReturn(Optional.of(record));
        when(repository.save(any())).thenReturn(record);
        service.deleteRecord(1L);
        verify(repository).save(argThat(r -> r.getIsDeleted()));
    }

    @Test
    void deleteRecord_alreadyDeleted_throws() {
        record.setIsDeleted(true);
        when(repository.findById(1L)).thenReturn(Optional.of(record));
        assertThatThrownBy(() -> service.deleteRecord(1L)).isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void getAllRecords_returnsPaged() {
        when(repository.findWithFilters(any(), any(), any(), any(), any(), any()))
                .thenReturn(new PageImpl<>(List.of(record)));
        var page = service.getAllRecords(null, null, null, null, null, PageRequest.of(0, 10));
        assertThat(page.getContent()).hasSize(1);
    }
}
