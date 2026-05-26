package com.example.mentorlink.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.mentorlink.R;
import com.example.mentorlink.utils.SessionManager;

public class PerfilActivity extends AppCompatActivity {

    private TextView tvNome, tvTipo, tvEmail, tvCurso, tvPeriodo, tvEspecialidade;
    private Button btnEditar, btnLogout;
    private ImageButton btnConfiguracoes;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        sessionManager = new SessionManager(this);

        inicializarViews();
        preencherDados();
        configurarListeners();
    }

    private void inicializarViews() {
        tvNome = findViewById(R.id.tv_nome_perfil);
        tvTipo = findViewById(R.id.tv_tipo_perfil);
        tvEmail = findViewById(R.id.tv_email_perfil);
        tvCurso = findViewById(R.id.tv_curso_perfil);
        tvPeriodo = findViewById(R.id.tv_periodo_perfil);
        tvEspecialidade = findViewById(R.id.tv_especialidade_perfil);
        btnEditar = findViewById(R.id.btn_editar);
        btnLogout = findViewById(R.id.btn_logout);
        btnConfiguracoes = findViewById(R.id.btn_configuracoes);
    }

    private void preencherDados() {
        tvNome.setText(sessionManager.getUserNome());
        String tipo = sessionManager.getUserTipo();
        tvTipo.setText(tipo.isEmpty() ? "Usuário" : tipo.substring(0, 1).toUpperCase() + tipo.substring(1));
        tvEmail.setText(sessionManager.getUserEmail());
        tvCurso.setText(sessionManager.getUserCurso().isEmpty() ? "—" : sessionManager.getUserCurso());
        String periodo = sessionManager.getUserPeriodo();
        tvPeriodo.setText(periodo.isEmpty() ? "—" : periodo + "° período");
        String esp = sessionManager.getUserEspecialidade();
        tvEspecialidade.setText(esp == null || esp.isEmpty() ? "—" : esp);
    }

    private void configurarListeners() {
        btnConfiguracoes.setOnClickListener(v ->
                startActivity(new Intent(this, ConfiguracoesActivity.class)));

        btnEditar.setOnClickListener(v ->
                Toast.makeText(this, "Edição de perfil em breve!", Toast.LENGTH_SHORT).show());

        btnLogout.setOnClickListener(v -> confirmarLogout());
    }

    private void confirmarLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Sair")
                .setMessage("Deseja encerrar sua sessão?")
                .setPositiveButton("Sair", (dialog, which) -> {
                    sessionManager.encerrarSessao();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
