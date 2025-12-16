package com.interview.scheduler.mapper;

public interface BaseMapper<E, D> {
    E toEntity(D dto);
    D toDto(E entity);
}
