public class MainContar {

            public static int contarPorAutor(ContarLivros[] livros, String autor) {
                if (livros == null || autor == null) {
                    return 0;
                }
        
                int contador = 0;
                for (int i = 0; i < livros.length; i++) {
                    if (livros[i] != null && livros[i].getAutor() != null
                            && livros[i].getAutor().equalsIgnoreCase(autor)) {
                        contador++;
                    }
                }
                return contador;
            }

     public static void main(String[] args) {
            ContarLivros[] livros = new ContarLivros[5];
    
            livros[0] =new ContarLivros("Dom Casmurro", "Machado de Assis",35.90);
            livros[1] =new ContarLivros("Java: Como Programar","Deitel", 289.00);
            livros[2] =new ContarLivros("O Cortiço","Aluísio Azevedo", 29.90);
            livros[3] =new ContarLivros("Memórias Póstumas de Brás Cubas","Machado de Assis",42.50);
            livros[4] =new ContarLivros("Lógica de Programação","Forbellone", 89.90);
    
            
           for (int i = 0; i < livros.length; i++) {
                livros[i].exibir();

            }
               String autor1 = "Machado de Assis";
               String autor2 = "Clarice Lispector";
          
               System.out.printf("%s: %d livro(s)%n", autor1, contarPorAutor(livros, autor1));
               System.out.printf("%s: %d livro(s)%n", autor2, contarPorAutor(livros, autor2));
    }
}
