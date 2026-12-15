import java.util.ArrayList;


public class Mult extends Expression{

    private Expression value;

    private ArrayList <Expression> expressions = new ArrayList<>();

    public Mult(Expression value){

        this.expressions.add(value);

    }

    public void add(Expression value) {

        this.expressions.add(value);

    }

    @Override
    public double evaluate(){

        double result = this.expressions.get(0).evaluate();

        for(int i = 1; i < this.expressions.size(); i++){

            result *= this.expressions.get(i).evaluate();

        }

        return result;

    }

}
