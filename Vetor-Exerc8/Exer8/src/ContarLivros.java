public class ContarLivros {
    private String livro;
        private double preco;
        private String autor;
   
        public ContarLivros(String livro, String autor, double preco){
           this.livro=livro;
           this.preco=preco;
           this.autor=autor;
        }
   
   
        public String getAutor(){
           return autor;
        }
   
        public String getLivro() {
            return livro;
        }
      
        public double getPreco() {
            return preco;
        }  
        
        public void exibir(){
           System.out.printf("Livro: %s| Autor: %s| Preço: R$%.2f%n",livro,autor,preco);
        }

}
