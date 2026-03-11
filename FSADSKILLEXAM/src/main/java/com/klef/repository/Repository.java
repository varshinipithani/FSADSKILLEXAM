package com.klef.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> {

}
