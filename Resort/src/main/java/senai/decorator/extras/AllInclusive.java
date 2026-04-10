package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;
import senai.decorator.ingressos.TiposIngresso;

import java.math.BigDecimal;

public class AllInclusive extends Extra{

    public AllInclusive(Ingresso ingresso) {
        super(ingresso, TipoExtra.ALL_INCLUSIVE);
    }

    @Override
    protected String getNomeExtra() {
        return "All Inclusive";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        if (!ingresso.getTipo().equals(TiposIngresso.ADULTO)){
            return BigDecimal.valueOf(90);
        }

        return BigDecimal.valueOf(200);
    }
}
