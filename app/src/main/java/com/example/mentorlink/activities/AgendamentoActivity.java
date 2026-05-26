package com.example.mentorlink.activities;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mentorlink.R;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.models.Agendamento;
import com.example.mentorlink.utils.Constants;
import com.example.mentorlink.utils.SessionManager;
import com.example.mentorlink.utils.Validator;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Calendar;
import java.util.Locale;

public class AgendamentoActivity extends AppCompatActivity {

    private TextInputLayout tilMentor, tilData, tilHora, tilTema;
    private TextInputEditText etMentor, etData, etHora, etTema, etObservacoes;
    private Spinner spinnerModalidade;
    private Button btnSalvar;
    private ImageButton btnVoltar;

    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendamento);

        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        inicializarViews();
        configurarSpinner();
        configurarListeners();
        preencherMentorExtras();
    }

    private void inicializarViews() {
        tilMentor = findViewById(R.id.til_mentor);
        tilData = findViewById(R.id.til_data);
        tilHora = findViewById(R.id.til_hora);
        tilTema = findViewById(R.id.til_tema);

        etMentor = findViewById(R.id.et_mentor);
        etData = findViewById(R.id.et_data);
        etHora = findViewById(R.id.et_hora);
        etTema = findViewById(R.id.et_tema);
        etObservacoes = findViewById(R.id.et_observacoes);

        spinnerModalidade = findViewById(R.id.spinner_modalidade);
        btnSalvar = findViewById(R.id.btn_salvar);
        btnVoltar = findViewById(R.id.btn_voltar);
    }

    private void configurarSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, Constants.MODALIDADES);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerModalidade.setAdapter(adapter);
    }

    private void configurarListeners() {
        btnVoltar.setOnClickListener(v -> finish());

        etData.setOnClickListener(v -> abrirDatePicker());
        tilData.setEndIconOnClickListener(v -> abrirDatePicker());

        etHora.setOnClickListener(v -> abrirTimePicker());

        btnSalvar.setOnClickListener(v -> salvarAgendamento());
    }

    private void preencherMentorExtras() {
        String mentorNome = getIntent().getStringExtra(Constants.EXTRA_MENTOR_NOME);
        if (mentorNome != null && !mentorNome.isEmpty()) {
            etMentor.setText(mentorNome);
        }
    }

    private void abrirDatePicker() {
        Calendar cal = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            String data = String.format(Locale.getDefault(), "%02d/%02d/%04d", day, month + 1, year);
            etData.setText(data);
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void abrirTimePicker() {
        Calendar cal = Calendar.getInstance();
        new TimePickerDialog(this, (view, hour, minute) -> {
            String hora = String.format(Locale.getDefault(), "%02d:%02d", hour, minute);
            etHora.setText(hora);
        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show();
    }

    private void salvarAgendamento() {
        String mentor = getText(etMentor);
        String data = getText(etData);
        String hora = getText(etHora);
        String tema = getText(etTema);
        String obs = getText(etObservacoes);
        String modalidade = spinnerModalidade.getSelectedItem().toString();

        tilMentor.setError(null); tilData.setError(null);
        tilHora.setError(null); tilTema.setError(null);

        boolean valido = true;
        if (Validator.isCampoVazio(mentor)) { tilMentor.setError("Selecione um mentor"); valido = false; }
        if (Validator.isCampoVazio(data)) { tilData.setError("Selecione a data"); valido = false; }
        if (Validator.isCampoVazio(hora)) { tilHora.setError("Selecione o horário"); valido = false; }
        if (Validator.isCampoVazio(tema)) { tilTema.setError("Informe o tema"); valido = false; }
        if (!valido) return;

        Agendamento ag = new Agendamento();
        ag.setMentor(mentor);
        ag.setMentorado(sessionManager.getUserEmail());
        ag.setData(data);
        ag.setHorario(hora);
        ag.setTema(tema);
        ag.setModalidade(modalidade);
        ag.setObservacoes(obs);
        ag.setStatus(Constants.STATUS_AGENDADO);

        long id = dbHelper.inserirAgendamento(ag);
        if (id != -1) {
            Toast.makeText(this, getString(R.string.sucesso_agendamento), Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao agendar. Tente novamente.", Toast.LENGTH_SHORT).show();
        }
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
