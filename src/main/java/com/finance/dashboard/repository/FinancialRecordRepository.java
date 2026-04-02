package com.finance.dashboard.repository;

import com.finance.dashboard.entity.FinancialRecord;
import com.finance.dashboard.entity.FinancialRecord.RecordType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    // Filtered paginated query
    @Query("""
        SELECT r FROM FinancialRecord r
        WHERE r.isDeleted = false
          AND (:type IS NULL OR r.type = :type)
          AND (:category IS NULL OR r.category = :category)
          AND (:startDate IS NULL OR r.transactionDate >= :startDate)
          AND (:endDate IS NULL OR r.transactionDate <= :endDate)
          AND (:search IS NULL OR LOWER(r.description) LIKE LOWER(CONCAT('%', :search, '%')))
        """)
    Page<FinancialRecord> findWithFilters(
            @Param("type") RecordType type,
            @Param("category") String category,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("search") String search,
            Pageable pageable);

    @Query("SELECT COALESCE(SUM(r.amount), 0) FROM FinancialRecord r WHERE r.isDeleted = false AND r.type = :type")
    BigDecimal sumByType(@Param("type") RecordType type);

    @Query("SELECT r.category, SUM(r.amount) FROM FinancialRecord r WHERE r.isDeleted = false GROUP BY r.category")
    List<Object[]> sumByCategory();

    @Query("""
        SELECT FUNCTION('DATE_FORMAT', r.transactionDate, '%Y-%m'), SUM(r.amount)
        FROM FinancialRecord r
        WHERE r.isDeleted = false
        GROUP BY FUNCTION('DATE_FORMAT', r.transactionDate, '%Y-%m')
        ORDER BY FUNCTION('DATE_FORMAT', r.transactionDate, '%Y-%m') DESC
        """)
    List<Object[]> monthlyTrends();

    @Query("""
        SELECT FUNCTION('YEARWEEK', r.transactionDate, 1), SUM(r.amount)
        FROM FinancialRecord r
        WHERE r.isDeleted = false
        GROUP BY FUNCTION('YEARWEEK', r.transactionDate, 1)
        ORDER BY FUNCTION('YEARWEEK', r.transactionDate, 1) DESC
        """)
    List<Object[]> weeklyTrends();

    @Query("SELECT r FROM FinancialRecord r WHERE r.isDeleted = false ORDER BY r.transactionDate DESC")
    List<FinancialRecord> findRecentTransactions(Pageable pageable);
}
