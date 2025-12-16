package com.interview.scheduler.service;

import com.interview.scheduler.dto.InterviewerDto;

public interface InterviewerService extends BaseService<InterviewerDto, Long> {
    InterviewerDto findByEmail(String email);
    boolean existsByEmail(String email);
}
