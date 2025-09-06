package com.ruteo.trackit.resource.pedido;

import com.ruteo.trackit.models.Pedido;
import com.ruteo.trackit.resource.pedido.request.PedidoRequest;
import com.ruteo.trackit.resource.pedido.response.PedidoResponse;
import com.ruteo.trackit.service.pedido.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/trackit/pedidos")
public class PedidosResource {

	private final PedidoService pedidoService;

//	@PostMapping
//	public ResponseEntity<PedidoResponse> crearPedido(@Valid @RequestBody PedidoRequest pedidoRequest) {
//		Pedido pedidoCreado = pedidoService.crearPedido(pedidoRequest);
//		return ResponseEntity.ok(PedidoResponse.from(pedidoCreado));
//	}

//	@GetMapping("/{id}")
//	public ResponseEntity<PedidoResponse> obtenerPedido(@PathVariable Long id) {
//		Optional<Pedido> pedido = pedidoService.obtenerPedidoPorId(id);
//		return pedido.map(value -> ResponseEntity.ok(PedidoResponse.from(value)))
//				.orElseGet(() -> ResponseEntity.notFound().build());
//	}
//
//	@PostMapping("/{id}/entregas")
//	public ResponseEntity<String> confirmarEntrega(@PathVariable Long id, @RequestBody String codigoVerificacion) {
//		boolean confirmado = pedidoService.confirmarEntrega(id, codigoVerificacion);
//		if (confirmado) {
//			return ResponseEntity.ok("Entrega confirmada correctamente.");
//		} else {
//			return ResponseEntity.badRequest().body("Código de verificación inválido.");
//		}
//	}
}
