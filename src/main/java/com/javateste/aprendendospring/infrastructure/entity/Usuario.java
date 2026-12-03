package com.javateste.aprendendospring.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
@Setter // getter e setters usando o lomnok
@AllArgsConstructor // construtores usando o lombok
@NoArgsConstructor
@Entity // criando tabela, aponta pro spring q aqui é uma tabela
@Table(name = "usuario")// indica o nome da tabela, sempre por indicar o nome certinho

/*
 *  Em vez de fazer isso na unha
 *  public Usuario(){}; construtor sem nada
 *  public Usuario(String nome, String email, Strinf senha){
 *   this.nome = nome;
 *   this.email = email;
 *   this.senha - senha;
 * }
 * */

public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome", length = 100)
    private String nome;
    @Column(name = "email", length = 100)
    private String email;
    @Column(name = "senha")
    private String senha;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    private List<com.javateste.aprendendospring.infrastructure.entity.Endereco> enderecos;
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_id", referencedColumnName = "id")
    private List<com.javateste.aprendendospring.infrastructure.entity.Telefone> telefones;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return email;
    }
}