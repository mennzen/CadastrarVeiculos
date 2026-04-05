public class input {
    public static int scanInt(String message) {
        while (true) {
        try {
            int resultado = Integer.parseInt(IO.readln(message));
            return resultado;

        } catch (Exception e) {
            IO.println("Valor inválido! Digte um número inteiro.");

        }
      }
    }
}