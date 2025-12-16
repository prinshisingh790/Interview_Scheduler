package com.interview.scheduler.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.interview.scheduler.model.InterviewBooking.BookingStatus;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InterviewBookingDto extends BaseDto {
    @NotNull(message = "Interview slot ID is required")
    private Long interviewSlotId;
    
    @NotNull(message = "Candidate ID is required")
    private Long candidateId;
    
    private BookingStatus status = BookingStatus.SCHEDULED;
    
    private String meetingLink;
    
    private String notes;
    
    // Additional fields for display
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime interviewStartTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime interviewEndTime;
    
    private String candidateName;
    private String candidateEmail;
    private String interviewerName;
    private String interviewerEmail;
}
