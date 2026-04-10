package senai.decorator.ingressos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IngressoJovem  extends Ingresso {

    public IngressoJovem(LocalDate data, Endereco endereco) {
        super(data, endereco);
    }

    @Override
    public TiposIngresso getTipo() {
        return TiposIngresso.JOVEM;
    }

    @Override
    public String getDescricao() {
        return "Jovem | 10 a 17 anos";
    }

    @Override
    public BigDecimal getValorBase() {
        return BigDecimal.valueOf(109.99);
    }

    @Override
    public BigDecimal getValorExtra() {
        return BigDecimal.ZERO;
    }

    @Override
    public String getExtras() { return "Nenhum"; }
}
