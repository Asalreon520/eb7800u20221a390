package com.acme.center.platform.eb7800u20221a390.irrigation.domain.model.events;

import  com.acme.center.platform.eb7800u20221a390.shared.domain.model.valueobjects.WaterVolume;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class SupplyOrderCreateEvent {
    private final Long stationId;
    private final Long orderId;
    private final WaterVolume requestedVolume;
    private final LocalDateTime requestedAt;
}
