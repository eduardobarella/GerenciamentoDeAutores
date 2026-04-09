package com.barella.GerenciamentoDeAutores.Repositories;

import com.barella.GerenciamentoDeAutores.Models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<AutorModel, Long> {
}
