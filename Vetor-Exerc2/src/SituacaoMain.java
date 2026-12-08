public class SituacaoMain {
public class MainAlunoExerc1 {
    public static void main(String[] args) {
      
        SituacaoAluno[] alunos = new SituacaoAluno[4];

        alunos[0] = new SituacaoAluno("Luiz", new double[]{8.0, 9.0});
        alunos[1] = new SituacaoAluno("Patrícia", new double[]{5.0, 6.0});
        alunos[2] = new SituacaoAluno("Severino", new double[]{7.0, 7.5});
        alunos[3] = new SituacaoAluno("Jackson", new double[]{9.0, 9.0});

    
        for (int i = 0; i < alunos.length; i++) {
            alunos[i].exibir();
          }  
          
  System.out.println("Alunos de aprovados: ");
          for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].CalcularMedia() >= 7.0) {
              System.out.println(alunos[i].getNome());
            }
       }       
    }
  }
}
