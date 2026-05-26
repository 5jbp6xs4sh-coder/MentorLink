package com.example.mentorlink.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.mentorlink.models.Agendamento;
import com.example.mentorlink.models.Feedback;
import com.example.mentorlink.models.Mentor;
import com.example.mentorlink.models.Progresso;
import com.example.mentorlink.models.Usuario;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "mentorlink.db";
    private static final int DATABASE_VERSION = 1;

    // Tabela usuarios
    public static final String TABLE_USUARIOS = "usuarios";
    public static final String COL_USER_ID = "id";
    public static final String COL_USER_NOME = "nome";
    public static final String COL_USER_EMAIL = "email";
    public static final String COL_USER_SENHA = "senha";
    public static final String COL_USER_CURSO = "curso";
    public static final String COL_USER_PERIODO = "periodo";
    public static final String COL_USER_TIPO = "tipo";
    public static final String COL_USER_ESPECIALIDADE = "especialidade";
    public static final String COL_USER_FOTO = "foto";

    // Tabela agendamentos
    public static final String TABLE_AGENDAMENTOS = "agendamentos";
    public static final String COL_AGE_ID = "id";
    public static final String COL_AGE_MENTOR = "mentor";
    public static final String COL_AGE_MENTORADO = "mentorado";
    public static final String COL_AGE_DATA = "data";
    public static final String COL_AGE_HORARIO = "horario";
    public static final String COL_AGE_TEMA = "tema";
    public static final String COL_AGE_MODALIDADE = "modalidade";
    public static final String COL_AGE_OBSERVACOES = "observacoes";
    public static final String COL_AGE_STATUS = "status";

    // Tabela feedbacks
    public static final String TABLE_FEEDBACKS = "feedbacks";
    public static final String COL_FBK_ID = "id";
    public static final String COL_FBK_AGENDAMENTO_ID = "agendamento_id";
    public static final String COL_FBK_NOTA = "nota";
    public static final String COL_FBK_COMENTARIO = "comentario";

    // Tabela progresso
    public static final String TABLE_PROGRESSO = "progresso";
    public static final String COL_PRG_ID = "id";
    public static final String COL_PRG_USUARIO_ID = "usuario_id";
    public static final String COL_PRG_TOTAL_SESSOES = "total_sessoes";
    public static final String COL_PRG_METAS_CONCLUIDAS = "metas_concluidas";
    public static final String COL_PRG_OBSERVACOES = "observacoes";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Criar tabela usuarios
        String createUsuarios = "CREATE TABLE " + TABLE_USUARIOS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USER_NOME + " TEXT NOT NULL, " +
                COL_USER_EMAIL + " TEXT UNIQUE NOT NULL, " +
                COL_USER_SENHA + " TEXT NOT NULL, " +
                COL_USER_CURSO + " TEXT, " +
                COL_USER_PERIODO + " TEXT, " +
                COL_USER_TIPO + " TEXT, " +
                COL_USER_ESPECIALIDADE + " TEXT, " +
                COL_USER_FOTO + " TEXT)";
        db.execSQL(createUsuarios);

        // Criar tabela agendamentos
        String createAgendamentos = "CREATE TABLE " + TABLE_AGENDAMENTOS + " (" +
                COL_AGE_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_AGE_MENTOR + " TEXT NOT NULL, " +
                COL_AGE_MENTORADO + " TEXT NOT NULL, " +
                COL_AGE_DATA + " TEXT, " +
                COL_AGE_HORARIO + " TEXT, " +
                COL_AGE_TEMA + " TEXT, " +
                COL_AGE_MODALIDADE + " TEXT, " +
                COL_AGE_OBSERVACOES + " TEXT, " +
                COL_AGE_STATUS + " TEXT DEFAULT 'Agendado')";
        db.execSQL(createAgendamentos);

        // Criar tabela feedbacks
        String createFeedbacks = "CREATE TABLE " + TABLE_FEEDBACKS + " (" +
                COL_FBK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FBK_AGENDAMENTO_ID + " INTEGER, " +
                COL_FBK_NOTA + " REAL, " +
                COL_FBK_COMENTARIO + " TEXT)";
        db.execSQL(createFeedbacks);

        // Criar tabela progresso
        String createProgresso = "CREATE TABLE " + TABLE_PROGRESSO + " (" +
                COL_PRG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PRG_USUARIO_ID + " INTEGER, " +
                COL_PRG_TOTAL_SESSOES + " INTEGER DEFAULT 0, " +
                COL_PRG_METAS_CONCLUIDAS + " INTEGER DEFAULT 0, " +
                COL_PRG_OBSERVACOES + " TEXT)";
        db.execSQL(createProgresso);

        // Inserir mentores de demonstração
        inserirMentoresDemo(db);
    }

    private void inserirMentoresDemo(SQLiteDatabase db) {
        String[][] mentores = {
            {"Ana Carolina Silva", "ana.silva@mentorlink.com", "mentor123", "Ciência da Computação", "8", "mentor", "Programação e Algoritmos"},
            {"Pedro Henrique Souza", "pedro.souza@mentorlink.com", "mentor123", "Engenharia de Software", "7", "mentor", "Banco de Dados e Backend"},
            {"Juliana Ferreira Costa", "juliana.costa@mentorlink.com", "mentor123", "Sistemas de Informação", "9", "mentor", "IA e Machine Learning"},
            {"Rafael Oliveira Santos", "rafael.santos@mentorlink.com", "mentor123", "Ciência da Computação", "6", "mentor", "Desenvolvimento Mobile"},
            {"Mariana Lima Torres", "mariana.torres@mentorlink.com", "mentor123", "Engenharia de Computação", "10", "mentor", "Redes e Segurança"}
        };

        for (String[] m : mentores) {
            ContentValues cv = new ContentValues();
            cv.put(COL_USER_NOME, m[0]);
            cv.put(COL_USER_EMAIL, m[1]);
            cv.put(COL_USER_SENHA, m[2]);
            cv.put(COL_USER_CURSO, m[3]);
            cv.put(COL_USER_PERIODO, m[4]);
            cv.put(COL_USER_TIPO, m[5]);
            cv.put(COL_USER_ESPECIALIDADE, m[6]);
            db.insert(TABLE_USUARIOS, null, cv);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AGENDAMENTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FEEDBACKS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROGRESSO);
        onCreate(db);
    }

    // ===== MÉTODOS USUARIO =====

    public long inserirUsuario(Usuario usuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_USER_NOME, usuario.getNome());
        cv.put(COL_USER_EMAIL, usuario.getEmail());
        cv.put(COL_USER_SENHA, usuario.getSenha());
        cv.put(COL_USER_CURSO, usuario.getCurso());
        cv.put(COL_USER_PERIODO, usuario.getPeriodo());
        cv.put(COL_USER_TIPO, usuario.getTipo());
        cv.put(COL_USER_ESPECIALIDADE, usuario.getEspecialidade());
        return db.insert(TABLE_USUARIOS, null, cv);
    }

    public Usuario autenticarUsuario(String email, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS, null,
                COL_USER_EMAIL + "=? AND " + COL_USER_SENHA + "=?",
                new String[]{email, senha}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Usuario u = cursorToUsuario(cursor);
            cursor.close();
            return u;
        }
        return null;
    }

    public boolean emailExiste(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS, new String[]{COL_USER_ID},
                COL_USER_EMAIL + "=?", new String[]{email}, null, null, null);
        boolean existe = cursor != null && cursor.getCount() > 0;
        if (cursor != null) cursor.close();
        return existe;
    }

    public Usuario getUsuarioPorId(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS, null,
                COL_USER_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Usuario u = cursorToUsuario(cursor);
            cursor.close();
            return u;
        }
        return null;
    }

    public List<Mentor> getMentores() {
        List<Mentor> mentores = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS, null,
                COL_USER_TIPO + "=?", new String[]{"mentor"}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            do {
                Mentor m = new Mentor();
                m.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_USER_ID)));
                m.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_NOME)));
                m.setCurso(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_CURSO)));
                m.setPeriodo(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_PERIODO)));
                m.setEspecialidade(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_ESPECIALIDADE)));
                m.setAvaliacao(4.0f + (float)(Math.random() * 1.0f));
                m.setTotalMentorias((int)(Math.random() * 20) + 3);
                mentores.add(m);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return mentores;
    }

    public boolean atualizarUsuario(Usuario usuario) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_USER_NOME, usuario.getNome());
        cv.put(COL_USER_CURSO, usuario.getCurso());
        cv.put(COL_USER_PERIODO, usuario.getPeriodo());
        cv.put(COL_USER_ESPECIALIDADE, usuario.getEspecialidade());
        int rows = db.update(TABLE_USUARIOS, cv, COL_USER_ID + "=?",
                new String[]{String.valueOf(usuario.getId())});
        return rows > 0;
    }

    private Usuario cursorToUsuario(Cursor cursor) {
        Usuario u = new Usuario();
        u.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_USER_ID)));
        u.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_NOME)));
        u.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_EMAIL)));
        u.setSenha(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_SENHA)));
        u.setCurso(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_CURSO)));
        u.setPeriodo(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_PERIODO)));
        u.setTipo(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_TIPO)));
        u.setEspecialidade(cursor.getString(cursor.getColumnIndexOrThrow(COL_USER_ESPECIALIDADE)));
        return u;
    }

    // ===== MÉTODOS AGENDAMENTO =====

    public long inserirAgendamento(Agendamento ag) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_AGE_MENTOR, ag.getMentor());
        cv.put(COL_AGE_MENTORADO, ag.getMentorado());
        cv.put(COL_AGE_DATA, ag.getData());
        cv.put(COL_AGE_HORARIO, ag.getHorario());
        cv.put(COL_AGE_TEMA, ag.getTema());
        cv.put(COL_AGE_MODALIDADE, ag.getModalidade());
        cv.put(COL_AGE_OBSERVACOES, ag.getObservacoes());
        cv.put(COL_AGE_STATUS, ag.getStatus());
        return db.insert(TABLE_AGENDAMENTOS, null, cv);
    }

    public List<Agendamento> getAgendamentosPorMentorado(String mentorado) {
        List<Agendamento> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_AGENDAMENTOS, null,
                COL_AGE_MENTORADO + "=?", new String[]{mentorado},
                null, null, COL_AGE_ID + " DESC");
        if (cursor != null && cursor.moveToFirst()) {
            do {
                lista.add(cursorToAgendamento(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return lista;
    }

    public boolean atualizarStatusAgendamento(int id, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_AGE_STATUS, status);
        return db.update(TABLE_AGENDAMENTOS, cv, COL_AGE_ID + "=?",
                new String[]{String.valueOf(id)}) > 0;
    }

    public int getTotalAgendamentosPorMentorado(String mentorado) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_AGENDAMENTOS +
                " WHERE " + COL_AGE_MENTORADO + "=?", new String[]{mentorado});
        int total = 0;
        if (cursor.moveToFirst()) total = cursor.getInt(0);
        cursor.close();
        return total;
    }

    public int getTotalConcluidosPorMentorado(String mentorado) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_AGENDAMENTOS +
                " WHERE " + COL_AGE_MENTORADO + "=? AND " + COL_AGE_STATUS + "='Concluído'",
                new String[]{mentorado});
        int total = 0;
        if (cursor.moveToFirst()) total = cursor.getInt(0);
        cursor.close();
        return total;
    }

    private Agendamento cursorToAgendamento(Cursor cursor) {
        Agendamento ag = new Agendamento();
        ag.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_AGE_ID)));
        ag.setMentor(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_MENTOR)));
        ag.setMentorado(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_MENTORADO)));
        ag.setData(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_DATA)));
        ag.setHorario(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_HORARIO)));
        ag.setTema(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_TEMA)));
        ag.setModalidade(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_MODALIDADE)));
        ag.setObservacoes(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_OBSERVACOES)));
        ag.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COL_AGE_STATUS)));
        return ag;
    }

    // ===== MÉTODOS FEEDBACK =====

    public long inserirFeedback(Feedback fb) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_FBK_AGENDAMENTO_ID, fb.getAgendamentoId());
        cv.put(COL_FBK_NOTA, fb.getNota());
        cv.put(COL_FBK_COMENTARIO, fb.getComentario());
        return db.insert(TABLE_FEEDBACKS, null, cv);
    }

    public List<Feedback> getTodosFeedbacks() {
        List<Feedback> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_FEEDBACKS, null, null, null, null, null, COL_FBK_ID + " DESC");
        if (cursor != null && cursor.moveToFirst()) {
            do {
                Feedback fb = new Feedback();
                fb.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_FBK_ID)));
                fb.setAgendamentoId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_FBK_AGENDAMENTO_ID)));
                fb.setNota(cursor.getFloat(cursor.getColumnIndexOrThrow(COL_FBK_NOTA)));
                fb.setComentario(cursor.getString(cursor.getColumnIndexOrThrow(COL_FBK_COMENTARIO)));
                lista.add(fb);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return lista;
    }

    // ===== MÉTODOS PROGRESSO =====

    public Progresso getProgressoPorUsuario(int usuarioId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_PROGRESSO, null,
                COL_PRG_USUARIO_ID + "=?", new String[]{String.valueOf(usuarioId)},
                null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Progresso p = new Progresso();
            p.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PRG_ID)));
            p.setUsuarioId(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PRG_USUARIO_ID)));
            p.setTotalSessoes(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PRG_TOTAL_SESSOES)));
            p.setMetasConcluidas(cursor.getInt(cursor.getColumnIndexOrThrow(COL_PRG_METAS_CONCLUIDAS)));
            p.setObservacoes(cursor.getString(cursor.getColumnIndexOrThrow(COL_PRG_OBSERVACOES)));
            cursor.close();
            return p;
        }
        return null;
    }

    public long inserirOuAtualizarProgresso(Progresso progresso) {
        SQLiteDatabase db = this.getWritableDatabase();
        Progresso existente = getProgressoPorUsuario(progresso.getUsuarioId());
        ContentValues cv = new ContentValues();
        cv.put(COL_PRG_USUARIO_ID, progresso.getUsuarioId());
        cv.put(COL_PRG_TOTAL_SESSOES, progresso.getTotalSessoes());
        cv.put(COL_PRG_METAS_CONCLUIDAS, progresso.getMetasConcluidas());
        cv.put(COL_PRG_OBSERVACOES, progresso.getObservacoes());
        if (existente != null) {
            return db.update(TABLE_PROGRESSO, cv, COL_PRG_USUARIO_ID + "=?",
                    new String[]{String.valueOf(progresso.getUsuarioId())});
        } else {
            return db.insert(TABLE_PROGRESSO, null, cv);
        }
    }

    public void limparDados() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_AGENDAMENTOS, null, null);
        db.delete(TABLE_FEEDBACKS, null, null);
        db.delete(TABLE_PROGRESSO, null, null);
    }
}
