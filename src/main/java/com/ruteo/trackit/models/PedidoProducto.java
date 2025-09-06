package com.ruteo.trackit.models;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

@Entity
public class PedidoProducto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "pedido_id")
	private Pedido pedido;

	@ManyToOne
	@JoinColumn(name = "producto_id")
	private Producto producto;

	private Integer cantidad;
}
