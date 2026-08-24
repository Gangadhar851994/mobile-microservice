package com.kafka;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MobileEvent {

    private Long mobileId;
    private String mobileNumber;
    private String provider;
    private String simType;
    private Long customerId;
    private String eventType;
}