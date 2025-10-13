package com.ejemploTienda.Service;

import java.util.List;

import com.ejemploTienda.Dto.PedidosDto;
import com.ejemploTienda.Dto.PedidosResponse;
import com.ejemploTienda.Entity.EntityPedidos;

public interface IServicePedidos {
	public List<PedidosResponse> ReadAll();

	EntityPedidos getPedidosById(Long id);

	PedidosDto getById(Long id);

}
