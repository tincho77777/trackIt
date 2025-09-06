package com.ruteo.trackit.resource.pedido.request;

import com.ruteo.trackit.models.Producto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
@Builder
public class PedidoRequest {
	private String destinatario;
	private String direccionEntrega;
	private List<Producto> productos;
}
