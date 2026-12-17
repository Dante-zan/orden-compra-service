package com.truper.orden.compra.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.truper.orden.compra.dto.OrdenDto;
import com.truper.orden.compra.dto.ProductoDto;
import com.truper.orden.compra.service.OrderService;
import com.truper.orden.compra.service.ProductoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class OrdenController {

	private final OrderService orderService;

	private final ProductoService productoService;

	@PostMapping("/v1/ordenes")
	public ResponseEntity<Void> createOrden(@RequestBody OrdenDto request) {
		orderService.createOrden(request);
		return new ResponseEntity<Void>(HttpStatus.CREATED);
	}

	@PutMapping("/v1/productos/{codigo}")
	public ResponseEntity<Void> updateproducto(@PathVariable String codigo, @RequestBody ProductoDto dto) {
		productoService.updateproducto(codigo, dto);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}

	@GetMapping("/v1/ordenes/{id}")
	public ResponseEntity<OrdenDto> getOrden(@PathVariable Long id) {
		return new ResponseEntity<OrdenDto>(orderService.getOrden(id), HttpStatus.OK);
	}

}
