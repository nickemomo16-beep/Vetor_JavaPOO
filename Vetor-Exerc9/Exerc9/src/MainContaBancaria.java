public class MainContaBancaria {
     public static void main(String[] args) {
             ContaBancaria[] contas = new ContaBancaria[4];
                contas [0] = new ContaBancaria("José Almeida", 400.0);
                contas [1] = new ContaBancaria("Francisca Lima", 1200.0);
                contas [2] = new ContaBancaria("Raimundo Costa", 300.0);
                contas [3] = new ContaBancaria("Valéria Nunes", 150.0);
            
    
            for (int i = 0; i < contas.length; i++) {
                if (contas[i].getSaldo() < 500.0) {
                    contas[i].depositar(100.0);
                }
            }
    
            for (int i = 0; i < contas.length; i++) {
                System.out.println(contas[i].getTitular() + " | " + contas[i].getSaldo());
            }
        }
}
