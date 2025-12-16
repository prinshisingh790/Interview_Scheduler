package com.interview.scheduler.repository;

import com.interview.scheduler.model.Interviewer;
import com.interview.scheduler.model.InterviewerAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface InterviewerAvailabilityRepository extends JpaRepository<InterviewerAvailability, Long> {
    List<InterviewerAvailability> findByInterviewer(Interviewer interviewer);
    
    @Query("SELECT ia FROM InterviewerAvailability ia " +
           "WHERE ia.interviewer = :interviewer AND ia.dayOfWeek = :dayOfWeek " +
           "AND ia.isActive = true")
    List<InterviewerAvailability> findByInterviewerAndDayOfWeek(
        @Param("interviewer") Interviewer interviewer,
        @Param("dayOfWeek") int dayOfWeek
    );
    
    @Query("SELECT ia FROM InterviewerAvailability ia " +
           "WHERE ia.interviewer.id = :interviewerId AND ia.dayOfWeek = :dayOfWeek " +
           "AND ia.isActive = true")
    List<InterviewerAvailability> findByInterviewerIdAndDayOfWeek(
        @Param("interviewerId") Long interviewerId,
        @Param("dayOfWeek") int dayOfWeek
    );
    
    @Query("SELECT ia FROM InterviewerAvailability ia " +
           "WHERE ia.interviewer.id = :interviewerId AND ia.isActive = true")
    List<InterviewerAvailability> findActiveByInterviewerId(@Param("interviewerId") Long interviewerId);
}
