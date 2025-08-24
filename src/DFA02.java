public class DFA02 {

    public DFA02() {}
    //Dado el siguiente lenguaje L = {secuencias de 0´s y 1´ | no pueden aparecer 3 símbolos “0” consecutivos}.
    // Diseñe una gramática regular que reconozca dicho lenguaje.
    public boolean verificador02(String texto){
        return comprobar(texto);
    }

    public boolean verificador02(int input){
        String texto = Integer.toString(input);
        return comprobar(texto);
    }

    private boolean comprobar(String texto) {
        int cont = 0;
        for(char c : texto.toCharArray()) {
            if(c == '0'){
                cont++;
                if(cont == 3){
                    return false;
                }
            }
            else if(c == '1'){
                cont = 0;
            }
        }
        return true;
    }
}
