package com.controleacesso.model.visitante;

import com.controleacesso.model.solicitacaoEntrada.SolicitacaoEntrada;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Visitante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    @Size(min = 3,max = 100)
    private String nome;

    @NotNull
    @Size(min = 8, max = 20)
    private String rg;

    @NotNull
    @Size(min = 11,max = 11)
    private String cpf;

    @NotNull
    @Size(min = 3,max = 100)
    private String cidade;

    @NotNull
    @Size(min = 3,max = 100)
    private String estado;

    @Email
    @NotNull
    @Size(min = 3,max = 100)
    private String email;

    @Column(name = "senha")
    private byte[] senha;

    @NotNull
    @Enumerated(EnumType.STRING)
    private VisitanteParentescoEnum parentesco;

    @NotNull
    private LocalDate dataNascimento;

    @NotNull
    private LocalDate criadoEm;

    @NotNull
    private LocalDate atualizadoEm;

    private boolean apagado;

    @OneToMany(mappedBy = "visitante")
    private List<SolicitacaoEntrada> pedidos;

}
