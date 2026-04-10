package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;
import senai.decorator.ingressos.TiposIngresso;

import java.math.BigDecimal;

public class OpenBar extends Extra {

    public OpenBar(Ingresso ingresso) {
        super(ingresso, TipoExtra.OPEN_BAR);
    }

    @Override
    protected String getNomeExtra() {
        return "Open Bar";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        if (!ingresso.getTipo().equals(TiposIngresso.ADULTO)){
            return BigDecimal.valueOf(50);
        }

        return BigDecimal.valueOf(120);
    }
}
