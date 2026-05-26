package com.example.mentorlink.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mentorlink.R;
import com.example.mentorlink.adapters.MentorAdapter;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.interfaces.OnMentorClickListener;
import com.example.mentorlink.models.Mentor;
import com.example.mentorlink.utils.Constants;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class MentoresActivity extends AppCompatActivity implements OnMentorClickListener {

    private RecyclerView rvMentores;
    private TextView tvEmpty;
    private TextInputEditText etPesquisa;
    private MentorAdapter adapter;
    private List<Mentor> listaTodos;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mentores);

        dbHelper = DatabaseHelper.getInstance(this);

        ImageButton btnVoltar = findViewById(R.id.btn_voltar);
        btnVoltar.setOnClickListener(v -> finish());

        rvMentores = findViewById(R.id.rv_mentores);
        tvEmpty = findViewById(R.id.tv_empty);
        etPesquisa = findViewById(R.id.et_pesquisa);

        carregarMentores();
        configurarPesquisa();
    }

    private void carregarMentores() {
        listaTodos = dbHelper.getMentores();
        adapter = new MentorAdapter(this, new ArrayList<>(listaTodos), this);
        rvMentores.setLayoutManager(new LinearLayoutManager(this));
        rvMentores.setAdapter(adapter);
        atualizarVisibilidade(listaTodos.size());
    }

    private void configurarPesquisa() {
        etPesquisa.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrar(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void filtrar(String texto) {
        List<Mentor> filtrados = new ArrayList<>();
        String lower = texto.toLowerCase().trim();
        for (Mentor m : listaTodos) {
            if (m.getNome().toLowerCase().contains(lower)
                    || m.getCurso().toLowerCase().contains(lower)
                    || (m.getEspecialidade() != null && m.getEspecialidade().toLowerCase().contains(lower))) {
                filtrados.add(m);
            }
        }
        adapter.filtrar(filtrados);
        atualizarVisibilidade(filtrados.size());
    }

    private void atualizarVisibilidade(int count) {
        if (count == 0) {
            rvMentores.setVisibility(View.GONE);
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            rvMentores.setVisibility(View.VISIBLE);
            tvEmpty.setVisibility(View.GONE);
        }
    }

    @Override
    public void onAgendarClick(Mentor mentor) {
        Intent intent = new Intent(this, AgendamentoActivity.class);
        intent.putExtra(Constants.EXTRA_MENTOR_NOME, mentor.getNome());
        startActivity(intent);
    }
}
