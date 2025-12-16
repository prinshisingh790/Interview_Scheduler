package com.interview.scheduler.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.*;
import java.time.LocalTime;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "interviewer_availability")
public class InterviewerAvailability extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewer_id", nullable = false)
    private Interviewer interviewer;
    
    @Column(name = "day_of_week", nullable = false)
    private Integer dayOfWeek; // 1 (Monday) to 7 (Sunday)
    
    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;
    
    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;
    
    @Column(name = "max_interviews_per_slot", nullable = false)
    private Integer maxInterviewsPerSlot = 1;
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
    
    @OneToMany(mappedBy = "interviewerAvailability", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<InterviewSlot> interviewSlots;
}
