class ContadorVocales {

    public static void main(String[] args) {

        char[] letras = {'a', 'b', 'e', 'f', 'i', 'o', 'p', 'u', 'x', 'a'};

        int contador = 0;

        for (int i = 0; i < letras.length; i++) {

            char c = letras[i];

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }

        System.out.println("Total de vocales encontradas: " + contador);
    }
}
