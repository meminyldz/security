package com.workintech.jpa_intro.jpa_intro.repository;

import com.workintech.jpa_intro.jpa_intro.entity.IDCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDCardRepository extends JpaRepository<IDCard, Long> { }