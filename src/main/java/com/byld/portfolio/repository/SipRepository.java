package com.byld.portfolio.repository;

import com.byld.portfolio.entity.Sip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface SipRepository extends JpaRepository<Sip, UUID> {

    List<Sip> findByActiveTrueAndNextRunDateLessThanEqual(LocalDate date);
}