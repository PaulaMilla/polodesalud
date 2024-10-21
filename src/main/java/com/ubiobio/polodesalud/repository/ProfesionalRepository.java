package com.ubiobio.polodesalud.repository;

import java.util.List;

import com.ubiobio.polodesalud.model.Profesional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfesionalRepository extends JpaRepository<Profesional, Integer> {
}
