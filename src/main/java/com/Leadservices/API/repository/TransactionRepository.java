package com.Leadservices.API.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Leadservices.API.entity.Transaction;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t JOIN t.userMasterEntity u " +
           "WHERE t.transactionOn >= :fromDate " +
           "AND t.transactionOn < :toDate " +
           "AND (:kamId IS NULL OR u.asmId = :kamId)")
    Page<Transaction> findFilteredTransactions(Date fromDate, Date toDate, String kamId, Pageable pageable);
    
    Optional<Transaction> findByTransactionId(Long transactionId);
    
    @Query("SELECT t FROM Transaction t " +
           "WHERE t.partner IS NOT NULL AND t.employee IS NOT NULL")
    Page<Transaction> findCmsTransactions(Pageable pageable);
    
    @Query("SELECT COALESCE(SUM(t.tranAmount), 0) FROM Transaction t " +
           "WHERE t.partner.id = :partnerId AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE")
    Double getTodayTotalByPartner(@Param("partnerId") Long partnerId);
    
    @Query("SELECT COALESCE(SUM(t.tranAmount), 0) FROM Transaction t " +
           "WHERE t.employee.id = :employeeId AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE")
    Double getTodayTotalByEmployee(@Param("employeeId") Long employeeId);
    
    @Query("SELECT COALESCE(SUM(t.tranAmount), 0) FROM Transaction t " +
           "WHERE t.userMasterEntity.userid = :userId AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE")
    Double getTodayTotalByUser(@Param("userId") Long userId);
    
    @Query("SELECT e.id, e.name, COALESCE(SUM(t.tranAmount), 0) " +
           "FROM Transaction t JOIN t.employee e " +
           "WHERE t.partner.id = :partnerId AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE " +
           "GROUP BY e.id, e.name")
    List<Object[]> getEmployeeTotalsForPartner(@Param("partnerId") Long partnerId);
    
    @Query("SELECT COALESCE(SUM(t.tranAmount), 0), COUNT(t) " +
           "FROM Transaction t " +
           "WHERE t.userMasterEntity.userid = :userId " +
           "AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE")
    List<Object[]> getTodayTotalAndCountByUser(@Param("userId") Long userId);
    
    @Query("SELECT COALESCE(SUM(t.tranAmount), 0), COUNT(t) " +
           "FROM Transaction t " +
           "WHERE t.partner.id = :partnerId " +
           "AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE")
    List<Object[]> getTodayTotalAndCountByPartner(@Param("partnerId") Long partnerId);
    
    @Query("SELECT COALESCE(SUM(t.tranAmount), 0), COUNT(t) " +
           "FROM Transaction t " +
           "WHERE t.employee.id = :employeeId " +
           "AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE")
    List<Object[]> getTodayTotalAndCountByEmployee(@Param("employeeId") Long employeeId);
    
    @Query("SELECT e.id, e.name, COALESCE(SUM(t.tranAmount), 0), COUNT(t) " +
           "FROM Transaction t JOIN t.employee e " +
           "WHERE t.partner.id = :partnerId " +
           "AND t.status = 'COMPLETED' " +
           "AND CAST(t.createdAt AS date) = CURRENT_DATE " +
           "GROUP BY e.id, e.name")
    List<Object[]> getEmployeeTotalsAndCountsForPartner(@Param("partnerId") Long partnerId);
}