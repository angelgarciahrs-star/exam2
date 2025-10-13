package com.ejemploTienda.Entity;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@SuppressWarnings("unused")
@Entity
@Table(name = "pedidos")  

public class EntityPedidos {
	@Id
	@Column(name="ID_pedidos")
	private Long id;
	@Column(name = "fecha_pedido", nullable = false)
    private LocalDate fechaPedido;
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ID_cliente", nullable = false)
    private ClienteEntity cliente;
	@Column(name="total_pedido")
	private double totalPedido;
	@Column(name = "estado")
	private boolean estado;

	
	
	
	public EntityPedidos(Long id, LocalDate fechaPedido, ClienteEntity cliente, double totalPedido, boolean estado1,
			boolean estado) {
		
		this.id = id;
		this.fechaPedido = fechaPedido;
		this.cliente = cliente;
		this.totalPedido = totalPedido;
		this.estado = estado;
	}
	
	public Long getid() {
		return id;
	}

	public void setId(Long id) {
		id = id;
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

	public ClienteEntity getID_cliente() {
		// TODO Auto-generated method stub
		return null;
	}public void setEstado(boolean estado) {
	    this.estado = estado;
	}
	
	
}
