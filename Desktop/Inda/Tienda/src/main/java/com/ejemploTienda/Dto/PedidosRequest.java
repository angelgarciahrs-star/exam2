package com.ejemploTienda.Dto;

import java.time.LocalDate;

import com.ejemploTienda.Entity.ClienteEntity;

public class PedidosRequest {
	
	private Long id;
    private LocalDate fechaPedido;
    private ClienteEntity cliente;
	private double totalPedido;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDate getFechaPedido() {
		return fechaPedido;
	}
	public void setFechaPedido(LocalDate fechaPedido) {
		this.fechaPedido = fechaPedido;
	}
	public ClienteEntity getCliente() {
		return cliente;
	}
	public void setCliente(ClienteEntity cliente) {
		this.cliente = cliente;
	}
	public double getTotalPedido() {
		return totalPedido;
	}
	public void setTotalPedido(double totalPedido) {
		this.totalPedido = totalPedido;
	}
}
