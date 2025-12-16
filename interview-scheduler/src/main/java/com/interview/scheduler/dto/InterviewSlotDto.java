package com.interview.scheduler.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.interview.scheduler.model.InterviewSlot.SlotStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InterviewSlotDto extends BaseDto {
    @NotNull(message = "Interviewer availability ID is required")
    private Long interviewerAvailabilityId;
    
    @NotNull(message = "Date is required")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDateTime date;
    
    @NotNull(message = "Start time is required")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;
    
    @NotNull(message = "End time is required")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    
    @NotNull(message = "Maximum candidates is required")
    private Integer maxCandidates;
    
    @NotNull(message = "Available slots is required")
    private Integer availableSlots;
    
    private SlotStatus status = SlotStatus.AVAILABLE;
    
    // Additional fields for display
    private String interviewerName;
    private String interviewerEmail;
}
