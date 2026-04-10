package senai.decorator.ingressos;

public enum Endereco {
    SELECIONE("Selecione..."),
    GOIANIA("Av. T-63, 1450 - Setor Bueno, Goiânia - GO"),
    CALDASNOVAS("Rua das Termas, 320 - Centro, Caldas Novas - GO"),
    BRASILIA("SHTN Trecho 2, Lote 5 - Asa Norte, Brasília - DF");

    private String descricao;

    Endereco(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
