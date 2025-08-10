package com.example.ERP_gestao_empresarial.Entity;

import jakarta.persistence.*;
import lombok.Data;
import org.w3c.dom.stylesheets.LinkStyle;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
public class VendaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime data;
    private BigDecimal valorTotal;

    @ManyToOne
    private FuncionarioEntity funcionario;
    @ManyToOne
    private ClienteEntity cliente;
    @OneToMany(mappedBy = "venda")
    private List<ItemVendaEntity> itensVenda;
}
