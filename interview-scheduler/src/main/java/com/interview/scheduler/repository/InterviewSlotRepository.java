package com.interview.scheduler.repository;

import com.interview.scheduler.model.InterviewSlot;
import com.interview.scheduler.model.InterviewerAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.persistence.LockModeType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InterviewSlotRepository extends JpaRepository<InterviewSlot, Long> {
    
    List<InterviewSlot> findByInterviewerAvailability(InterviewerAvailability availability);
    
    @Query("SELECT s FROM InterviewSlot s " +
           "WHERE s.interviewerAvailability.interviewer.id = :interviewerId " +
           "AND s.date BETWEEN :startDate AND :endDate " +
           "AND s.status = 'AVAILABLE' " +
           "AND s.availableSlots > 0 " +
           "ORDER BY s.startTime")
    List<InterviewSlot> findAvailableSlotsByInterviewerAndDateRange(
        @Param("interviewerId") Long interviewerId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    @Query("SELECT s FROM InterviewSlot s " +
           "WHERE s.date BETWEEN :startDate AND :endDate " +
           "AND s.status = 'AVAILABLE' " +
           "AND s.availableSlots > 0 " +
           "ORDER BY s.startTime")
    List<InterviewSlot> findAvailableSlotsByDateRange(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM InterviewSlot s WHERE s.id = :id")
    Optional<InterviewSlot> findByIdForUpdate(@Param("id") Long id);
    
    @Query("SELECT s FROM InterviewSlot s " +
           "WHERE s.interviewerAvailability.interviewer.id = :interviewerId " +
           "AND s.startTime >= :startTime AND s.endTime <= :endTime")
    List<InterviewSlot> findByInterviewerAndTimeRange(
        @Param("interviewerId") Long interviewerId,
        @Param("startTime") LocalDateTime startTime,
        @Param("endTime") LocalDateTime endTime
    );
}
