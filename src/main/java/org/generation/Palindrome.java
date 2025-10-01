package org.generation;

public class Palindrome {

    String palabra;

    public boolean isPalindrome(String palabra){
        //Pasamos el string a minusculas y quitamos los espacios con replace
        String lowerPalarba = palabra.toLowerCase().replace(" ", "");
        // inicializamos la varible donde se va a gaurdar los caracteres del string origen
        String nuevaPalabra = "";
        //iteramos cada caractater del primer string, empezando desde el ultimos caracter
        // hasta el primero, vamos disminuyendo el inice gracias a i--
        for(int i= lowerPalarba.length() - 1; i>=0; i--){
            //aqui justo vamos guardando cada caracter en nuevaPalabra
            nuevaPalabra += lowerPalarba.charAt(i);
        }
        //retornamos la comparacion del primer String con el nuevo
        return lowerPalarba.equals(nuevaPalabra);
    }


}
