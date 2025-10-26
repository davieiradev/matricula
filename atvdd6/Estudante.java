package atvdd6;

public class Estudante  extends Pessoa{
    private int matricula;
    private double nota1;
    private double nota2;

    public Estudante( int matricula, double nota1, double nota2, String nome, String endereco, String cpf){
        super(nome, endereco, cpf);
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

 
    public int getMatricula(){
        return this.matricula;
    }

    public void setMatricula(int matricula){
        this.matricula = matricula;
    }

   
    public double getNota1(){
        return this.nota1;
    }

    public void setNota1(double nota1){
        this.nota1 = nota1;
    }

    public double getNota2(){
        return this.nota2 = nota2;
    }

    public double calcularMedia(){
        return (this.nota1 + this.nota2)/2;
    }

    @Override
        public void exibirInformacoes(){
       super.exibirInformacoes();
       System.out.println("matricula: " +matricula);
       System.out.println("nota1: "+nota1);
       System.out.println("nota2: "+nota2);
    }

    public String situacao(){
        if (calcularMedia() < 6) {
            return "Reprovado";
        }else{
            return "Aprovado";
        }
    }
}
