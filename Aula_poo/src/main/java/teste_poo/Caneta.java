package teste_poo;

public class Caneta {

    /*----------------Definição dos atributos----------------*/
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;

    /*----------------Criação dos métodos----------------*/

    void rabiscar(){
        if(this.tampada == true) {
            System.out.println("ERRO! Você não pode rabiscar com a caneta tampada");
        }else if (this.carga <1) {
            System.out.println("Não Pode rabiscar!");
        }else{
            System.out.println("Pode rabiscar à vontade! :)");
        }
    }

    void desenhar(){
        if(this.tampada == true){
            System.out.println("ERRO! Você não pode desenhar com a caneta tampada");
        }else if (this.carga <1) {
            System.out.println("Não Pode desenhar!");
        }else{
            System.out.println("Pode desenhar à vontade! :)");
        }
    }

    void escrever(){
        if(this.tampada == true){
            System.out.println("ERRO! Você não pode escrever com a caneta tampada");
        }else if (this.carga <1) {
            System.out.println("Não Pode escrever!");
        }else{
            System.out.println("Pode escrever à vontade! :)");
        }
    }

    void pintar(){
        if(this.tampada == true){
            System.out.println("ERRO! Você não pode pintar com a caneta tampada");
        }else if (this.carga <1) {
            System.out.println("Não Pode pintar!");
        }else{
            System.out.println("Pode pintar à vontade! :)");
        }
    }

    void tampar(){
        this.tampada = true;
    }

    void destampar(){
        this.tampada = false;
    }

    /*----------------Definição do estado atual----------------*/

    void estado(){

        System.out.println("Esta caneta é do modelo:" + this.modelo);
        System.out.println("Esta caneta tem a cor:" + this.cor);
        System.out.println("Esta caneta tem a ponta:" + this.ponta);
        System.out.println("Esta caneta está com a carga em:" + this.carga + "%");
        System.out.println("Esta caneta está tampada?" + this.tampada);
    }
}
