package com.truper.orden.compra.service;

import com.truper.orden.compra.dto.OrdenDto;

public interface OrderService {

	void createOrden(OrdenDto orden);

	OrdenDto getOrden(Long id);

}
