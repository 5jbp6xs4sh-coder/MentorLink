package com.example.mentorlink.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mentorlink.R;
import com.example.mentorlink.adapters.FeedbackAdapter;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.models.Feedback;
import com.example.mentorlink.utils.Validator;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class FeedbackActivity extends AppCompatActivity {

    private RatingBar ratingBar;
    private TextView tvRatingLabel, tvMentorFeedback;
    private TextInputEditText etComentario;
    private Button btnEnviar;
    private RecyclerView rvFeedbacks;

    private DatabaseHelper dbHelper;
    private FeedbackAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback);

        dbHelper = DatabaseHelper.getInstance(this);

        ImageButton btnVoltar = findViewById(R.id.btn_voltar);
        btnVoltar.setOnClickListener(v -> finish());

        ratingBar = findViewById(R.id.rating_bar);
        tvRatingLabel = findViewById(R.id.tv_rating_label);
        tvMentorFeedback = findViewById(R.id.tv_mentor_feedback);
        etComentario = findViewById(R.id.et_comentario);
        btnEnviar = findViewById(R.id.btn_enviar_feedback);
        rvFeedbacks = findViewById(R.id.rv_feedbacks);

        // Pegar agendamento_id e mentor passados por intent (opcional)
        int agendamentoId = getIntent().getIntExtra("agendamento_id", 0);
        String mentorNome = getIntent().getStringExtra("mentor_nome");
        if (mentorNome != null) tvMentorFeedback.setText("Mentor: " + mentorNome);

        configurarRatingBar();
        btnEnviar.setOnClickListener(v -> enviarFeedback(agendamentoId));
        carregarFeedbacks();
    }

    private void configurarRatingBar() {
        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            String[] labels = {"", "Ruim", "Regular", "Bom", "Muito bom", "Excelente"};
            int idx = (int) rating;
            if (idx >= 1 && idx <= 5) tvRatingLabel.setText(labels[idx]);
        });
    }

    private void enviarFeedback(int agendamentoId) {
        float nota = ratingBar.getRating();
        String comentario = etComentario.getText() != null ? etComentario.getText().toString().trim() : "";

        if (nota == 0) {
            Toast.makeText(this, "Selecione uma avaliação", Toast.LENGTH_SHORT).show();
            return;
        }

        Feedback fb = new Feedback();
        fb.setAgendamentoId(agendamentoId);
        fb.setNota(nota);
        fb.setComentario(comentario);

        long id = dbHelper.inserirFeedback(fb);
        if (id != -1) {
            Toast.makeText(this, getString(R.string.sucesso_feedback), Toast.LENGTH_LONG).show();
            ratingBar.setRating(0);
            etComentario.setText("");
            tvRatingLabel.setText("Toque nas estrelas para avaliar");
            carregarFeedbacks();
        } else {
            Toast.makeText(this, "Erro ao enviar avaliação", Toast.LENGTH_SHORT).show();
        }
    }

    private void carregarFeedbacks() {
        List<Feedback> feedbacks = dbHelper.getTodosFeedbacks();
        adapter = new FeedbackAdapter(this, feedbacks);
        rvFeedbacks.setLayoutManager(new LinearLayoutManager(this));
        rvFeedbacks.setAdapter(adapter);
    }
}
