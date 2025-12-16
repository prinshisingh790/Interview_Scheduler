package com.interview.scheduler.mapper;

import com.interview.scheduler.dto.InterviewerDto;
import com.interview.scheduler.model.Interviewer;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-03T11:56:02+0530",
    comments = "version: 1.5.3.Final, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class InterviewerMapperImpl implements InterviewerMapper {

    @Override
    public Interviewer toEntity(InterviewerDto dto) {
        if ( dto == null ) {
            return null;
        }

        Interviewer interviewer = new Interviewer();

        interviewer.setId( dto.getId() );
        interviewer.setCreatedAt( dto.getCreatedAt() );
        interviewer.setUpdatedAt( dto.getUpdatedAt() );
        interviewer.setName( dto.getName() );
        interviewer.setEmail( dto.getEmail() );

        return interviewer;
    }

    @Override
    public InterviewerDto toDto(Interviewer entity) {
        if ( entity == null ) {
            return null;
        }

        InterviewerDto interviewerDto = new InterviewerDto();

        interviewerDto.setCreatedAt( entity.getCreatedAt() );
        interviewerDto.setId( entity.getId() );
        interviewerDto.setUpdatedAt( entity.getUpdatedAt() );
        interviewerDto.setName( entity.getName() );
        interviewerDto.setEmail( entity.getEmail() );

        return interviewerDto;
    }
}
