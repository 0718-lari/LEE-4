package object;

public class CarroCorrida {
        String piloto;
        int velocidadeAtual;
        boolean combustivel;
        int aceleracoesSeguidas;
    
        public CarroCorrida(String piloto) {
            this.piloto = piloto;
            this.velocidadeAtual = 0;
            this.combustivel = false;
            this.aceleracoesSeguidas = 0;
        }
    
        public void abastecer() {
            combustivel = true;
            System.out.println("Carro abastecido!");
        }
    
        public void acelerar() {
    
            if (!combustivel) {
                System.out.println("Tanque vazio!");
                return;
            }
    
            velocidadeAtual += 50;
    
            if (velocidadeAtual > 200) {
                velocidadeAtual = 200;
            }
    
            aceleracoesSeguidas++;
    
            System.out.println("Velocidade: " + velocidadeAtual + " km/h");
    
            if (aceleracoesSeguidas > 3) {
                combustivel = false;
                System.out.println("O combustível acabou!");
            }
        }
    
        public void frear() {
    
            velocidadeAtual -= 20;
    
            if (velocidadeAtual < 0) {
                velocidadeAtual = 0;
            }
    
            aceleracoesSeguidas = 0;
    
            System.out.println("Velocidade após frear: " + velocidadeAtual + " km/h");
        }
    }

