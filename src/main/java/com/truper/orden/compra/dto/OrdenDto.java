package com.truper.orden.compra.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrdenDto {
	
	private SucursalDto sucursal;
	
	private BigDecimal total;
	
	private List<ProductoDto> productos;

}
