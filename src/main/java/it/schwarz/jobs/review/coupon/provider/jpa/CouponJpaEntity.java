package it.schwarz.jobs.review.coupon.provider.jpa;


import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "COUPON")
public class CouponJpaEntity {

    @Id
    @Column(name = "CODE", nullable = false)
    private String code;
    @Column(name = "DISCOUNT", nullable = false, precision = 10, scale = 2)
    private BigDecimal discount;
    @Column(name = "MIN_BASKET_VALUE", nullable = false, precision = 10, scale = 2)
    private BigDecimal minBasketValue;
    @Column(name = "DESCRIPTION", nullable = false, length = 1000)
    private String description;
    
    // As the no of couponCode declared here is of type OneToMany, but in the ApplicationJpaEntity
    // the couponCode is declared as a string, so we needed to change it so that we can map it correctly.
    // using a FK constraints. 
    @OneToMany(mappedBy = "couponCode")
    private List<ApplicationJpaEntity> applications;

    public CouponJpaEntity() {
    }

    public CouponJpaEntity(String code, BigDecimal discount, String description, BigDecimal minBasketValue) {
        this.code = code;
        this.discount = discount;
        this.description = description;
        this.minBasketValue = minBasketValue;
    }

    public String getCode() {
        return code;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public BigDecimal getMinBasketValue() {
        return minBasketValue;
    }

    public String getDescription() {
        return description;
    }

    public List<ApplicationJpaEntity> getApplications() {
        return applications;
    }
}
