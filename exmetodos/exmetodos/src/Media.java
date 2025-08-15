import java.util.Scanner;

public class Media {

    public static void main(String[] args) {
        Equacao calculo = new Equacao();
        Scanner entrada = new Scanner(System.in);
        float n1;
        float n2;
        float n3;

        System.out.println("Digite o valor para a variavel A: ");
        calculo.a = entrada.nextFloat();

        System.out.println("Digite o valor para a variavel B: ");
        calculo.b  = entrada.nextFloat();

        System.out.println("Digite o valor para a variavel C: ");
        calculo.c = entrada.nextFloat();

        calculo.calcDelta();
        System.out.println("O delta da Equação é: " + calculo.delta);
        calculo.raiz();
        System.out.println(" " + calculo.raiz());
    }
}
