public class MainAluno {
 public static void main(String[] args) {
        NotasAluno[] alunos = new NotasAluno[4];

        alunos[0] = new NotasAluno("Luiz", new double[]{8.0, 9.0});
        alunos[1] = new NotasAluno("Patrícia", new double[]{5.0, 6.0});
        alunos[2] = new NotasAluno("Severino", new double[]{7.0, 7.5});
        alunos[3] = new NotasAluno("Jackson", new double[]{9.0, 9.0});

   
        for (int i = 0; i < alunos.length; i++) {
            alunos[i].exibir();

            }
            
   }  
}
