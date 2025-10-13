package com.ejemploTienda.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ejemploTienda.Entity.ClienteEntity;
import com.ejemploTienda.Entity.EntityPedidos;

public interface RepositoryPedidos extends JpaRepository<EntityPedidos, Long> {
	 Optional<EntityPedidos> findById(Long id);
	List<ClienteEntity> findByEstadoTrue(); 
}