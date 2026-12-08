public class MainBusca {

    static int buscarLivro(Busca[] alunos, String nome){
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equals(nome)) {
                return i;
            }
          
        }  return -1;
    }
 public static void main(String[] args) {

        Busca[] alunos = new Busca[4];

        alunos[0] = new Busca("Luiz", new double[]{8.0, 9.0});
        alunos[1] = new Busca("Patrícia", new double[]{5.0, 6.0});
        alunos[2] = new Busca("Severino", new double[]{7.0, 7.5});
        alunos[3] = new Busca("Jackson", new double[]{9.0, 9.0});

   
        for (int i = 0; i < alunos.length; i++) {
            alunos[i].exibir();

        }

        int pos = buscarLivro(alunos, "Severino");
        System.out.println("Severino: "+ pos);

        pos = buscarLivro(alunos, "Fernanda");
        if (pos == -1) {
            System.out.println("Fernanda: aluno(a) não encotrado(a).");
        } else {
            System.out.println("Fernanda na posição: "+pos);
        }
    }
}
