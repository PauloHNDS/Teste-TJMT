package com.controleacesso.model.usuario;

import com.controleacesso.model.solicitacaoEntrada.SolicitacaoEntrada;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull
    @NotBlank
    @Size(min = 3, max = 100)
    @Column(nullable = false, length = 50, unique = true)
    private String nome;

    @NotNull
    @NotBlank
    @Email
    @Size(min = 3,max = 100)
    private String email;

    @Null
    @Size(min = 0,max = 20)
    private String telefone;

    @Column(name = "senha")
    private byte[] senha;

    @OneToMany(mappedBy = "usuario")
    private List<SolicitacaoEntrada> pedidosRevisados;
}
