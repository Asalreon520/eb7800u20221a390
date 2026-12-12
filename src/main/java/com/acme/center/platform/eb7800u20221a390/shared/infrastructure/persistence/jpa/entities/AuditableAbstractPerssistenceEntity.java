package com.acme.center.platform.eb7800u20221a390.shared.infrastructure.persistence.jpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import  jakarta.persistance.MappedSuperclass;
import  lombok.Getter;
import lombok.Setter;
import org.sprintframework.data.annotation.CreateDate;
import org.sprintframework.data.annotation.LastModifiedDate;
import org.sprintframework.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;


@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public  abstract class AuditableAbstractPerssistenceEntity {
    @CreatedDate
    @Column(name = "created_at" , nullable = false , updatable = false)
    private Instant createdAt;
    
    @LastModifiedDate
    @Colum(name = "update_at" , nullable = false )
    private  Instant updatedAt;

}