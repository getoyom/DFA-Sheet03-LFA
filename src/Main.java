//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final DFA01 dfa01 = new DFA01();
    private static final DFA02 dfa02 = new DFA02();
    public static void main(String[] args) {
        System.out.println("--- PRUEBAS DFA 01 ---");
        //Pruebas aceptadas
        System.out.println(dfa01.verificador("a"));
        System.out.println(dfa01.verificador("aabca"));
        System.out.println(dfa01.verificador("abaca"));
        System.out.println(dfa01.verificador("aabaaa"));
        System.out.println(dfa01.verificador("aabacaa"));
        System.out.println(dfa01.verificador("amanecera"));
        System.out.println(dfa01.verificador("abraracadabra"));
        System.out.println("aca debe ser todo false");
        //Pruebas inválidas
        System.out.println(dfa01.verificador("azbyxa"));
        System.out.println(dfa01.verificador("aabbccddaa"));
        System.out.println(dfa01.verificador("abcdefghijka"));
        System.out.println(dfa01.verificador(""));
        System.out.println(dfa01.verificador("b"));
        System.out.println(dfa01.verificador("aBa"));
        System.out.println(dfa01.verificador("a1a"));
        System.out.println(dfa01.verificador("a@a"));
        System.out.println(dfa01.verificador("a a"));
        System.out.println(dfa01.verificador("aZa"));
        System.out.println("----------------------");
        System.out.println("--- PRUEBAS DFA 02 ---");
        //Pruebas aceptadas
        System.out.println(dfa02.verificador02(""));
        System.out.println(dfa02.verificador02("0"));
        System.out.println(dfa02.verificador02("1"));
        System.out.println(dfa02.verificador02("00"));
        System.out.println(dfa02.verificador02("11"));
        System.out.println(dfa02.verificador02("110011"));
        System.out.println(dfa02.verificador02(0010011));
        System.out.println(dfa02.verificador02("11111"));
        System.out.println(dfa02.verificador02("1110"));
        System.out.println(dfa02.verificador02("0111"));
        System.out.println(dfa02.verificador02("00100100"));
        System.out.println(dfa02.verificador02("1100110011"));
        //Pruebas inválidas
        System.out.println("aca debe ser false");
        System.out.println(dfa02.verificador02("000"));
        System.out.println(dfa02.verificador02("0001"));
        System.out.println(dfa02.verificador02("1000"));
        System.out.println(dfa02.verificador02(10001));
        System.out.println(dfa02.verificador02(1110000));
        System.out.println("----------------------");
    }
}