package com.aluracursos.forohub.repository;

import com.aluracursos.forohub.domain.perfil.Perfil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    Page<Perfil> findAllByActivoTrue(Pageable paginacion);

    boolean existsByIdAndActivoTrue(Long idPaciente);

    Optional<Perfil> findByUsuarioEmail(String email);
}

