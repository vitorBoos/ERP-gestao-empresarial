package com.example.ERP_gestao_empresarial.Repository;

import com.example.ERP_gestao_empresarial.Entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {
}
