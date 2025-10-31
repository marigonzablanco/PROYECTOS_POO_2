package hazerta.com.presentacion.ejemploException;

public class ejemploException {
    public static void main(String[] args) {
        int [] numeros = new int[3];

        try {
            numeros [4]= 5;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("error: "+ e.getMessage());
        } finally {
            System.out.println("Ultima línea");
        }

    }
}
