package com.controleacesso.model.solicitacaoEntrada;

import com.controleacesso.model.usuario.Usuario;
import com.controleacesso.model.visitante.Visitante;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SolicitacaoEntrada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    @Size(min = 3,max = 100)
    private String nomeInterno;

    @NotNull
    @Size(min = 3,max = 100)
    private String motivo;

    private LocalDateTime entrada;

    private LocalDateTime saida;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "visitante_id")
    private Visitante visitante;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SolicitacaoEntradaStatusEnum status;

}
