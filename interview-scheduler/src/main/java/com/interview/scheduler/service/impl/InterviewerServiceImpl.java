package com.interview.scheduler.service.impl;

import com.interview.scheduler.dto.InterviewerDto;
import com.interview.scheduler.exception.ResourceAlreadyExistsException;
import com.interview.scheduler.exception.ResourceNotFoundException;
import com.interview.scheduler.mapper.InterviewerMapper;
import com.interview.scheduler.model.Interviewer;
import com.interview.scheduler.repository.InterviewerRepository;
import com.interview.scheduler.service.InterviewerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InterviewerServiceImpl implements InterviewerService {

    private final InterviewerRepository interviewerRepository;
    private final InterviewerMapper interviewerMapper;

    @Override
    @Transactional
    public InterviewerDto save(InterviewerDto interviewerDto) {
        if (interviewerRepository.existsByEmail(interviewerDto.getEmail())) {
            throw new ResourceAlreadyExistsException("Interviewer with email " + interviewerDto.getEmail() + " already exists");
        }
        
        Interviewer interviewer = interviewerMapper.toEntity(interviewerDto);
        Interviewer savedInterviewer = interviewerRepository.save(interviewer);
        return interviewerMapper.toDto(savedInterviewer);
    }

    @Override
    @Transactional(readOnly = true)
    public InterviewerDto findById(Long id) {
        return interviewerRepository.findById(id)
                .map(interviewerMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Interviewer not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<InterviewerDto> findAll() {
        return interviewerRepository.findAll().stream()
                .map(interviewerMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!interviewerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Interviewer not found with id: " + id);
        }
        interviewerRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public InterviewerDto findByEmail(String email) {
        return interviewerRepository.findByEmail(email)
                .map(interviewerMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Interviewer not found with email: " + email));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return interviewerRepository.existsByEmail(email);
    }
}
