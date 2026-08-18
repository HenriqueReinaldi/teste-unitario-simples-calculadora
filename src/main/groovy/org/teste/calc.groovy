package org.teste

class calc {

    static int soma(int a, int b){
        return a + b
    }

    static int sub(int a, int b){
        return a - b
    }

    static int mult(int a, int b){
        return a * b
    }

    static int div(int a, int b){
        if (b == 0) throw new ArithmeticException("b nao pode ser 0")

        return a / b
    }

}
