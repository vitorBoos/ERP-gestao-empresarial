package com.example.ERP_gestao_empresarial.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class FuncionarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String cargo;
    private BigDecimal salario;
    private LocalDate dataContratacao;

    @ManyToOne
    private EmpresaEntity empresa;
    @OneToMany(mappedBy = "funcionario")
    private List<VendaEntity> vendas;
}
