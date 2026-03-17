package it.schwarz.jobs.review.coupon.provider.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

// As the JpaRepository says here the ID is string
// so either we have to fix the data type here or in the ApplicationEntity to Long
public interface ApplicationJpaRepository extends JpaRepository<ApplicationJpaEntity, String> {


}
