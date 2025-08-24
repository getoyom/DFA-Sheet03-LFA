public class DFA01 {
    public DFA01() {}
//DFA que acepte como válidas todas las cadenas de letras minúsculas que comiencen y terminen con
// la letra "a", y además la cantidad de letras "a" en la cadena sea impar.
    public boolean verificador(String texto) {
        // Verificar cadena vacía
        if (texto == null || texto.isEmpty()) {
            return false;
        }

        // Verificar que comience y termine con 'a'
        if (texto.charAt(0) != 'a' || texto.charAt(texto.length()-1) != 'a') {
            return false;
        }

        int cont = 0;
        // Verificar que solo contenga minúsculas
        for (char c : texto.toCharArray()) {
            if (c < 'a' || c > 'z') {  // No es letra min
                return false;
            }
            if (c == 'a') {
                cont++;
            }
        }

        // verificar que las a's sean impares
        return cont % 2 == 1;
    }
}
