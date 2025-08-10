package com.example.ERP_gestao_empresarial.Repository;

import com.example.ERP_gestao_empresarial.Entity.EmpresaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpresaRepository extends JpaRepository<EmpresaEntity, Integer> {
}
