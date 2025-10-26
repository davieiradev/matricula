package atvdd6;
import java.util.*;
public class Main {
    public static void main(String[]args){
       Scanner scan = new Scanner(System.in);
       List<Estudante> estu = new ArrayList<>(); 

       while (true) {
        int op = scan.nextInt();

        switch (op) {
            case 1:
               String nome = scan.nextLine();
               String cpf = scan.next();
               String endereco = scan.nextLine();
               int matricula = scan.nextInt();
               double nota1 = scan.nextDouble();
               double nota2 = scan.nextDouble();
               Estudante estudante = new Estudante(matricula, nota1, nota2, nome, endereco, cpf);
               estu.add(estudante);
                break;
            case 2:
            int consulta = scan.nextInt();
            for ( Estudante e : estu) {
                if (e.getMatricula() == consulta) {
                    System.out.println(e.calcularMedia());
                }
            }
            break;

            case 3:
            int consulta2 = scan.nextInt();
            for (Estudante e : estu) {
                if (e.getMatricula() == consulta2) {
                    System.out.println("Encontrado"); 
                }
                
            }
            break;
            case 4:
            String consulta3 = scan.next();
            for (Estudante e : estu) {
                if (e.getEndereco().equals(consulta3)) {
                    System.out.println(e.getEndereco());
                }
            }
            break;

            case 5:
            double mediaTurma = 0;
            double soma = 0;
            for (Estudante e : estu) {
                soma += e.calcularMedia();
            }
            mediaTurma = soma/estu.size();
            break;
            case 6:
            for (Estudante e : estu) {
                if (e.situacao().equals("Reprovado")) {
                    System.out.println(e.getNome());
                }
            }
            break;
            case 7:
            return;
            default:
                break;
        }
       }
    }   
}
