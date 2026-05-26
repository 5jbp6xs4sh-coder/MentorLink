package com.example.mentorlink.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mentorlink.R;
import com.example.mentorlink.adapters.HistoricoAdapter;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.models.Agendamento;
import com.example.mentorlink.utils.Constants;
import com.example.mentorlink.utils.SessionManager;

import java.util.List;

public class HistoricoActivity extends AppCompatActivity {

    private RecyclerView rvHistorico;
    private TextView tvEmpty;
    private HistoricoAdapter adapter;
    private List<Agendamento> listaAgendamentos;
    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historico);

        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        ImageButton btnVoltar = findViewById(R.id.btn_voltar);
        btnVoltar.setOnClickListener(v -> finish());

        rvHistorico = findViewById(R.id.rv_historico);
        tvEmpty = findViewById(R.id.tv_empty);

        carregarHistorico();
    }

    private void carregarHistorico() {
        listaAgendamentos = dbHelper.getAgendamentosPorMentorado(sessionManager.getUserEmail());

        adapter = new HistoricoAdapter(this, listaAgendamentos);
        adapter.setOnItemLongClickListener((agendamento, position) -> {
            if (Constants.STATUS_AGENDADO.equals(agendamento.getStatus())) {
                mostrarDialogOpcoes(agendamento, position);
            }
        });

        rvHistorico.setLayoutManager(new LinearLayoutManager(this));
        rvHistorico.setAdapter(adapter);
        atualizarVisibilidade();
    }

    private void mostrarDialogOpcoes(Agendamento ag, int position) {
        String[] opcoes = {"Marcar como Concluído", "Cancelar Mentoria"};
        new AlertDialog.Builder(this)
                .setTitle(ag.getMentor())
                .setItems(opcoes, (dialog, which) -> {
                    if (which == 0) {
                        dbHelper.atualizarStatusAgendamento(ag.getId(), Constants.STATUS_CONCLUIDO);
                        ag.setStatus(Constants.STATUS_CONCLUIDO);
                        adapter.notifyItemChanged(position);
                    } else {
                        new AlertDialog.Builder(this)
                                .setTitle("Cancelar Mentoria")
                                .setMessage(getString(R.string.confirmar_cancelamento))
                                .setPositiveButton(R.string.sim, (d, w) -> {
                                    dbHelper.atualizarStatusAgendamento(ag.getId(), Constants.STATUS_CANCELADO);
                                    ag.setStatus(Constants.STATUS_CANCELADO);
                                    adapter.notifyItemChanged(position);
                                })
                                .setNegativeButton(R.string.nao, null)
                                .show();
                    }
                })
                .show();
    }

    private void atualizarVisibilidade() {
        if (listaAgendamentos.isEmpty()) {
            rvHistorico.setVisibility(View.GONE);
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            rvHistorico.setVisibility(View.VISIBLE);
            tvEmpty.setVisibility(View.GONE);
        }
    }
}
