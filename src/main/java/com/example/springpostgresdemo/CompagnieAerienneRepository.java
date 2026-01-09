package com.example.springpostgresdemo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CompagnieAerienneRepository extends JpaRepository<CompagnieAerienne, Long> {
}
