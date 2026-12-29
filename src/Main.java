public class Main {
   public static void main(String[] args) {
      int saldo = 3000;
      int saque = 800;
      int limiteSaque = 1000;
      boolean contaAtiva = true;

      if (!contaAtiva) {
         System.out.println("conta inativa");
      } else if (saque <= 0) {
         System.out.println("Valor inválido");
      } else if (saque > limiteSaque) {
         System.out.println("Limite de saque excedido");
      } else if (saldo < saque) {
         System.out.println("saldo insuficiente");
      } else {
         saldo -= saque;
         System.out.println("saque autorizado");
      }
      System.out.println("Saldo final: " + saldo);

   }


}






