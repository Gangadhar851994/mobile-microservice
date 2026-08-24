package com.service;


import com.entity.MobileEntity;

public interface MobileService {

    MobileEntity save(MobileEntity mobile);

    MobileEntity update(Long id, MobileEntity mobile);

    MobileEntity getById(Long id);

    void delete(Long id);
}