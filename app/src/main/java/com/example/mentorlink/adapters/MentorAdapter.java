package com.example.mentorlink.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mentorlink.R;
import com.example.mentorlink.interfaces.OnMentorClickListener;
import com.example.mentorlink.models.Mentor;

import java.util.List;
import java.util.Locale;

public class MentorAdapter extends RecyclerView.Adapter<MentorAdapter.MentorViewHolder> {

    private final Context context;
    private List<Mentor> mentores;
    private final OnMentorClickListener listener;

    public MentorAdapter(Context context, List<Mentor> mentores, OnMentorClickListener listener) {
        this.context = context;
        this.mentores = mentores;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MentorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_mentor, parent, false);
        return new MentorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MentorViewHolder holder, int position) {
        Mentor mentor = mentores.get(position);

        holder.tvNome.setText(mentor.getNome());
        holder.tvCurso.setText(mentor.getCurso());
        holder.tvEspecialidade.setText(mentor.getEspecialidade());
        holder.tvPeriodo.setText(mentor.getPeriodo() + "° período");
        holder.tvAvaliacao.setText(String.format(Locale.getDefault(), "%.1f", mentor.getAvaliacao()));
        holder.tvTotalMentorias.setText("• " + mentor.getTotalMentorias() + " mentorias");

        holder.btnAgendar.setOnClickListener(v -> {
            if (listener != null) listener.onAgendarClick(mentor);
        });

        // Animação de entrada
        holder.itemView.setAnimation(AnimationUtils.loadAnimation(context, android.R.anim.fade_in));
    }

    @Override
    public int getItemCount() {
        return mentores != null ? mentores.size() : 0;
    }

    public void filtrar(List<Mentor> listaFiltrada) {
        this.mentores = listaFiltrada;
        notifyDataSetChanged();
    }

    static class MentorViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvCurso, tvEspecialidade, tvPeriodo, tvAvaliacao, tvTotalMentorias;
        Button btnAgendar;

        MentorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tv_nome_mentor);
            tvCurso = itemView.findViewById(R.id.tv_curso_mentor);
            tvEspecialidade = itemView.findViewById(R.id.tv_especialidade_mentor);
            tvPeriodo = itemView.findViewById(R.id.tv_periodo_mentor);
            tvAvaliacao = itemView.findViewById(R.id.tv_avaliacao_mentor);
            tvTotalMentorias = itemView.findViewById(R.id.tv_total_mentorias);
            btnAgendar = itemView.findViewById(R.id.btn_agendar);
        }
    }
}
