public class Main {
    public static void main(String[] args) {

        //este main foi desenvolvido com a ajuda de IA

        Sum exp1 = new Sum(new Number(10));
        exp1.add(new Number(20));
        exp1.add(new Number(30));

        System.out.println("10 + 20 + 30 = " + exp1.evaluate());

        Sum soma2 = new Sum(new Number(10));
        soma2.add(new Number(20));

        Mult exp2 = new Mult(soma2);
        exp2.add(new Number(5));

        System.out.println("(10 + 20) * 5 = " + exp2.evaluate());

        Subtraction sub3 = new Subtraction(new Number(100));
        sub3.add(new Number(20));

        Sum soma3 = new Sum(new Number(5));
        soma3.add(new Number(3));

        Div exp3 = new Div(sub3, soma3);

        System.out.println("(100 - 20) / (5 + 3) = " + exp3.evaluate());

        Sum somaEsq = new Sum(new Number(10));
        somaEsq.add(new Number(20));

        Mult ladoEsquerdo = new Mult(somaEsq);
        ladoEsquerdo.add(new Number(5));

        Div divDireita = new Div(new Number(100), new Number(4));

        Sum ladoDireito = new Sum(divDireita);
        ladoDireito.add(new Number(7));

        Subtraction expComplexa = new Subtraction(ladoEsquerdo);
        expComplexa.add(ladoDireito);

        System.out.println("((10 + 20) * 5) - ((100 / 4) + 7) = " + expComplexa.evaluate());
    }
}
