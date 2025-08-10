package com.example.ERP_gestao_empresarial.Repository;

import com.example.ERP_gestao_empresarial.Entity.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Integer> {
}
