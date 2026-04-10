package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;

import java.math.BigDecimal;

public class Tirolesa extends Extra {

    public Tirolesa(Ingresso ingresso) {
        super(ingresso, TipoExtra.TIROLESA);
    }

    @Override
    protected String getNomeExtra() {
        return "Tirolesa";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        return BigDecimal.valueOf(100);
    }
}
