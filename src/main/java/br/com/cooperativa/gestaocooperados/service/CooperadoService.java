package br.com.cooperativa.gestaocooperados.service;

import br.com.cooperativa.gestaocooperados.model.Cooperado;
import br.com.cooperativa.gestaocooperados.repository.CooperadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CooperadoService {

    @Autowired
    private CooperadoRepository cooperadoRepository;

    public Cooperado create(Cooperado cooperado) { return cooperadoRepository.save(cooperado); }

    public List<Cooperado> listAll(){
        return cooperadoRepository.findAll();
    }

    public Optional<Cooperado> listById (Long id) {
        return cooperadoRepository.findById(id);
    }

    public Optional<Cooperado> update(Long id, Cooperado dadosCooperado) {
        return cooperadoRepository.findById(id)
                .map(cooperadoExistente -> {
                    cooperadoExistente.setNomeCompleto(dadosCooperado.getNomeCompleto());
                    cooperadoExistente.setCpf(dadosCooperado.getCpf());
                    cooperadoExistente.setTelefone(dadosCooperado.getTelefone());
                    cooperadoExistente.setStatus(dadosCooperado.getStatus());
                    return cooperadoRepository.save(cooperadoExistente);
                });
    }

    public boolean delete(Long id) {
        if (cooperadoRepository.existsById(id)) {
            cooperadoRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
