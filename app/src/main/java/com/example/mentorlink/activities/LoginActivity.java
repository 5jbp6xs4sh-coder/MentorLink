package com.example.mentorlink.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mentorlink.R;
import com.example.mentorlink.database.DatabaseHelper;
import com.example.mentorlink.models.Usuario;
import com.example.mentorlink.utils.SessionManager;
import com.example.mentorlink.utils.Validator;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilSenha;
    private TextInputEditText etEmail, etSenha;
    private CheckBox cbLembrar;
    private Button btnEntrar;
    private TextView tvCriarConta;

    private DatabaseHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = DatabaseHelper.getInstance(this);
        sessionManager = new SessionManager(this);

        inicializarViews();
        configurarListeners();
    }

    private void inicializarViews() {
        tilEmail = findViewById(R.id.til_email);
        tilSenha = findViewById(R.id.til_senha);
        etEmail = findViewById(R.id.et_email);
        etSenha = findViewById(R.id.et_senha);
        cbLembrar = findViewById(R.id.cb_lembrar);
        btnEntrar = findViewById(R.id.btn_entrar);
        tvCriarConta = findViewById(R.id.tv_criar_conta);
    }

    private void configurarListeners() {
        btnEntrar.setOnClickListener(v -> realizarLogin());

        tvCriarConta.setOnClickListener(v -> {
            startActivity(new Intent(this, CadastroActivity.class));
        });

        // Limpar erros ao digitar
        etEmail.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) tilEmail.setError(null);
        });
        etSenha.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) tilSenha.setError(null);
        });
    }

    private void realizarLogin() {
        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String senha = etSenha.getText() != null ? etSenha.getText().toString().trim() : "";

        boolean valido = true;

        if (Validator.isCampoVazio(email)) {
            tilEmail.setError("Informe o e-mail");
            valido = false;
        } else if (!Validator.isEmailValido(email)) {
            tilEmail.setError(getString(R.string.erro_email_invalido));
            valido = false;
        }

        if (Validator.isCampoVazio(senha)) {
            tilSenha.setError("Informe a senha");
            valido = false;
        }

        if (!valido) return;

        btnEntrar.setEnabled(false);
        btnEntrar.setText("Entrando...");

        Usuario usuario = dbHelper.autenticarUsuario(email, senha);

        if (usuario != null) {
            sessionManager.criarSessao(
                    usuario.getId(),
                    usuario.getNome(),
                    usuario.getEmail(),
                    usuario.getTipo(),
                    usuario.getCurso(),
                    usuario.getPeriodo(),
                    usuario.getEspecialidade()
            );
            Toast.makeText(this, "Bem-vindo, " + Validator.primeiroNome(usuario.getNome()) + "!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
        } else {
            btnEntrar.setEnabled(true);
            btnEntrar.setText(R.string.login_entrar);
            Snackbar.make(btnEntrar, getString(R.string.erro_login), Snackbar.LENGTH_LONG)
                    .setBackgroundTint(getResources().getColor(R.color.vermelho, null))
                    .setTextColor(getResources().getColor(R.color.branco, null))
                    .show();
        }
    }
}
