package com.example.ERP_gestao_empresarial.Repository;

import com.example.ERP_gestao_empresarial.Entity.FuncionarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<FuncionarioEntity, Integer> {
}
