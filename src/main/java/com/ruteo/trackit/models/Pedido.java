package com.ruteo.trackit.models;

import com.ruteo.trackit.enums.EstadoPedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@Entity
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String destinatario;

	private String direccionEntrega;

	private LocalDateTime fechaCreacion;

	private LocalDateTime fechaActualizacion;

	@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
	private List<Producto> productos;

	@Enumerated(EnumType.STRING)
	private EstadoPedido estado;

	private String codigoSeguimiento;      // único y público, ej: TRK12345

	private String codigoVerificacion;     // PIN para confirmar la entrega
}

