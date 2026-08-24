package com.service;

import com.entity.MobileEntity;
import com.kafka.MobileEvent;
import com.kafka.MobileProducer;
import com.repository.MobileRepository;
import org.springframework.stereotype.Service;

@Service
public class MobileServiceImpl implements MobileService {

    private final MobileRepository repository;
    private final MobileProducer producer;

    public MobileServiceImpl(
            MobileRepository repository,
            MobileProducer producer) {

        this.repository = repository;
        this.producer = producer;
    }

    @Override
    public MobileEntity save(MobileEntity mobile) {

        MobileEntity saved =
                repository.save(mobile);

        producer.publish(
                MobileEvent.builder()
                        .mobileId(saved.getMobileId())
                        .mobileNumber(saved.getMobileNumber())
                        .provider(saved.getProvider())
                        .simType(saved.getSimType())
                        .customerId(saved.getCustomerId())
                        .eventType("MOBILE_CREATED")
                        .build());

        return saved;
    }

    @Override
    public MobileEntity update(Long id, MobileEntity mobile) {

        MobileEntity existing =
                repository.findById(id).orElseThrow();

        existing.setMobileNumber(mobile.getMobileNumber());
        existing.setProvider(mobile.getProvider());
        existing.setSimType(mobile.getSimType());
        existing.setCustomerId(mobile.getCustomerId());

        MobileEntity updated =
                repository.save(existing);

        producer.publish(
                MobileEvent.builder()
                        .mobileId(updated.getMobileId())
                        .mobileNumber(updated.getMobileNumber())
                        .provider(updated.getProvider())
                        .simType(updated.getSimType())
                        .customerId(updated.getCustomerId())
                        .eventType("MOBILE_UPDATED")
                        .build());

        return updated;
    }

    @Override
    public MobileEntity getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public void delete(Long id) {

        MobileEntity loan =
                repository.findById(id).orElseThrow();

        repository.delete(loan);

        producer.publish(
                MobileEvent.builder()
                        .mobileId(id)
                        .eventType("MOBILE_DELETED")
                        .build());
    }
}