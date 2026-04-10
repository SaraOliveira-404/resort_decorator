package senai.decorator.ingressos;

import java.math.BigDecimal;
import java.time.LocalDate;

public abstract class Ingresso {
    static Integer idContador = 1;
    Integer id;
    protected LocalDate data;
    protected Endereco endereco;

    public Ingresso(LocalDate data, Endereco endereco) {
        this.data = data;
        this.endereco = endereco;
        this.id = idContador++;
    }

    public LocalDate getData() { return data; }
    public Integer getId() { return id; }
    public Endereco getEndereco() { return endereco; }

    public abstract TiposIngresso getTipo();
    public abstract String getDescricao();
    public abstract BigDecimal getValorBase();
    public abstract BigDecimal getValorExtra();
    public abstract String getExtras();

    public BigDecimal getValorTotal() {
        return getValorBase().add(getValorExtra());
    }

}