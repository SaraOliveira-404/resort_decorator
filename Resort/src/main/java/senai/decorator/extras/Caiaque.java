package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;

import java.math.BigDecimal;

public class Caiaque extends Extra {

    public Caiaque(Ingresso ingresso) {
        super(ingresso, TipoExtra.CAIAQUE);
    }

    @Override
    protected String getNomeExtra() {
        return "Passeio de caiaque";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        return BigDecimal.valueOf(70);
    }
}
