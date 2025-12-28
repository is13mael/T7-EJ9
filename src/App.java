public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[8];

        for(int i = 0; i < numeros.length; i++){
            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.printf("%nRESULTADO:%n");
        for(int n : numeros){
            if (n % 2 == 0) {
                System.out.println(n + " es par.");
            }else{
                System.out.println(n + " es impar.");
            }
        }
    }
}
