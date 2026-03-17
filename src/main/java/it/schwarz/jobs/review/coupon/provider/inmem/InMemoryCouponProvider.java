package it.schwarz.jobs.review.coupon.provider.inmem;

import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import it.schwarz.jobs.review.coupon.domain.entity.AmountOfMoney;
import it.schwarz.jobs.review.coupon.domain.entity.Coupon;
import it.schwarz.jobs.review.coupon.domain.entity.CouponApplications;
import it.schwarz.jobs.review.coupon.domain.usecase.CouponProvider;

/**
 * InMemory Implementation to simplify local test and development.
 * You can use this if there is no real database available.
 */
public class InMemoryCouponProvider implements CouponProvider {

    // instead of HashSet<>() we can use HashMap<>() because if 2 coupons have same ID, according to HashSet it will be a 1 coupon which is wrong
    // and HashMap could be a better  choice that will store the 2 coupons with different IDs.
    private final Set<Coupon> coupons = new HashSet<>();
    private final Set<CouponApplications> couponApplications = new HashSet<>();

    public InMemoryCouponProvider() {
        // Test Coupons
        coupons.add(new Coupon("TEST_05_50", AmountOfMoney.of("5.00"), AmountOfMoney.of("50.00"), "5 for 50"));
        coupons.add(new Coupon("TEST_15_100", AmountOfMoney.of("15.00"), AmountOfMoney.of("100.00"), "15 for 100"));
        coupons.add(new Coupon("TEST_40_200", AmountOfMoney.of("40.00"), AmountOfMoney.of("200.00"), "40  for 200"));


        // Test DateTimes
        var applicationDateTimes = new ArrayList<Instant>();

        applicationDateTimes.add(Instant.now().plusSeconds(1));
        applicationDateTimes.add(Instant.now().plusSeconds(2));
        applicationDateTimes.add(Instant.now().plusSeconds(3));
        applicationDateTimes.add(Instant.now().plusSeconds(4));
        couponApplications.add(
                new CouponApplications("TEST_05_50", applicationDateTimes)
        );
    }


    @Override
    public Coupon createCoupon(Coupon coupon) {
        // Coupon must not already exist
        var foundCoupon = this.findById(coupon.getCode());
        if (foundCoupon.isPresent()) {
            throw new IllegalStateException("Coupon already exists: " + coupon.getCode());
        }

        coupons.add(coupon);
        return coupon;
    }

    @Override
    public List<Coupon> findAll() {
        return coupons.stream().toList();
    }

    @Override
    public Optional<Coupon> findById(String couponCode) {
        return coupons.stream()
                .filter(it -> it.getCode().equals(couponCode))
                .findFirst();
    }

    @Override
    public void registerCouponApplication(String couponCode) {
        // Intentionally left blank, because it is currently not used
        // this is a silent function better we shoul return and even throw something for it 
    }

    @Override
    public Optional<CouponApplications> getCouponApplications(String couponCode) {
        return couponApplications.stream()
                .filter(it -> it.getCouponCode().equals(couponCode))
                .findFirst();
    }
}
