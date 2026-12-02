```mermaid
classDiagram
    class Veiculo{
        <<abstract>>
        - id: String
        - velocidadeAtual: double
        + VELOCIDADE_MAXIMA double$ = 200
        + acelerar(intensidade: double) void
        + frear(intensidade: double) void
        
    }
    
    class Anfibio{
        <<interface>>
        + CAPACIDADE_MAX_LASTRO: double$ = 100
        + recolherRodas() boolean
        + esvaziarLastro() void
    }
    
    class Conversivel{
        <<interface>>
        + abrirCapota() boolean
        + fecharCapota() boolean
    }
    
    class TracaoIntegral{
        <<interface>>
        + ativarTracao() void
        + desativarTracao() void
    }
    
    class FerrariPortofino {
        - capotaAberta: boolean
        - controleDeEstabilidade: boolean
        + FerrariPortofino(id: String)
        + abrirCapota() boolean
        + fecharCapota() boolean
        + ligarControleDeEstabilidade() void
        + desligarControleDeEstabilidade() void
    }
    
    class ChevroletS10 {
        - cacambaAberta: boolean
        - tracaoIntegral: boolean
        + ChevroletS10(id: String)
        + abrirCacamba() void
        + fecharCacamba() void
        + ativarTracao() void
        + desativarTracao() void
    }
    
    class WaterCarPanther{
        - temperaturaMiniGeladeira: double
        - volumeDoLastro: double
        + WaterCarPanther(id: String)
        + recolherRodas() boolean
        + esvaziarLastro() void
        + abrirCapota() boolean
        + fecharCapota() boolean
        + ativarTracao() void
        + desativarTracao() void
        
    }
    
    Veiculo <|-- FerrariPortofino
    Veiculo <|-- ChevroletS10
    Veiculo <|-- WaterCarPanther
    
    Conversivel <|..FerrariPortofino
    TracaoIntegral <|..ChevroletS10
    Anfibio <|.. WaterCarPanther
    Conversivel <|..WaterCarPanther
    TracaoIntegral<|.. WaterCarPanther
    
```