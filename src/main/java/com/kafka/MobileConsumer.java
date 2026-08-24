package com.kafka;

import com.entity.MobileSnapshot;
import com.repository.MobileSnapshotRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MobileConsumer {

    private static final  String MOBILE_CREATED = "MOBILE_CREATED";
    private static final  String MOBILE_UPDATED = "MOBILE_UPDATED";
    private static final  String MOBILE_DELETED = "MOBILE_DELETED";


    private final MobileSnapshotRepository repository;

    public MobileConsumer(MobileSnapshotRepository repository){
        this.repository = repository;
    }


    @KafkaListener(topics = "mobile-topic",
            groupId = "mobile-group")
    public void consume(MobileEvent event){

        switch (event.getEventType()){
            case MOBILE_CREATED, MOBILE_UPDATED -> upsertMobileSnapshot(event);
            case MOBILE_DELETED -> repository.deleteById(event.getMobileId());

            default -> {

            }
        }
    }

    private void upsertMobileSnapshot(MobileEvent event){

        MobileSnapshot snapshot = repository.findById(event.getMobileId())
                .orElseGet(MobileSnapshot::new);

        snapshot.setMobileId(event.getMobileId());
        snapshot.setMobileNumber(event.getMobileNumber());
        snapshot.setProvider(event.getProvider());
        snapshot.setSimType(event.getSimType());
        snapshot.setCustomerId(event.getCustomerId());

        repository.save(snapshot);
    }

}
