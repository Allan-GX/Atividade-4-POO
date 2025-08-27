public class Main {

    public static int som(int num1, int num2) {
        return num1 + num2;
    }
    public static int sub(int num1, int num2) {
        return num1 - num2;
    }
    public static int mul(int num1, int num2) {
        return num1 * num2;
    }
    public static int div(int num1, int num2) {
        return num1 / num2;
    }
    public static int exp(int num1, int num2) {
        return (int) Math.pow(num1, num2);
    }

    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        String operacao = args[1];
        int num2 = Integer.parseInt(args[2]);

        switch (operacao) {
            case "+" -> {
            int resultado = som(num1,num2);
            System.out.printf("O resultado da sua soma é: %d",resultado);
            }
            case "-" -> {
                int resultado = sub(num1,num2);
                System.out.printf("O resultado da sua subtração é: %d",resultado);
            }
            case "x" -> {
                int resultado = mul(num1,num2);
                System.out.printf("O resultado da sua multiplicação é: %d",resultado);
            }
            case "/" -> {
                int resultado = div(num1,num2);
                System.out.printf("O resultado da sua divisão é: %d",resultado);
            }
            case "^" -> {
                int resultado = exp(num1,num2);
                System.out.printf("O resultado da sua exponenciação é: %d",resultado);
            }

        }
    }
}
