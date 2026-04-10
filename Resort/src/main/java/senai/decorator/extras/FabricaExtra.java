package senai.decorator.extras;

import senai.decorator.ingressos.Ingresso;

public class FabricaExtra {

    private static FabricaExtra instance;

    private FabricaExtra() {}

    public static FabricaExtra getInstance(){
        if(instance == null){
            instance = new FabricaExtra();
        }
        return instance;
    }

    public Ingresso adicionarExtra(Ingresso ingresso, TipoExtra tipo){

        switch (tipo){
            case ACESSO_VIP:{
                return new AcessoVip(ingresso);
            }
            case ALL_INCLUSIVE:{
                return new AllInclusive(ingresso);
            }
            case OPEN_BAR:{
                return new OpenBar(ingresso);
            }
            case ALMOCO_INCLUSO:{
                return new AlmocoIncluso(ingresso);
            }
            case SPA:{
                return new Spa(ingresso);
            }
            case MERGULHO:{
                return new Mergulho(ingresso);
            }
            case CAIAQUE:{
                return new Caiaque(ingresso);
            }
            case TIROLESA:{
                return new Tirolesa(ingresso);
            }
            default:{
                throw new IllegalArgumentException("Erro: tipo inválido");
            }
        }
    }
}
