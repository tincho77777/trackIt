package com.ruteo.trackit.service.pedido;

import com.ruteo.trackit.enums.EstadoPedido;
import com.ruteo.trackit.models.Pedido;
import com.ruteo.trackit.models.Producto;
import com.ruteo.trackit.repository.pedido.PedidoRepository;
import com.ruteo.trackit.resource.pedido.request.PedidoRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {

	private static final String PREFIJO = "TRACK-";
	private static final String ALPHANUM = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
	private static final int LONGITUD_CODIGO = 9;
	private static final SecureRandom random = new SecureRandom();

	private final PedidoRepository pedidoRepository;

	private static String generarCodigoVerificacion() {
		var random = new SecureRandom();
		int codigo = 100000 + random.nextInt(900000);
		return String.valueOf(codigo);
	}

	private static String generarCodigoSeguimiento() {
		var stringBuilder = new StringBuilder(PREFIJO);
		for (var i = 0; i < LONGITUD_CODIGO; i++) {
			var index = random.nextInt(ALPHANUM.length());
			stringBuilder.append(ALPHANUM.charAt(index));
		}
		return stringBuilder.toString();
	}

	public Pedido crearPedido(PedidoRequest pedidoRequest) {
		var pedido = Pedido.builder()
				.destinatario(pedidoRequest.getDestinatario())
				.direccionEntrega(pedidoRequest.getDireccionEntrega())
				.fechaCreacion(LocalDateTime.now())
				.fechaActualizacion(LocalDateTime.now())
				.estado(EstadoPedido.EN_PREPARACION)
				.codigoSeguimiento(generarCodigoSeguimiento())
				.codigoVerificacion(generarCodigoVerificacion())
				.build();

		List<Producto> productos = obtenerProductos(pedidoRequest);
		pedido.setProductos(productos);

		return pedidoRepository.save(pedido);
	}

	private List<Producto> obtenerProductos(PedidoRequest pedidoRequest) {
		if (pedidoRequest.getProductos() == null) return Collections.emptyList();

		return pedidoRequest.getProductos().stream()
				.map(prodReq -> new Producto(prodReq.getCodigoProducto(), prodReq.getPedido()))
				.collect(Collectors.toList());
	}

}
