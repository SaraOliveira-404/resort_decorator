package senai.decorator.ingressos;

import java.math.BigDecimal;
import java.time.LocalDate;

public class IngressoCrianca extends Ingresso {

    public IngressoCrianca(LocalDate data, Endereco endereco) {
        super(data, endereco);
    }

    @Override
    public TiposIngresso getTipo() {
        return TiposIngresso.CRIANCA;
    }

    @Override
    public String getDescricao() {
        return "Criança | 05 a 09 anos";
    }

    @Override
    public BigDecimal getValorBase() {
        return  BigDecimal.valueOf(59.99);
    }

    @Override
    public BigDecimal getValorExtra() {
        return BigDecimal.ZERO;
    }

    @Override
    public String getExtras() { return "Nenhum"; }


}
