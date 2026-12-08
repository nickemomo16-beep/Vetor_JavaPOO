public class Aumento {
     private String nome;
     private double salario;

     public Aumento(String nome, double salario) {
        this.nome= nome;
        this.salario= salario;
     }

     public String getnome(){
         return nome;
     }

     public double getsalario(){
         return salario;
     }

     public boolean aumentarSalario(double percentual){

        if (percentual <=0 || percentual > 30) {
            System.out.println("Percentual inválido.");
            return false;
        }
        this.salario+= this.salario * (percentual / 100);
        return true;
     }
}
