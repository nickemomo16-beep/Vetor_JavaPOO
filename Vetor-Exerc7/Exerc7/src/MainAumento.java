public class MainAumento {

    public static void main(String[] args) {

        Aumento[] funcionarios = new Aumento[4];
        funcionarios[0]= new Aumento("Ricardo", 2500.00);
        funcionarios[1]= new Aumento("Tereza",3200.00);
        funcionarios[2]= new Aumento("Josué",4100.00);
        funcionarios[3]= new Aumento("Marlene",1800.00);

         funcionarios[0].aumentarSalario(40.0);
        
       for (int i = 0; i < funcionarios.length; i++) {
            double salarioAntes = funcionarios[i].getsalario();
            
            if (funcionarios[i].aumentarSalario(10.0)) {
                double salarioDepois = funcionarios[i].getsalario();
                System.out.printf("%s | R$ %.2f -> R$ %.2f%n",
                        funcionarios[i].getnome(), salarioAntes, salarioDepois);
            }
        }
    }
}
