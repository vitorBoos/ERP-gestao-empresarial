package com.example.ERP_gestao_empresarial.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String email;
    private String telefone;

    @ManyToOne
    private EmpresaEntity empresa;
    @OneToMany(mappedBy = "cliente")
    private List<VendaEntity> vendas;
}

