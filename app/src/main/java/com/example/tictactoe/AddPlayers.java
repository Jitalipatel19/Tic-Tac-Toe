package com.example.tictactoe;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.strictmode.IntentReceiverLeakedViolation;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class AddPlayers extends AppCompatActivity {
    TextView txtv1;
    EditText edt1,edt2;
    Button btnstart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_players);
        txtv1=findViewById(R.id.textView);
        edt1=findViewById(R.id.playerone);
        edt2=findViewById(R.id.playerone);
        btnstart=findViewById(R.id.btn_start);
        btnstart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(AddPlayers.this,GameActivity.class);
                startActivity(i);
            }
        });
    }
}