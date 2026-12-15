import java.util.ArrayList;

public class Div extends Expression{

    private Expression value;

    private ArrayList <Expression> expressions = new ArrayList<>();

    public Div(Expression value){

        this.expressions.add(value);

    }

    public Div(Expression value1, Expression value2) {

        this.expressions.add(value1);
        this.expressions.add(value2);

    }

    public void add(Expression value) {

        this.expressions.add(value);

    }

    @Override
    public double evaluate(){

        double result = this.expressions.get(0).evaluate();

        for(int i = 1; i < this.expressions.size(); i++){

            result /= this.expressions.get(i).evaluate();

        }

        return result;

    }

}

