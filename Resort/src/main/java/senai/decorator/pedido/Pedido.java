package senai.decorator.pedido;

import senai.decorator.ingressos.Ingresso;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static Integer contadorId = 1;

    private Integer id;
    private List<Ingresso> ingressos = new ArrayList<>();
    private BigDecimal valorTotal = BigDecimal.ZERO;
    private String email;
    private String senha;

    public Pedido(String senha, String email, List<Ingresso> ingressos) {
        this.senha = senha;
        this.email = email;
        this.ingressos = ingressos;
        this.id = contadorId++;
    }

    public void adicionarIngresso(Ingresso ingresso) {
        ingressos.add(ingresso);
    }

    public BigDecimal getValorTotal() {
        BigDecimal valorTotal = BigDecimal.ZERO;

        for(Ingresso ingresso : ingressos) {
            valorTotal = valorTotal.add(ingresso.getValorTotal());
        }

        return valorTotal;
    }

    public List<Ingresso> getIngressos() {
        return ingressos;
    }

    public String getEmail() {
        return email;
    }

    public Integer getId() {return id;}
}