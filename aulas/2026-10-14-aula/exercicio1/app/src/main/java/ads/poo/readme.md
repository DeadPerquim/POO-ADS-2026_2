```mermaid
classDiagram
    direction BT
    
    class Produto{
        - codigo: int
        - numSerie: int
        - modelo: String
        - peso: double
        - dimensao: Dimensao
        + Produto()
    }
    
    class Dimensao {
        - altura : int
        - largura : int
        - profundidade : int
    }
    
    class Telefone{
        tipo: ETipo 
    }
    
    class SemFio{
        - frequencia: double
        - canais: int
        - distanciaOperacao: double
    }
    
    class ETipo{
        <<enumeration>>
        BOTAO
        DISCO
    }
    
    class Pager{
        - numLinhasDisplay: int
    }

direction LR

    Produto *--> Dimensao
    Produto <|-- Telefone
    Telefone <|-- SemFio
    Telefone --> ETipo
    Produto <|-- Pager
```