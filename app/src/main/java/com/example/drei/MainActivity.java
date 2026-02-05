package com.example.drei;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnA = findViewById(R.id.btnAdd);
        Button btnS = findViewById(R.id.btnSub);
        Button btnM = findViewById(R.id.btnMul);
        Button btnD = findViewById(R.id.btnDiv);
        Button btnR = findViewById(R.id.btnRem);
        Button btnClear = findViewById(R.id.btnClear);

        final EditText txtN1 = findViewById(R.id.editText1);
        final EditText txtN2 = findViewById(R.id.editText2);
        final TextView txtAns = findViewById(R.id.tctViewsAns);

        btnA.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n1 = Integer.parseInt(txtN1.getText().toString());
                int n2 = Integer.parseInt(txtN2.getText().toString());
                int ans = n1 + n2;
                txtAns.setText("The answer of " + n1 + " + " + n2 + " = " + ans);
            }
        });

        btnS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n1 = Integer.parseInt(txtN1.getText().toString());
                int n2 = Integer.parseInt(txtN2.getText().toString());
                int ans = n1 - n2;
                txtAns.setText("The answer of " + n1 + " - " + n2 + " = " + ans);
            }
        });

        btnM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n1 = Integer.parseInt(txtN1.getText().toString());
                int n2 = Integer.parseInt(txtN2.getText().toString());
                int ans = n1 * n2;
                txtAns.setText("The answer of " + n1 + " * " + n2 + " = " + ans);
            }
        });

        btnD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n1 = Integer.parseInt(txtN1.getText().toString());
                int n2 = Integer.parseInt(txtN2.getText().toString());

                if (n2 == 0) {
                    txtAns.setText("Cannot divide by zero");
                } else {
                    int ans = n1 / n2;
                    txtAns.setText("The answer of " + n1 + " / " + n2 + " = " + ans);
                }
            }
        });

        btnR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int n1 = Integer.parseInt(txtN1.getText().toString());
                int n2 = Integer.parseInt(txtN2.getText().toString());

                if (n2 == 0) {
                    txtAns.setText("Cannot calculate remainder with zero divisor");
                } else {
                    int remainder = n1 % n2;
                    txtAns.setText("The remainder of " + n1 + " % " + n2 + " = " + remainder);
                }
            }
        });

        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtN1.setText("");  // Clear the first input field
                txtN2.setText("");  // Clear the second input field
                txtAns.setText(""); // Clear the result display
            }
        });
    }
}
