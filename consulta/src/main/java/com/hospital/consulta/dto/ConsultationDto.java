package com.hospital.consulta.dto;
import jakarta.validation.constraints.NotBlank;



public record ConsultationDto(
    
    long id,
    @NotBlank(message = "El nombre del caballo no puede estar vacío") String name) {

    }




            
