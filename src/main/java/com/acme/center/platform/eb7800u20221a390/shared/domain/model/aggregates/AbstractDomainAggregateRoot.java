package com.acme.center.platform.eb7800u20221a390.shared.domain.model.aggregates;

import lombok.Getter;

import java.time.Instant;

@Getter
public abstract class AbstractDomainAggregateRoot {
    protected Long id;
    protected Instant createAt;
    protected Instant updateAt;
}
