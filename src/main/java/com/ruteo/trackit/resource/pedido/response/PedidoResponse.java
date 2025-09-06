package com.ruteo.trackit.resource.pedido.response;

import com.ruteo.trackit.enums.EstadoPedido;
import com.ruteo.trackit.models.Pedido;
import com.ruteo.trackit.models.Producto;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
public class PedidoResponse {
	private String codigoSeguimiento;
	private String destinatario;
	private String direccionEntrega;
	private EstadoPedido estado;
	private LocalDateTime fechaCreacion;
	private LocalDateTime fechaUltimaActualizacion;
	private List<Producto> productos;
	private String codigoVerificacion; // opcional según etapa


//	public static PedidoResponse from(Pedido pedido) {
//		var codigosProductos = pedido.getProductos().stream()
//				.map(Producto::getCodigoProducto)
//				.collect(Collectors.toList());
//
//		return PedidoResponse.builder()
//				.codigoSeguimiento()
//				.destinatario()
//				.direccionEntrega()
//				.estado()
//				.fechaCreacion()
//				.fechaUltimaActualizacion()
//				.productos(codigosProductos)
//				.build();
//	}
}
