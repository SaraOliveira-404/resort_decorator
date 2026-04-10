package senai.decorator.ingressos;

public enum TiposIngresso {
    SELECIONE("Selecione..."),
    ADULTO("Adulto - Acima de 18 anos"),
    JOVEM("Jovem - 10 a 17 anos"),
    CRIANCA("Criança - +5 anos");

    private String descricao;

    TiposIngresso(String descricao) {this.descricao = descricao;}

    @Override
    public String toString() {return descricao;}
}
