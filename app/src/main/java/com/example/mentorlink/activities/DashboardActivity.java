package com.example.mentorlink.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.mentorlink.R;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.utils.SessionManager;
import com.example.mentorlink.utils.Validator;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvNome, tvTipo, tvTotalMentorias, tvTotalConcluidas;
    private SessionManager sessionManager;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        sessionManager = new SessionManager(this);
        dbHelper = DatabaseHelper.getInstance(this);

        inicializarViews();
        configurarDados();
        configurarCards();
        configurarBottomNav();
    }

    @Override
    protected void onResume() {
        super.onResume();
        atualizarEstatisticas();
    }

    private void inicializarViews() {
        tvNome = findViewById(R.id.tv_nome_usuario);
        tvTipo = findViewById(R.id.tv_tipo_usuario);
        tvTotalMentorias = findViewById(R.id.tv_total_mentorias);
        tvTotalConcluidas = findViewById(R.id.tv_total_concluidas);
    }

    private void configurarDados() {
        String nome = sessionManager.getUserNome();
        String tipo = sessionManager.getUserTipo();
        tvNome.setText(Validator.primeiroNome(nome) + "!");
        tvTipo.setText(tipo.substring(0, 1).toUpperCase() + tipo.substring(1));
    }

    private void atualizarEstatisticas() {
        String email = sessionManager.getUserEmail();
        int total = dbHelper.getTotalAgendamentosPorMentorado(email);
        int concluidas = dbHelper.getTotalConcluidosPorMentorado(email);
        tvTotalMentorias.setText(String.valueOf(total));
        tvTotalConcluidas.setText(String.valueOf(concluidas));
    }

    private void configurarCards() {
        CardView cardMentores = findViewById(R.id.card_mentores);
        CardView cardAgendamento = findViewById(R.id.card_agendamento);
        CardView cardHistorico = findViewById(R.id.card_historico);
        CardView cardProgresso = findViewById(R.id.card_progresso);
        CardView cardFeedback = findViewById(R.id.card_feedback);
        CardView cardPerfil = findViewById(R.id.card_perfil);

        cardMentores.setOnClickListener(v -> startActivity(new Intent(this, MentoresActivity.class)));
        cardAgendamento.setOnClickListener(v -> startActivity(new Intent(this, AgendamentoActivity.class)));
        cardHistorico.setOnClickListener(v -> startActivity(new Intent(this, HistoricoActivity.class)));
        cardProgresso.setOnClickListener(v -> startActivity(new Intent(this, ProgressoActivity.class)));
        cardFeedback.setOnClickListener(v -> startActivity(new Intent(this, FeedbackActivity.class)));
        cardPerfil.setOnClickListener(v -> startActivity(new Intent(this, PerfilActivity.class)));
    }

    private void configurarBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setSelectedItemId(R.id.nav_dashboard);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) return true;
            if (id == R.id.nav_mentores) { startActivity(new Intent(this, MentoresActivity.class)); return true; }
            if (id == R.id.nav_historico) { startActivity(new Intent(this, HistoricoActivity.class)); return true; }
            if (id == R.id.nav_progresso) { startActivity(new Intent(this, ProgressoActivity.class)); return true; }
            if (id == R.id.nav_perfil) { startActivity(new Intent(this, PerfilActivity.class)); return true; }
            return false;
        });
    }
}
