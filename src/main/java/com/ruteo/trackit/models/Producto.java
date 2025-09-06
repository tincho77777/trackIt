package com.ruteo.trackit.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Producto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String codigoProducto;    // "A123"

	@ManyToOne
	@JoinColumn(name = "pedido_id")
	private Pedido pedido;

	public Producto(String codigoProducto, Pedido pedido) {
		this.codigoProducto = codigoProducto;
		this.pedido = pedido;
	}
}

