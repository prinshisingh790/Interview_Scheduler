package com.interview.scheduler.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "interview_slots", indexes = {
    @Index(name = "idx_slot_datetime", columnList = "date, start_time, end_time")
})
public class InterviewSlot extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewer_availability_id", nullable = false)
    private InterviewerAvailability interviewerAvailability;
    
    @Column(nullable = false)
    private LocalDateTime date;
    
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;
    
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;
    
    @Column(name = "max_candidates", nullable = false)
    private Integer maxCandidates;
    
    @Column(name = "available_slots", nullable = false)
    private Integer availableSlots;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SlotStatus status = SlotStatus.AVAILABLE;
    
    @OneToMany(mappedBy = "interviewSlot", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<InterviewBooking> bookings;
    
    public enum SlotStatus {
        AVAILABLE, BOOKED, CANCELLED
    }
}
