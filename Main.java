import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Cuántos mensajes quiere introducir?");
        int num= scanner.nextInt();
        String[] mensajes = new String[num];
        String[] mensajesCifrados = new String[num];
        scanner.nextLine();
        for(int i=0;i<num;i++){
            System.out.print("Mensaje "+(i+1)+":");
        mensajes[i] = scanner.nextLine();


        }

        System.out.println("Introduzca la clave de cifrado");
        int cifrado= scanner.nextInt();

        for(int i=0;i<num;i++){
            mensajesCifrados[i] = Cifrar(mensajes[i],cifrado);
        }

        for(int i=0;i<num;i++){
            System.out.print(mensajes[i]+" - " + mensajesCifrados[i]);
            System.out.println();

        }

            System.out.println(Cifrar("hqfxhqwur surjudpdgruhv pdfld-vhyhur",23)+ "2026");
    }

    public static String Cifrar (String mensaje, int clave){
        StringBuilder mensajeCifrado= new StringBuilder();
        int letra;
        int dif=0;
        boolean mayuscula = false;

        if(clave<0){
            clave=clave*-1;
        }

        if(clave>0&&clave<25){
            for(int i = 0; i < mensaje.length(); i++){
                mayuscula = false;
                letra= mensaje.charAt(i);


                if(letra!=32){
                    if(mensaje.charAt(i)<97){
                        mayuscula= true;
                    }
                    if(mayuscula) {
                        if (letra + clave >= 91) {
                             dif = (letra+clave)-91;
                            letra = 65 + dif;
                        } else {
                            letra = letra + clave;
                        }

                    }else {
                        if (letra + clave >= 123) {
                            dif = (letra+clave)-123;
                            letra = 97 + dif;
                        } else {
                            letra = letra + clave;
                        }
                    }
                }

                char letrax= (char)letra;
                mensajeCifrado.append(letrax);
            }
        }
        return mensajeCifrado.toString();
    }

    public static int crack (String mensaje){
        String abcdario = "abcdefghijklmnopqrstuvwxyz";
        int[] coincidencias= new int[25];
        int maxima=0;
        int letraE=0;

        for(int i = 0; i < mensaje.length(); i++){
            for(int j = 0; j < abcdario.length(); j++){
                if(mensaje.charAt(i)==abcdario.charAt(j)){
                    coincidencias[j]++;
                }
            }
        }

        for(int i = 0; i < 25; i++){
            //System.out.println("La letra "+abcdario.charAt(i)+" se repite "+coincidencias[i]);
            if(coincidencias[i]>maxima){
                maxima=coincidencias[i];
                letraE=i;

            }
        }
        System.out.println(letraE-4);

        return letraE-4;
    }
}