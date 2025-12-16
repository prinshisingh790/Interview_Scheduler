package com.interview.scheduler.mapper;

import com.interview.scheduler.dto.InterviewerDto;
import com.interview.scheduler.model.Interviewer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface InterviewerMapper extends BaseMapper<Interviewer, InterviewerDto> {
    InterviewerMapper INSTANCE = Mappers.getMapper(InterviewerMapper.class);

    @Override
    @Mapping(target = "availabilities", ignore = true)
    Interviewer toEntity(InterviewerDto dto);

    @Override
    @Mapping(target = "availabilities", ignore = true) // To avoid circular reference
    InterviewerDto toDto(Interviewer entity);
}
