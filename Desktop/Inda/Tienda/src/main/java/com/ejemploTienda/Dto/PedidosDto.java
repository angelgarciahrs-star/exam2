package com.ejemploTienda.Dto;

import java.time.LocalDate;


import com.ejemploTienda.Entity.ClienteEntity;



public class PedidosDto {
	
	private Long id;
    private LocalDate fechaPedido;
    private ClienteEntity cliente;
	private double totalPedido;
	
	
	
	public PedidosDto(Long id, LocalDate fechaPedido, ClienteEntity cliente, double totalPedido) {
		super();
		this.id = id;
		this.fechaPedido = fechaPedido;
		this.cliente = cliente;
		this.totalPedido = totalPedido;
	}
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

