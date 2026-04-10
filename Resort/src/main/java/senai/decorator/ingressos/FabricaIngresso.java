package senai.decorator.ingressos;

import java.time.LocalDate;

public class FabricaIngresso {

    private static FabricaIngresso instance;

    private FabricaIngresso() {}

    public static FabricaIngresso getInstance(){
        if(instance == null){
            instance = new FabricaIngresso();
        }
        return instance;
    }

    public static Ingresso criarIngresso(TiposIngresso tipo, LocalDate data, Endereco endereco){

        switch(tipo){
            case ADULTO: {
                return new IngressoAdulto(data, endereco);
            }
            case JOVEM: {
                return new IngressoJovem(data, endereco);
            }
            case CRIANCA: {
                return new IngressoCrianca(data, endereco);
            }
            default: {
                throw new IllegalArgumentException("Erro: tipo inválido");
            }
        }
    }
}
