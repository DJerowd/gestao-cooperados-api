package br.com.cooperativa.gestaocooperados.service;

import br.com.cooperativa.gestaocooperados.model.Cooperado;
import br.com.cooperativa.gestaocooperados.model.Propriedade;
import br.com.cooperativa.gestaocooperados.repository.CooperadoRepository;
import br.com.cooperativa.gestaocooperados.repository.PropriedadeRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PropriedadeService {

    @Autowired
    private PropriedadeRepository propriedadeRepository;

    @Autowired
    private CooperadoRepository cooperadoRepository;

    public Optional<Propriedade> create(Long cooperadoId, Propriedade propriedade) {
        Optional<Cooperado> cooperadoOptional = cooperadoRepository.findById(cooperadoId);
        if (cooperadoOptional.isPresent()) {
            Cooperado cooperado = cooperadoOptional.get();
            propriedade.setCooperado(cooperado);
            return Optional.of(propriedadeRepository.save(propriedade));
        }
        return Optional.empty();
    }

    public List<Propriedade> listAll(Long cooperadoId) {
        return propriedadeRepository.findByCooperadoId(cooperadoId);
    }

    public Optional<Propriedade> listById(Long cooperadoId, Long propriedadeId) {
        return propriedadeRepository.findById(propriedadeId)
                .filter(propriedade -> propriedade.getCooperado().getId().equals(cooperadoId));
    }

    public Optional<Propriedade> update(Long cooperadoId, Long propriedadeId, Propriedade dadosPropriedade) {
        return listById(cooperadoId, propriedadeId)
                .map(propriedadeExistente -> {
                    propriedadeExistente.setNomePropriedade(dadosPropriedade.getNomePropriedade());
                    propriedadeExistente.setCadastroAmbientalRural(dadosPropriedade.getCadastroAmbientalRural());
                    propriedadeExistente.setMunicipio(dadosPropriedade.getMunicipio());
                    propriedadeExistente.setUf(dadosPropriedade.getUf());
                    return propriedadeRepository.save(propriedadeExistente);
                });
    }

    public boolean delete(Long cooperadoId, Long propriedadeId) {
        Optional<Propriedade> propriedadeOptional = listById(cooperadoId, propriedadeId);
        if (propriedadeOptional.isPresent()) {
            propriedadeRepository.delete(propriedadeOptional.get());
            return true;
        }
        return false;
    }

}
