package com.bitacorafct.bitacorafct.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cierres_semanales")
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
public class CierreSemanal {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@EqualsAndHashCode.Include	
	private Long id;
	
	@Column(name = "lunes", nullable = false, unique = true)
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate lunes;
	
	@Column(name = "total_horas")
	private double totalHoras;
	
	@Column(name = "fecha_cierre")
	private LocalDateTime fechaCierre;
	
	public CierreSemanal(LocalDate lunes, double totalHoras) {
	    this.lunes = lunes;
	    this.totalHoras = totalHoras;
	    this.fechaCierre = LocalDateTime.now();
	}

}
