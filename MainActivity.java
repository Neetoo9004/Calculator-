package com.example.mycalculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.mariuszgromada.math.mxparser.Expression;
import org.mariuszgromada.math.mxparser.mathcollection.*;

public class MainActivity extends AppCompatActivity {
private String input="",res="",btn="";
boolean issymbol=false;
TextView txtinput,txtres;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public void buttononclick(View v)
    {
        Button button=(Button)v;
         btn=button.getText().toString();
        switch (btn)
        {
            case "+":
            case "-":
            case "%":
            case "*":
            case "÷":
                //replace the last symbol if any present
                if(issymbol==true)
                {
                    txtinput=findViewById(R.id.txtinput);
                    String curExp=txtinput.getText().toString();
                    String newExp=curExp.substring(0,curExp.length()-1);
                    input=newExp;
                }
                issymbol=true;
                input=input+btn;
             break;
            case "C":
                issymbol=false;
                input="";
                txtres=findViewById(R.id.txtresult);
                txtres.setText("0");
            break;
            case "=":
                solveExp();
                txtres=findViewById(R.id.txtresult);
                input=txtres.getText().toString();
                break;
            default:
                issymbol=false;
                input=input+btn;
               solveExp();
                break;
        }
        txtinput=findViewById(R.id.txtinput);
       txtinput.setText(input);
    }
    public void solveExp()
    {
        Expression ex=new Expression(input);
       double res=ex.calculate();
       txtres=findViewById(R.id.txtresult);
       txtres.setText(String.valueOf(res));
    }
}