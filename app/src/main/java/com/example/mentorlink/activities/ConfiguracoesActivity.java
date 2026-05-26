package com.example.mentorlink.activities;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.mentorlink.R;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.utils.SessionManager;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class ConfiguracoesActivity extends AppCompatActivity {

    private SwitchMaterial switchModoEscuro;
    private LinearLayout layoutLimparDados, layoutSobre;
    private ImageButton btnVoltar;

    private SessionManager sessionManager;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracoes);

        sessionManager = new SessionManager(this);
        dbHelper = DatabaseHelper.getInstance(this);

        btnVoltar = findViewById(R.id.btn_voltar);
        switchModoEscuro = findViewById(R.id.switch_modo_escuro);
        layoutLimparDados = findViewById(R.id.layout_limpar_dados);
        layoutSobre = findViewById(R.id.layout_sobre);

        // Estado atual do modo escuro
        switchModoEscuro.setChecked(sessionManager.isDarkMode());

        configurarListeners();
    }

    private void configurarListeners() {
        btnVoltar.setOnClickListener(v -> finish());

        switchModoEscuro.setOnCheckedChangeListener((btn, isChecked) -> {
            sessionManager.setDarkMode(isChecked);
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
            Toast.makeText(this,
                    isChecked ? "Modo escuro ativado" : "Modo claro ativado",
                    Toast.LENGTH_SHORT).show();
        });

        layoutLimparDados.setOnClickListener(v -> confirmarLimparDados());

        layoutSobre.setOnClickListener(v -> mostrarSobre());
    }

    private void confirmarLimparDados() {
        new AlertDialog.Builder(this)
                .setTitle("Limpar Dados")
                .setMessage("Todos os agendamentos, feedbacks e progresso serão removidos. Deseja continuar?")
                .setPositiveButton("Limpar", (dialog, which) -> {
                    dbHelper.limparDados();
                    Toast.makeText(this, "Dados limpos com sucesso", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancelar", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void mostrarSobre() {
        new AlertDialog.Builder(this)
                .setTitle("Sobre o MentorLink")
                .setMessage(getString(R.string.sobre_texto))
                .setPositiveButton("OK", null)
                .show();
    }
}
