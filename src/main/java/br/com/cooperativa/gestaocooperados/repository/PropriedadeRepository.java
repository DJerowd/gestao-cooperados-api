package br.com.cooperativa.gestaocooperados.repository;

import br.com.cooperativa.gestaocooperados.model.Propriedade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropriedadeRepository extends JpaRepository<Propriedade, Long> {
    List<Propriedade> findByCooperadoId(Long cooperadoId);
}
