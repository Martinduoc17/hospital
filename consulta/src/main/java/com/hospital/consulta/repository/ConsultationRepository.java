package com.hospital.consulta.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital.consulta.entity.Consultation;


public interface ConsultationRepository extends JpaRepository<Consultation,Long> {

}
