import java.util.ArrayList;

public class Subtraction extends Expression{

    private ArrayList <Expression> expressions = new ArrayList<>();

    private Expression value;

    public Subtraction(Expression value){

        this.expressions.add(value);

    }

    public void add(Expression value) {

        this.expressions.add(value);

    }

    @Override
    public double evaluate(){

        double result = this.expressions.get(0).evaluate();

        for(int i = 1; i < this.expressions.size(); i++){

            result -= this.expressions.get(i).evaluate();

        }

        return result;

    }

}
