package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;

import java.math.BigDecimal;

public class Spa extends Extra {

    public Spa(Ingresso ingresso) {
        super(ingresso, TipoExtra.SPA);
    }

    @Override
    protected String getNomeExtra() {
        return "Spa";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        return BigDecimal.valueOf(180);
    }
}
