package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;

import java.math.BigDecimal;

public class Mergulho extends Extra{

    public Mergulho(Ingresso ingresso) {
        super(ingresso, TipoExtra.MERGULHO);
    }

    @Override
    protected String getNomeExtra() {
        return "Mergulho";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        return BigDecimal.valueOf(150);
    }
}
