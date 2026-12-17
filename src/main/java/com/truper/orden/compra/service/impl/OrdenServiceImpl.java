package com.truper.orden.compra.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.truper.orden.compra.dto.OrdenDto;
import com.truper.orden.compra.dto.ProductoDto;
import com.truper.orden.compra.dto.SucursalDto;
import com.truper.orden.compra.model.Orden;
import com.truper.orden.compra.model.Producto;
import com.truper.orden.compra.model.Sucursal;
import com.truper.orden.compra.repository.OrdenRepository;
import com.truper.orden.compra.service.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrdenServiceImpl implements OrderService {

	private final OrdenRepository ordenRepository;

	@Transactional
	@Override
	public void createOrden(OrdenDto orden) {
		ordenRepository.save(this.mapperOrdenDto(orden));
	}

	@Override
	public OrdenDto getOrden(Long id) {
		Orden orden = ordenRepository.findById(id).orElse(new Orden());
		return this.mapperOrden(orden);
	}

	public Orden mapperOrdenDto(OrdenDto dto) {
		return new Orden(null, this.mapperSucursalDto(dto.getSucursal()), null, dto.getTotal(),
				this.mapperProductosDto(dto.getProductos()));
	}

	public Sucursal mapperSucursalDto(SucursalDto dto) {
		return new Sucursal(null, dto.getNombre(), null);
	}

	public List<Producto> mapperProductosDto(List<ProductoDto> dtos) {
		List<Producto> productos = new ArrayList<Producto>();
		for (ProductoDto productoDto : dtos) {
			Producto producto = new Producto(null, null, productoDto.getCodigo(), productoDto.getDescripcion(),
					productoDto.getPrecio());
			productos.add(producto);
		}
		return productos;
	}

	public OrdenDto mapperOrden(Orden orden) {
		return new OrdenDto(this.mapperSucursal(orden.getSucursal()), orden.getTotal(),
				this.mapperProductos(orden.getProductos()));
	}

	public SucursalDto mapperSucursal(Sucursal sucursal) {
		return new SucursalDto(sucursal.getNombre());
	}

	public List<ProductoDto> mapperProductos(List<Producto> productosDto) {
		List<ProductoDto> productos = new ArrayList<ProductoDto>();
		for (Producto producto : productosDto) {
			ProductoDto productoDto = new ProductoDto(producto.getCodigo(), producto.getDescripcion(),
					producto.getPrecio());
			productos.add(productoDto);
		}
		return productos;
	}

}
