package com.example.ciclodevida;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PreferenciasActivity extends AppCompatActivity {
    
    private static final String TAG = "PreferenciasActivity";
    private static final String PREFS_NAME = "UserData";
    private static final String KEY_NEWSLETTER = "newsletter";
    private static final String KEY_TEMA = "tema";
    
    private Switch switchNewsletter;
    private Spinner spinnerTema;
    private Button buttonVoltar;
    private Button buttonProximo;
    private SharedPreferences sharedPreferences;
    
    private String nome;
    private String email;
    private String rua;
    private String cidade;
    private String temaSelecionado;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preferencias);
        
        Log.d(TAG, "onCreate: Activity criada");
        
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        
        switchNewsletter = findViewById(R.id.switchNewsletter);
        spinnerTema = findViewById(R.id.spinnerTema);
        buttonVoltar = findViewById(R.id.buttonVoltar);
        buttonProximo = findViewById(R.id.buttonProximo);
        
        Intent intent = getIntent();
        nome = intent.getStringExtra("nome");
        email = intent.getStringExtra("email");
        rua = intent.getStringExtra("rua");
        cidade = intent.getStringExtra("cidade");
        
        configurarSpinner();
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
                boolean newsletter = switchNewsletter.isChecked();
                
                Intent intent = new Intent(PreferenciasActivity.this, ResumoActivity.class);
                intent.putExtra("nome", nome);
                intent.putExtra("email", email);
                intent.putExtra("rua", rua);
                intent.putExtra("cidade", cidade);
                intent.putExtra("newsletter", newsletter);
                intent.putExtra("tema", temaSelecionado);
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
    
    private void configurarSpinner() {
        String[] temas = {getString(R.string.tema_claro), getString(R.string.tema_escuro)};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, temas);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTema.setAdapter(adapter);
        
        spinnerTema.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                temaSelecionado = temas[position];
            }
            
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                temaSelecionado = temas[0];
            }
        });
    }
    
    private void carregarDadosSalvos() {
        boolean newsletter = sharedPreferences.getBoolean(KEY_NEWSLETTER, false);
        String tema = sharedPreferences.getString(KEY_TEMA, getString(R.string.tema_claro));
        
        switchNewsletter.setChecked(newsletter);
        
        String[] temas = {getString(R.string.tema_claro), getString(R.string.tema_escuro)};
        for (int i = 0; i < temas.length; i++) {
            if (temas[i].equals(tema)) {
                spinnerTema.setSelection(i);
                temaSelecionado = tema;
                break;
            }
        }
    }
    
    private void salvarDadosTemporarios() {
        boolean newsletter = switchNewsletter.isChecked();
        
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(KEY_NEWSLETTER, newsletter);
        if (temaSelecionado != null) {
            editor.putString(KEY_TEMA, temaSelecionado);
        }
        editor.apply();
    }
}
