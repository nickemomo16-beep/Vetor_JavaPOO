public class Busca {
    private String nome;
       private double[] notas;
   
       public Busca(String nome, double[] notas) {
           this.nome = nome;
           this.notas = notas;
       }
   
       public String getNome() {
           return nome;
       }
   
       public double[] getNotas() {
           return notas;
       }
   
       public double CalcularMedia() {
          
           double soma = 0.0;
           for (int i = 0; i < notas.length; i++) {
               soma += notas[i];
           }
           return soma / notas.length;
       }
   
       public void exibir() {
           System.out.println(nome + " | média: " + CalcularMedia());
       }
}
