package com.klef.fsad.exam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.payment;

public interface PaymentRepository extends JpaRepository<payment,Integer> {

	List<payment> findAll();

}