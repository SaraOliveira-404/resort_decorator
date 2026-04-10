package senai.decorator.ingressos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IngressoAdulto extends Ingresso {

    public IngressoAdulto(LocalDate data, Endereco endereco) {
        super(data, endereco);
    }

    @Override
    public TiposIngresso getTipo() {
        return TiposIngresso.ADULTO;
    }

    @Override
    public String getDescricao() {
        return "Adulto | acima de 18 anos";
    }

    @Override
    public BigDecimal getValorBase() {
        return BigDecimal.valueOf(159.99);
    }

    @Override
    public BigDecimal getValorExtra() {return BigDecimal.ZERO;}

    @Override
    public String getExtras() { return "Nenhum"; }
}
