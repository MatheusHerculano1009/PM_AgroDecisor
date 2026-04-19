import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AgroDecisor {

    public static void main (String [] args) {

        Scanner scanner = new Scanner(System.in);
        int qteEntrada = scanner.nextInt();
        scanner.nextLine();
        List<String> lista = new ArrayList<>();
        while (qteEntrada < 1 || qteEntrada > 1000){
            System.out.println("Valor inválido! Deve estar entre 1 e 1000.");
            qteEntrada = scanner.nextInt();
        }
        int i = 0;
        while (i < qteEntrada) {
            String mensagem = "";
            String condicoes = scanner.nextLine(); 
            String[] vetor = condicoes.split(" ");
            if (isNumerico(vetor[0])) {
                double temp = Double.parseDouble(vetor[0]);
                if (isNumerico(vetor[1])) {
                    double umidade = Double.parseDouble(vetor[1]);
                    if(vetor[2].equals("0") || vetor[2].equals("1")){
                        if (vetor[2].equals("1")){
                            mensagem = "NAO REGAR";
                        } else {
                            if (temp > 30.0 && umidade < 50.0){
                                mensagem = "REGAR";
                            } else {
                                mensagem = "NAO REGAR";
                            }
                        }
                    }
                }
                lista.add(mensagem);
                i++;
            } else {
                System.out.println("Valores Invalidos");
            }
        }
        for (int j = 0; j < lista.size(); j++){
            System.out.println(lista.get(j));
        }
    }

    public static boolean isNumerico(String valor){
        boolean opcao;
        try {
            double valorNumerico = Double.parseDouble(valor);
            return true;
        } catch (NumberFormatException e){
            return false;
        }
    }
    
}
