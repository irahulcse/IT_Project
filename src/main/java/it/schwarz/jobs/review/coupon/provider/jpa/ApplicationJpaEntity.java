package it.schwarz.jobs.review.coupon.provider.jpa;


import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "APPLICATION")
public class ApplicationJpaEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")

    // in the context of JPA, the long id could be considered as null which could lead to duplication while inserting and updating
    // instead of if it is private Long Id; 
    // then it's value be either null or not
    private long id;

    @Column(name = "COUPON_CODE", nullable = false)
    private String couponCode;

    @Column(name = "TIMESTAMP", nullable = false)
    private Instant timestamp;


    public ApplicationJpaEntity() {
    }

    public ApplicationJpaEntity(String code, Instant timestamp) {
        this.couponCode = code;
        this.timestamp = timestamp;
    }

    public long getId() {
        return id;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
