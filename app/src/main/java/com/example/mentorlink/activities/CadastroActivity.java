package com.example.mentorlink.activities;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mentorlink.R;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.models.Usuario;
import com.example.mentorlink.utils.Constants;
import com.example.mentorlink.utils.Validator;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class CadastroActivity extends AppCompatActivity {

    private TextInputLayout tilNome, tilEmail, tilSenha, tilConfirmar, tilCurso, tilPeriodo, tilEspecialidade;
    private TextInputEditText etNome, etEmail, etSenha, etConfirmar, etCurso, etPeriodo, etEspecialidade;
    private Spinner spinnerTipo;
    private Button btnCadastrar;
    private ImageButton btnVoltar;

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        dbHelper = DatabaseHelper.getInstance(this);
        inicializarViews();
        configurarSpinner();
        configurarListeners();
    }

    private void inicializarViews() {
        tilNome = findViewById(R.id.til_nome);
        tilEmail = findViewById(R.id.til_email);
        tilSenha = findViewById(R.id.til_senha);
        tilConfirmar = findViewById(R.id.til_confirmar_senha);
        tilCurso = findViewById(R.id.til_curso);
        tilPeriodo = findViewById(R.id.til_periodo);
        tilEspecialidade = findViewById(R.id.til_especialidade);

        etNome = findViewById(R.id.et_nome);
        etEmail = findViewById(R.id.et_email);
        etSenha = findViewById(R.id.et_senha);
        etConfirmar = findViewById(R.id.et_confirmar_senha);
        etCurso = findViewById(R.id.et_curso);
        etPeriodo = findViewById(R.id.et_periodo);
        etEspecialidade = findViewById(R.id.et_especialidade);

        spinnerTipo = findViewById(R.id.spinner_tipo);
        btnCadastrar = findViewById(R.id.btn_cadastrar);
        btnVoltar = findViewById(R.id.btn_voltar);
    }

    private void configurarSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, Constants.TIPOS_USUARIO);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipo.setAdapter(adapter);
    }

    private void configurarListeners() {
        btnVoltar.setOnClickListener(v -> finish());
        btnCadastrar.setOnClickListener(v -> realizarCadastro());
    }

    private void realizarCadastro() {
        String nome = getText(etNome);
        String email = getText(etEmail);
        String senha = getText(etSenha);
        String confirmar = getText(etConfirmar);
        String curso = getText(etCurso);
        String periodo = getText(etPeriodo);
        String tipo = spinnerTipo.getSelectedItem().toString();
        String especialidade = getText(etEspecialidade);

        // Limpar erros
        tilNome.setError(null); tilEmail.setError(null);
        tilSenha.setError(null); tilConfirmar.setError(null);
        tilCurso.setError(null); tilPeriodo.setError(null);

        boolean valido = true;

        if (Validator.isCampoVazio(nome)) { tilNome.setError("Informe o nome"); valido = false; }
        if (Validator.isCampoVazio(email)) { tilEmail.setError("Informe o e-mail"); valido = false; }
        else if (!Validator.isEmailValido(email)) { tilEmail.setError(getString(R.string.erro_email_invalido)); valido = false; }
        if (!Validator.isSenhaValida(senha)) { tilSenha.setError("Mínimo 6 caracteres"); valido = false; }
        if (!Validator.senhasIguais(senha, confirmar)) { tilConfirmar.setError(getString(R.string.erro_senhas_diferentes)); valido = false; }
        if (Validator.isCampoVazio(curso)) { tilCurso.setError("Informe o curso"); valido = false; }
        if (Validator.isCampoVazio(periodo)) { tilPeriodo.setError("Informe o período"); valido = false; }

        if (!valido) return;

        if (dbHelper.emailExiste(email)) {
            tilEmail.setError("E-mail já cadastrado");
            return;
        }

        Usuario usuario = new Usuario(nome, email, senha, curso, periodo, tipo, especialidade);
        long id = dbHelper.inserirUsuario(usuario);

        if (id != -1) {
            Toast.makeText(this, getString(R.string.sucesso_cadastro), Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Erro ao criar conta. Tente novamente.", Toast.LENGTH_SHORT).show();
        }
    }

    private String getText(TextInputEditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }
}
