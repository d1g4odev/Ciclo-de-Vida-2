package com.example.ciclodevida;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EnderecoActivity extends AppCompatActivity {
    
    private static final String TAG = "EnderecoActivity";
    private static final String PREFS_NAME = "UserData";
    private static final String KEY_RUA = "rua";
    private static final String KEY_CIDADE = "cidade";
    
    private EditText editTextRua;
    private EditText editTextCidade;
    private Button buttonVoltar;
    private Button buttonProximo;
    private SharedPreferences sharedPreferences;
    
    private String nome;
    private String email;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_endereco);
        
        Log.d(TAG, "onCreate: Activity criada");
        
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        
        editTextRua = findViewById(R.id.editTextRua);
        editTextCidade = findViewById(R.id.editTextCidade);
        buttonVoltar = findViewById(R.id.buttonVoltar);
        buttonProximo = findViewById(R.id.buttonProximo);
        
        Intent intent = getIntent();
        nome = intent.getStringExtra("nome");
        email = intent.getStringExtra("email");
        
        carregarDadosSalvos();
        
        buttonVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        
        buttonProximo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rua = editTextRua.getText().toString().trim();
                String cidade = editTextCidade.getText().toString().trim();
                
                if (rua.isEmpty() || cidade.isEmpty()) {
                    Toast.makeText(EnderecoActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                Intent intent = new Intent(EnderecoActivity.this, PreferenciasActivity.class);
                intent.putExtra("nome", nome);
                intent.putExtra("email", email);
                intent.putExtra("rua", rua);
                intent.putExtra("cidade", cidade);
                startActivity(intent);
            }
        });
    }
    
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Activity visível");
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Usuário pode interagir");
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Salvando dados temporariamente");
        salvarDadosTemporarios();
    }
    
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Activity não está mais visível");
    }
    
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart: Activity voltando após ter sido parada");
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Activity sendo destruída");
    }
    
    private void carregarDadosSalvos() {
        String rua = sharedPreferences.getString(KEY_RUA, "");
        String cidade = sharedPreferences.getString(KEY_CIDADE, "");
        
        if (!rua.isEmpty()) {
            editTextRua.setText(rua);
        }
        if (!cidade.isEmpty()) {
            editTextCidade.setText(cidade);
        }
    }
    
    private void salvarDadosTemporarios() {
        String rua = editTextRua.getText().toString().trim();
        String cidade = editTextCidade.getText().toString().trim();
        
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (!rua.isEmpty()) {
            editor.putString(KEY_RUA, rua);
        }
        if (!cidade.isEmpty()) {
            editor.putString(KEY_CIDADE, cidade);
        }
        editor.apply();
    }
}
