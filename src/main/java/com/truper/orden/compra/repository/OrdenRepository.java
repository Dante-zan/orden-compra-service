package com.truper.orden.compra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.truper.orden.compra.model.Orden;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Long> {

}
