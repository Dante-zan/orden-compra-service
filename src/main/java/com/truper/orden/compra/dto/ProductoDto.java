package com.truper.orden.compra.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDto {

	private String codigo;

	private String descripcion;

	private BigDecimal precio;

}
