package com.example.kalkulator;
import java.util.*;
import java.lang.*;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import org.mariuszgromada.math.mxparser.Expression;

public class AdvancedCalculatorActivity extends AppCompatActivity implements View.OnClickListener {


    TextView result_tv, operation_tv;
    MaterialButton button_Sqrt, button_Power, button_Power_Y, button_Percent, button_Log, button_Ln ,button_Sin, button_Cos, button_Tan;
    MaterialButton button_C, button_AC, button_ChangeSign, button_Dot, button_Equals, button_OpenBracket, button_CloseBracket;
    MaterialButton button_Divide, button_Multiply, button_Subtract, button_Sum;
    MaterialButton button_0, button_1, button_2, button_3, button_4, button_5, button_6, button_7, button_8, button_9;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.advanced_calc);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.advanced_calc), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        result_tv = findViewById(R.id.result_tv);
        operation_tv = findViewById(R.id.operation_tv);

        assignID(button_Sqrt, R.id.button_sqrt);
        assignID(button_Power, R.id.button_power);
        assignID(button_Power_Y, R.id.button_power_y);
        assignID(button_Percent, R.id.button_percent);
        assignID(button_Log, R.id.button_log);
        assignID(button_Ln, R.id.button_ln);
        assignID(button_Sin, R.id.button_sin);
        assignID(button_Cos, R.id.button_cos);
        assignID(button_Tan, R.id.button_tan);

        assignID(button_C, R.id.button_c);
        assignID(button_AC, R.id.button_ac);
        assignID(button_ChangeSign, R.id.button_change_sign);
        assignID(button_Dot, R.id.button_dot);
        assignID(button_Equals, R.id.button_equals);
        assignID(button_Divide, R.id.button_divide);
        assignID(button_Multiply, R.id.button_multipy);
        assignID(button_Subtract, R.id.button_sub);
        assignID(button_Sum, R.id.button_sum);
        assignID(button_OpenBracket, R.id.button_open_bracket);
        assignID(button_CloseBracket, R.id.button_close_bracket);
        assignID(button_0, R.id.button_0);
        assignID(button_1, R.id.button_1);
        assignID(button_2, R.id.button_2);
        assignID(button_3, R.id.button_3);
        assignID(button_4, R.id.button_4);
        assignID(button_5, R.id.button_5);
        assignID(button_6, R.id.button_6);
        assignID(button_7, R.id.button_7);
        assignID(button_8, R.id.button_8);
        assignID(button_9, R.id.button_9);
    }



    void assignID(MaterialButton but, int id)
    {
        but = findViewById(id);
        but.setOnClickListener(this);
    }

    @Override
    public void onClick(View view)
    {
        MaterialButton button = (MaterialButton) view;
        String buttontext = button.getText().toString();
        if(buttontext.equals("AC"))
        {
            operation_tv.setText("0");
            result_tv.setText("0");
        }
        else if (buttontext.equals("C"))
        {
            if(operation_tv.getText().toString().length() == 1)
            {
                operation_tv.setText("0");
            }
            else if(!operation_tv.getText().toString().equals("0"))
            {
                String delete_text = operation_tv.getText().toString();
                char ch;
                ch = delete_text.charAt(delete_text.length()-1);
                if(ch == ')')
                {
                    for (int i = operation_tv.getText().toString().length() - 1; ; i--)
                    {
                        ch = delete_text.charAt(i);
                        if(ch != '×' && ch != '+' && ch != '-' && ch != '/')
                        {
                            delete_text = delete_text.substring(0, delete_text.length()-1);
                        }
                        else
                            break;
                    }
                }
                else
                    delete_text = delete_text.substring(0, delete_text.length()-1);
                operation_tv.setText(delete_text);
            }
        }
        else if(operation_tv.getText().toString().length() >= 24)
        {
            Toast.makeText(getApplicationContext(), "Wprowadzony tekst jest zbyt długi", Toast.LENGTH_SHORT).show();
        }
        else if(buttontext.equals("×") || buttontext.equals("+") || buttontext.equals("/"))
        {
            String to_insert_operation = operation_tv.getText().toString();
            if(to_insert_operation.charAt(to_insert_operation.length()-1) == '(')
            {
                Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
            }
            else if(((to_insert_operation.charAt(to_insert_operation.length()-1) == '×') || (to_insert_operation.charAt(to_insert_operation.length()-1) == '+') || (to_insert_operation.charAt(to_insert_operation.length()-1) == '-') || (to_insert_operation.charAt(to_insert_operation.length()-1) == '/')) && (buttontext.equals("×") || buttontext.equals("+") || buttontext.equals("-") || buttontext.equals("/")))
            {
                if(to_insert_operation.charAt(to_insert_operation.length()-2) == '(')
                {
                    Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    to_insert_operation = to_insert_operation.substring(0, to_insert_operation.length()-1);
                    to_insert_operation = to_insert_operation + buttontext;
                    operation_tv.setText(to_insert_operation);
                }
            }
            else
            {
                to_insert_operation = to_insert_operation + buttontext;
                operation_tv.setText(to_insert_operation);
            }
        }
        else if (buttontext.equals("%") || buttontext.equals("."))
        {
            String to_insert_operation = operation_tv.getText().toString();
            char ch = to_insert_operation.charAt(to_insert_operation.length()-1);
            if(!Character.isDigit(ch))
                Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
            else
            {
                boolean dot = false;
                for (int i = operation_tv.getText().toString().length() - 1; i>0 ; i--)
                {
                    ch = to_insert_operation.charAt(i);
                    if(ch == '×' || ch == '+' || ch == '-' || ch == '/')
                        break;
                    if(ch=='.')
                        dot = true;
                }
                if(!dot)
                {
                    to_insert_operation = to_insert_operation + buttontext;
                    operation_tv.setText(to_insert_operation);
                }
                else
                {
                    Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
                }
            }
        }
        else if (buttontext.equals("X^Y"))
        {
            String to_insert_operation = operation_tv.getText().toString();
            char ch = to_insert_operation.charAt(to_insert_operation.length()-1);
            if(!Character.isDigit(ch) && ch != ')' && ch != '%')
            {
                Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
            }
            else
            {
                to_insert_operation = to_insert_operation + "^";
                operation_tv.setText(to_insert_operation);
            }
        }
        else if (buttontext.equals("("))
        {
            String to_insert_operation = operation_tv.getText().toString();
            char ch = to_insert_operation.charAt(to_insert_operation.length()-1);
            if(ch != '×' && ch != '+' && ch != '-' && ch != '/')
                to_insert_operation = to_insert_operation + "×";
            to_insert_operation = to_insert_operation + buttontext;
            operation_tv.setText(to_insert_operation);
        }
        else if (buttontext.equals(")"))
        {
            String to_insert_operation = operation_tv.getText().toString();
            int bracketCounterOpen = 0, bracketCounterClose = 0;
            if(to_insert_operation.charAt(to_insert_operation.length()-1) == '('|| to_insert_operation.charAt(to_insert_operation.length()-1) == '^')
                Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
            else
            {
                for (int i = 0; i< to_insert_operation.length(); i++)
                {
                    if(to_insert_operation.charAt(i) == '(')
                        bracketCounterOpen++;
                    else if(to_insert_operation.charAt(i) == ')')
                        bracketCounterClose++;
                }
                if(bracketCounterClose >= bracketCounterOpen)
                {
                    Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
                }
                else if((to_insert_operation.charAt(to_insert_operation.length()-1) == '×') || (to_insert_operation.charAt(to_insert_operation.length()-1) == '+') || (to_insert_operation.charAt(to_insert_operation.length()-1) == '-') || (to_insert_operation.charAt(to_insert_operation.length()-1) == '/'))
                {
                    Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    to_insert_operation = to_insert_operation + ")";
                    operation_tv.setText(to_insert_operation);
                }
            }
        }
        else if (buttontext.equals("X^2"))
        {
            String to_insert_operation = operation_tv.getText().toString();
            char ch = to_insert_operation.charAt(to_insert_operation.length()-1);

            if(!Character.isDigit(ch) && ch != ')' && ch != '%')
            {
                Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
            }
            else
            {
                to_insert_operation = to_insert_operation + "^2";
                operation_tv.setText(to_insert_operation);
            }
        }
        else if (buttontext.equals("SIN") || buttontext.equals("COS") || buttontext.equals("TAN") || buttontext.equals("LG") || buttontext.equals("LN") || buttontext.equals("SQRT") )
        {
            String to_insert_operation = operation_tv.getText().toString();
            char ch = to_insert_operation.charAt(to_insert_operation.length()-1);
            if(ch != '×' && ch != '+' && ch != '-' && ch != '/' && ch != '(')
                to_insert_operation = to_insert_operation + "×";
            to_insert_operation = to_insert_operation + buttontext.toLowerCase() + "(";
            operation_tv.setText(to_insert_operation);
        }
        else if (buttontext.equals("+/-"))
        {
            String to_insert_operation = operation_tv.getText().toString();
            char ch = to_insert_operation.charAt(to_insert_operation.length()-1);
            if(ch != '×' && ch != '+' && ch != '-' && ch != '/' && ch != '(')
                to_insert_operation = to_insert_operation + "×";
            to_insert_operation = to_insert_operation + "(-";
            operation_tv.setText(to_insert_operation);
        }
        else if(buttontext.equals("="))
        {
            Expression expression = new Expression(operation_tv.getText().toString());
            double result = expression.calculate();
            result_tv.setText(Double.toString(result));
            if(result_tv.getText().equals("NaN"))
            {
                Toast.makeText(getApplicationContext(), "Nieprawidłowy format", Toast.LENGTH_SHORT).show();
            }
        }
        else
        {
            String operation_string = operation_tv.getText().toString();
            if(operation_string.equals("0") && Character.isDigit(buttontext.charAt(0)))
            {
                operation_tv.setText("");
                operation_string = "";
            }
            else if((operation_string.charAt(operation_string.length()-1) == ')' || operation_string.charAt(operation_string.length()-1) == '%' ) && !buttontext.equals("×") && !buttontext.equals("+") && !buttontext.equals("-") && !buttontext.equals("/"))
            {
                operation_string = operation_string + "×";
            }

            String buttonText = button.getText().toString();
            String operation = operation_string;

            operation = operation + buttonText;
            operation_tv.setText(operation);
        }
    }
    @Override
    protected void onSaveInstanceState(Bundle outState)
    {
        outState.putString("operation", operation_tv.getText().toString());
        super.onSaveInstanceState(outState);
    }
    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState){
        operation_tv.setText(savedInstanceState.getString("operation"));
        super.onRestoreInstanceState(savedInstanceState);
    }

}
