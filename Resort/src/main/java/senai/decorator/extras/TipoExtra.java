package senai.decorator.extras;

public enum TipoExtra {
    ACESSO_VIP("Acesso Vip", "Acesso exclusivo a áreas premium com conforto e atendimento diferenciado."),
    OPEN_BAR("Open Bar", "Bebidas liberadas durante toda a estadia (alcoólicas apenas para adultos)."),
    ALL_INCLUSIVE("All Inclusive", "Acesso ilimitado a comidas, bebidas e serviços durante a estadia."),
    ALMOCO_INCLUSO("Almoço Incluso", "Direito a consumir até 800g no almoço no horário programado."),
    SPA("Spa", "Serviços de relaxamento: massagens, sauna e tratamentos estéticos."),
    MERGULHO("Mergulho", "Atividade aquática acompanhada por instrutor para explorar o subaquático."),
    TIROLESA("Tirolesa", "Aventura radical com descida em cabo de aço sobre as piscinas."),
    CAIAQUE("Caiaque", "Atividade aquática recreativa com canoa em áreas seguras.");

    private final String nome;
    private final String descricao;

    TipoExtra(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }

    @Override
    public String toString() { return nome; }
}