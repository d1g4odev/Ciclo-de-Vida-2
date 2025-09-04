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

public class PerfilActivity extends AppCompatActivity {
    
    private static final String TAG = "PerfilActivity";
    private static final String PREFS_NAME = "UserData";
    private static final String KEY_NOME = "nome";
    private static final String KEY_EMAIL = "email";
    
    private EditText editTextNome;
    private EditText editTextEmail;
    private Button buttonProximo;
    private SharedPreferences sharedPreferences;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);
        
        Log.d(TAG, "onCreate: Activity criada");
        
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        
        editTextNome = findViewById(R.id.editTextNome);
        editTextEmail = findViewById(R.id.editTextEmail);
        buttonProximo = findViewById(R.id.buttonProximo);
        
        carregarDadosSalvos();
        
        buttonProximo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nome = editTextNome.getText().toString().trim();
                String email = editTextEmail.getText().toString().trim();
                
                if (nome.isEmpty() || email.isEmpty()) {
                    Toast.makeText(PerfilActivity.this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                Intent intent = new Intent(PerfilActivity.this, EnderecoActivity.class);
                intent.putExtra("nome", nome);
                intent.putExtra("email", email);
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
        String nome = sharedPreferences.getString(KEY_NOME, "");
        String email = sharedPreferences.getString(KEY_EMAIL, "");
        
        if (!nome.isEmpty()) {
            editTextNome.setText(nome);
        }
        if (!email.isEmpty()) {
            editTextEmail.setText(email);
        }
    }
    
    private void salvarDadosTemporarios() {
        String nome = editTextNome.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (!nome.isEmpty()) {
            editor.putString(KEY_NOME, nome);
        }
        if (!email.isEmpty()) {
            editor.putString(KEY_EMAIL, email);
        }
        editor.apply();
    }
}
