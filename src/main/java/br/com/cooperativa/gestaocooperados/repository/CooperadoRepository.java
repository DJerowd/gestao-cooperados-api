package br.com.cooperativa.gestaocooperados.repository;

import br.com.cooperativa.gestaocooperados.model.Cooperado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CooperadoRepository extends JpaRepository<Cooperado, Long> {
}