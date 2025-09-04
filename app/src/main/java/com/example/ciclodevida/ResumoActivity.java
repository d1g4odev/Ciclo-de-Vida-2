package com.example.ciclodevida;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResumoActivity extends AppCompatActivity {
    
    private static final String TAG = "ResumoActivity";
    private static final String PREFS_NAME = "UserData";
    
    private TextView textViewNome;
    private TextView textViewEmail;
    private TextView textViewRua;
    private TextView textViewCidade;
    private TextView textViewNewsletter;
    private TextView textViewTema;
    private Button buttonEditarPerfil;
    private Button buttonFinalizar;
    private SharedPreferences sharedPreferences;
    
    private String nome;
    private String email;
    private String rua;
    private String cidade;
    private boolean newsletter;
    private String tema;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumo);
        
        Log.d(TAG, "onCreate: Activity criada");
        
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        
        textViewNome = findViewById(R.id.textViewNome);
        textViewEmail = findViewById(R.id.textViewEmail);
        textViewRua = findViewById(R.id.textViewRua);
        textViewCidade = findViewById(R.id.textViewCidade);
        textViewNewsletter = findViewById(R.id.textViewNewsletter);
        textViewTema = findViewById(R.id.textViewTema);
        buttonEditarPerfil = findViewById(R.id.buttonEditarPerfil);
        buttonFinalizar = findViewById(R.id.buttonFinalizar);
        
        Intent intent = getIntent();
        nome = intent.getStringExtra("nome");
        email = intent.getStringExtra("email");
        rua = intent.getStringExtra("rua");
        cidade = intent.getStringExtra("cidade");
        newsletter = intent.getBooleanExtra("newsletter", false);
        tema = intent.getStringExtra("tema");
        
        exibirDados();
        
        buttonEditarPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ResumoActivity.this, PerfilActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
        
        buttonFinalizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                salvarDadosFinais();
                Toast.makeText(ResumoActivity.this, getString(R.string.salvo_sucesso), Toast.LENGTH_SHORT).show();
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
        Log.d(TAG, "onPause: Activity pausada");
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
    
    private void exibirDados() {
        textViewNome.setText(getString(R.string.nome_label, nome != null ? nome : ""));
        textViewEmail.setText(getString(R.string.email_label, email != null ? email : ""));
        textViewRua.setText(getString(R.string.rua_label, rua != null ? rua : ""));
        textViewCidade.setText(getString(R.string.cidade_label, cidade != null ? cidade : ""));
        textViewNewsletter.setText(getString(R.string.newsletter_label, newsletter ? "Sim" : "Não"));
        textViewTema.setText(getString(R.string.tema_label, tema != null ? tema : ""));
    }
    
    private void salvarDadosFinais() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("nome", nome);
        editor.putString("email", email);
        editor.putString("rua", rua);
        editor.putString("cidade", cidade);
        editor.putBoolean("newsletter", newsletter);
        editor.putString("tema", tema);
        editor.apply();
        
        Log.d(TAG, "Dados salvos com sucesso no SharedPreferences");
    }
}
