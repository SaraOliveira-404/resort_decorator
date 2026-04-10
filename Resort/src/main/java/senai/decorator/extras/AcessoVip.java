package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;
import java.math.BigDecimal;

public class AcessoVip extends Extra {

    public AcessoVip(Ingresso ingresso) {super(ingresso, TipoExtra.ACESSO_VIP);
    }

    @Override
    protected String getNomeExtra() {
        return "Acesso Vip";
    }

    @Override
    protected BigDecimal getValorDoExtra() {
        return  BigDecimal.valueOf(120);
    }
}
