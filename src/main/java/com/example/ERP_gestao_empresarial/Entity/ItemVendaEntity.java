package com.example.ERP_gestao_empresarial.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
public class ItemVendaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer quantidade;
    private BigDecimal precoUnitario;

    @ManyToOne
    private VendaEntity venda;
    @ManyToOne
    private ProdutoEntity produto;
}
