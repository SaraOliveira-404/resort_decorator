package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;
import senai.decorator.ingressos.TiposIngresso;

import java.math.BigDecimal;

public class AlmocoIncluso extends Extra {

    public AlmocoIncluso(Ingresso ingresso) {
        super(ingresso, TipoExtra.ALMOCO_INCLUSO);
    }

    @Override
    protected String getNomeExtra() {
        return "Almoco Incluso";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        if (!ingresso.getTipo().equals(TiposIngresso.ADULTO)){
            return BigDecimal.valueOf(50);
        }

        return BigDecimal.valueOf(90);
    }
}
