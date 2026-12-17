package com.truper.orden.compra.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.truper.orden.compra.dto.ProductoDto;
import com.truper.orden.compra.model.Producto;
import com.truper.orden.compra.repository.ProductoRepository;
import com.truper.orden.compra.service.ProductoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

	private final ProductoRepository productoRepository;

	@Transactional
	@Override
	public void updateproducto(String codigo, ProductoDto productoDto) {

		Producto producto = productoRepository.findByCodigo(codigo).orElseThrow();
		producto.setPrecio(productoDto.getPrecio());
		productoRepository.save(producto);
	}

}
