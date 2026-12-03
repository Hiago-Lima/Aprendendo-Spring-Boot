package com.javateste.aprendendospring.infrastructure.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter // getter e setters usando o lomnok
@AllArgsConstructor // construtores usando o lombok
@NoArgsConstructor
@Entity // criando tabela, aponta pro spring q aqui é uma tabela
@Table(name = "telefone")// indica o nome da tabela, sempre por indicar o nome certinho
public class Telefone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "numero", length = 10)
    private String numero;
    @Column(name = "ddd", length = 3)
    private String ddd;
}
