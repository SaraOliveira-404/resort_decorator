package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;
import senai.decorator.ingressos.TiposIngresso;
import java.math.BigDecimal;

public abstract class Extra extends Ingresso {
    protected Ingresso ingresso;
    protected TipoExtra tipo;

    public Extra(Ingresso ingresso, TipoExtra tipo) {
        super(ingresso.getData(), ingresso.getEndereco());
        this.ingresso = ingresso;
        this.tipo = tipo;
    }

    protected abstract String getNomeExtra();
    protected abstract BigDecimal getValorDoExtra();

    @Override
    public TiposIngresso getTipo() { return ingresso.getTipo(); }

    @Override
    public String getDescricao() { return ingresso.getDescricao(); }

    @Override
    public BigDecimal getValorBase() { return ingresso.getValorBase(); }

    @Override
    public BigDecimal getValorExtra() {
        return ingresso.getValorExtra().add(getValorDoExtra());
    }

    @Override
    public String getExtras() {
        String atual = ingresso.getExtras();
        String novo = getNomeExtra() + " - R$ " + getValorDoExtra();

        if ("Nenhum".equals(atual)) {
            return novo;
        }
        return atual + "\n" + novo;
    }
}