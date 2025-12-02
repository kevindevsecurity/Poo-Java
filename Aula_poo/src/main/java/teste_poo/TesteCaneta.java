package teste_poo;

public class TesteCaneta {
    public static void main(String[] args) {

        Caneta caneta1 = new Caneta();

        caneta1.modelo="esferográfica";
        caneta1.cor="azul";
        caneta1.ponta=0.5f;
        caneta1.carga=90; /*se mudar para carga 0, você não pode fazer nada*/
        /*/caneta1.tampada=true;*/

        caneta1.destampar();
        caneta1.estado();
        caneta1.rabiscar();
        caneta1.desenhar();
        caneta1.escrever();
        caneta1.pintar();

        System.out.println("-------------------------------------------");
        System.out.println("CANETA 2");

        Caneta caneta2 = new Caneta();

        caneta2.modelo="Rollerball";
        caneta2.cor="preta";
        caneta2.ponta=0.6f;
        caneta2.carga=95; /*se mudar para carga 0, você não pode fazer nada*/
        /*caneta2.tampada=true;*/

        caneta2.destampar();
        caneta2.estado();
        caneta2.rabiscar();
        caneta2.desenhar();
        caneta2.escrever();
        caneta2.pintar();

        System.out.println("-------------------------------------------");
        System.out.println("CANETA 3");

        Caneta caneta3 = new Caneta();

        caneta3.modelo="Gel";
        caneta3.cor="vermelha";
        caneta3.ponta=0.7f;
        caneta3.carga=75; /*se mudar para carga 0, você não pode fazer nada*/
        /*caneta3.tampada=true;*/

        caneta3.destampar();
        caneta3.estado();
        caneta3.rabiscar();
        caneta3.desenhar();
        caneta3.escrever();
        caneta3.pintar();
    }
}
