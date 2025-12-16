package com.interview.scheduler.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "interview_bookings",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_slot_candidate",
        columnNames = {"interview_slot_id", "candidate_id"}
    )
)
public class InterviewBooking extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interview_slot_id", nullable = false)
    private InterviewSlot interviewSlot;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id", nullable = false)
    private Candidate candidate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.SCHEDULED;
    
    @Column(name = "meeting_link")
    private String meetingLink;
    
    @Column(columnDefinition = "TEXT")
    private String notes;
    
    public enum BookingStatus {
        SCHEDULED, COMPLETED, CANCELLED, NO_SHOW
    }
}
