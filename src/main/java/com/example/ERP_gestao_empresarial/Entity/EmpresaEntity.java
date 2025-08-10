package com.example.ERP_gestao_empresarial.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class EmpresaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    @Column(unique = true)
    private String cnpj;
    private String endereco;

    @OneToMany(mappedBy = "empresa")
    private List<FuncionarioEntity> funcionarios;
    @OneToMany(mappedBy = "empresa")
    private List<ClienteEntity> clientes;
    @OneToMany(mappedBy = "empresa")
    private List<ProdutoEntity> produtos;
}
