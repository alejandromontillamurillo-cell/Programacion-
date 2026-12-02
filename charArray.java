package src.ud3.examen;

public class charArray {
	
	    public static void main(String[] args) {

	        String saludo="Hola";
	        char[] caracter=saludo.toCharArray();

	        for (int i = 0; i < caracter.length; i++) {
	           System.out.println(caracter[i]);
	        }

	        System.out.println();
	        
	        for (char c:caracter) {
	        	
	            System.out.println(c);
	        }
	    }
	}
