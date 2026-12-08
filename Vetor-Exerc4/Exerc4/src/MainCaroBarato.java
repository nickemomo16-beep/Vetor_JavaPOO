public class MainCaroBarato {
 public static void main(String[] args) {
        CaroBarato[] livros = new CaroBarato[5];

        livros[0] = new CaroBarato("Dom Casmurro", "Machado de Assis",35.90);
        livros[1] = new CaroBarato("Java: Como Programar","Deitel", 289.00);
        livros[2] = new CaroBarato("O Cortiço","Aluísio Azevedo", 29.90);
        livros[3] = new CaroBarato("Memórias Póstumas de Brás Cubas","Machado de Assís",42.50);
        livros[4] = new CaroBarato("Lógica de Programação","Forbellone", 89.90);

       double total = 0.0;
       CaroBarato maiorValor = livros[0];
       CaroBarato menorValor = livros[0];
        
       for (int i = 0; i < livros.length; i++) {
            livros[i].exibir();
            total += livros[i].getPreco();

            if (livros[i].getPreco() < menorValor.getPreco()) {
                menorValor = livros[i];
            }

            if (livros[i].getPreco() > maiorValor.getPreco()) {
                maiorValor = livros[i];
                
            }

        }
         
        //soma e media
        double precoMedio = total / livros.length;
        System.out.printf( "Total: R$ %.2f%n", total);
        System.out.printf( "Preço médio: R$ %.2f%n", precoMedio);

        //maior e menor preço
        
        System.out.printf("Mais barato: %s (R$ %.2f)%n", maiorValor.getLivro(), maiorValor.getPreco());
        System.out.printf("Mais barato: %s (R$ %.2f)%n", menorValor.getLivro(), menorValor.getPreco());
       
    }
}
