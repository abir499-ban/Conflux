package com.example.conflux.common.mapper;

public interface BaseMapper<T,U,V> {
    T toEntity(U reqDTO);
    V toDTO(T entity);
}
