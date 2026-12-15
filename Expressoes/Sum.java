import java.util.ArrayList;

public class Sum extends Expression{

    private Expression value;

    private ArrayList <Expression> expressions = new ArrayList<>();

    public Sum(Expression value){

        this.expressions.add(value);

    }

    public void add(Expression value) {

        this.expressions.add(value);

    }

    @Override
    public double evaluate(){

        double result = this.expressions.get(0).evaluate();

        for(int i = 1; i < this.expressions.size(); i++){

            result += this.expressions.get(i).evaluate();

        }

        return result;

    }

}
