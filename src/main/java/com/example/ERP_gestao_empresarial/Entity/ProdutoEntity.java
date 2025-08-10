package com.example.ERP_gestao_empresarial.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
public class ProdutoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer estoque;

    @ManyToOne
    private EmpresaEntity empresa;
    @OneToMany(mappedBy = "produto")
    private List<ItemVendaEntity> itensVenda;
}
