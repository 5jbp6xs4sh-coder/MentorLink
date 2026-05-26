package com.example.mentorlink.activities;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mentorlink.R;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.models.Agendamento;
import com.example.mentorlink.models.Progresso;
import com.example.mentorlink.utils.Constants;
import com.example.mentorlink.utils.SessionManager;

import java.util.List;

public class ProgressoActivity extends AppCompatActivity {

    private TextView tvTotalSessoes, tvMetasConcluidas, tvPorcentagem, tvUltimaSessao, tvObservacoes;
    private ProgressBar progressBar;

    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progresso);

        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        ImageButton btnVoltar = findViewById(R.id.btn_voltar);
        btnVoltar.setOnClickListener(v -> finish());

        tvTotalSessoes = findViewById(R.id.tv_total_sessoes);
        tvMetasConcluidas = findViewById(R.id.tv_metas_concluidas);
        tvPorcentagem = findViewById(R.id.tv_porcentagem);
        tvUltimaSessao = findViewById(R.id.tv_ultima_sessao);
        tvObservacoes = findViewById(R.id.tv_observacoes);
        progressBar = findViewById(R.id.progress_bar);

        carregarProgresso();
    }

    private void carregarProgresso() {
        String email = sessionManager.getUserEmail();
        int userId = sessionManager.getUserId();

        List<Agendamento> agendamentos = dbHelper.getAgendamentosPorMentorado(email);
        int total = agendamentos.size();
        int concluidas = 0;
        Agendamento ultima = null;

        for (Agendamento ag : agendamentos) {
            if (Constants.STATUS_CONCLUIDO.equals(ag.getStatus())) {
                concluidas++;
                ultima = ag;
            }
        }

        int porcentagem = (int) ((concluidas / (float) Constants.META_TOTAL_MENTORIAS) * 100);
        if (porcentagem > 100) porcentagem = 100;

        tvTotalSessoes.setText(String.valueOf(total));
        tvMetasConcluidas.setText(String.valueOf(concluidas));
        tvPorcentagem.setText(porcentagem + "%");
        progressBar.setProgress(porcentagem);

        if (ultima != null) {
            tvUltimaSessao.setText(ultima.getMentor() + " — " + ultima.getData() + "\nTema: " + ultima.getTema());
        } else {
            tvUltimaSessao.setText("Nenhuma sessão concluída ainda");
        }

        // Salvar progresso
        Progresso progresso = new Progresso();
        progresso.setUsuarioId(userId);
        progresso.setTotalSessoes(total);
        progresso.setMetasConcluidas(concluidas);
        progresso.setObservacoes("Meta: " + Constants.META_TOTAL_MENTORIAS + " mentorias");
        dbHelper.inserirOuAtualizarProgresso(progresso);

        tvObservacoes.setText("Meta: " + Constants.META_TOTAL_MENTORIAS + " mentorias\nConcluídas: " + concluidas + " de " + Constants.META_TOTAL_MENTORIAS);
    }
}
