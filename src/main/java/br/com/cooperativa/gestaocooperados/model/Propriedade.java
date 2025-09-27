package br.com.cooperativa.gestaocooperados.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "propriedades")
public class Propriedade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomePropriedade;

    @Column(nullable = false, unique = true)
    private String cadastroAmbientalRural; // CAR

    @Column(nullable = false)
    private String municipio;

    @Column(nullable = false, length = 2)
    private String uf;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cooperado_id", nullable = false)
    @JsonBackReference
    private Cooperado cooperado;

    public Long getId() {
        return id;
    }

    public String getNomePropriedade() {
        return nomePropriedade;
    }

    public String getCadastroAmbientalRural() {
        return cadastroAmbientalRural;
    }

    public String getMunicipio() {
        return municipio;
    }

    public String getUf() {
        return uf;
    }

    public Cooperado getCooperado() {
        return cooperado;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomePropriedade(String nomePropriedade) {
        this.nomePropriedade = nomePropriedade;
    }

    public void setCadastroAmbientalRural(String cadastroAmbientalRural) {
        this.cadastroAmbientalRural = cadastroAmbientalRural;
    }

    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public void setCooperado(Cooperado cooperado) {
        this.cooperado = cooperado;
    }
}
