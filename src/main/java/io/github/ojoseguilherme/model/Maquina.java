package io.github.ojoseguilherme.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;

@Entity
public class Maquina extends DefaultEntity {
    private String nome;
    @ManyToOne
    private Marca marca;
    @ManyToOne
    @JoinColumn(name = "corpo_maquina_id")
    private CorpoMaquina corpoMaquina;
    @ManyToMany
    @JoinTable(name = "maquina_lamina", joinColumns = @JoinColumn(name = "maquina_id"), inverseJoinColumns = @JoinColumn(name = "lamina_id"))
    private List<Lamina> laminas = new ArrayList<>();
    @ManyToOne
    private Carregador carregador;
    
    private Double precoCusto = 0.0;
    
    private Double preco = 0.0;
    
    private Integer estoque = 0;

    public Carregador getCarregador() {
        return carregador;
    }

    public void setCarregador(Carregador carregador) {
        this.carregador = carregador;
    }

    private TipoMaquina tipoMaquina;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public CorpoMaquina getCorpoMaquina() {
        return corpoMaquina;
    }

    public void setCorpoMaquina(CorpoMaquina corpoMaquina) {
        this.corpoMaquina = corpoMaquina;
    }

    public List<Lamina> getLaminas() {
        return laminas;
    }

    public void setLaminas(List<Lamina> laminas) {
        this.laminas = laminas;
    }

    public TipoMaquina getTipoMaquina() {
        return tipoMaquina;
    }

    public void setTipoMaquina(TipoMaquina tipoMaquina) {
        this.tipoMaquina = tipoMaquina;
    }

    public Double getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(Double precoCusto) {
        this.precoCusto = precoCusto;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}
