package com.example.mentorlink.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mentorlink.R;
import com.example.mentorlink.models.Agendamento;
import com.example.mentorlink.utils.Constants;

import java.util.List;

public class HistoricoAdapter extends RecyclerView.Adapter<HistoricoAdapter.HistoricoViewHolder> {

    private final Context context;
    private final List<Agendamento> agendamentos;
    private OnItemLongClickListener longClickListener;

    public interface OnItemLongClickListener {
        void onLongClick(Agendamento agendamento, int position);
    }

    public HistoricoAdapter(Context context, List<Agendamento> agendamentos) {
        this.context = context;
        this.agendamentos = agendamentos;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    @NonNull
    @Override
    public HistoricoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_historico, parent, false);
        return new HistoricoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoricoViewHolder holder, int position) {
        Agendamento ag = agendamentos.get(position);

        holder.tvMentor.setText(ag.getMentor());
        holder.tvTema.setText(ag.getTema() != null && !ag.getTema().isEmpty() ? ag.getTema() : "Sem tema definido");
        holder.tvData.setText(ag.getData() != null ? ag.getData() : "—");
        holder.tvHora.setText(ag.getHorario() != null ? " • " + ag.getHorario() : "");
        holder.tvStatus.setText(ag.getStatus());

        // Estilo do status
        String status = ag.getStatus();
        if (Constants.STATUS_CONCLUIDO.equals(status)) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_concluido);
            holder.tvStatus.setTextColor(Color.parseColor("#2E7D32"));
            holder.viewTimeline.setBackgroundColor(Color.parseColor("#4CAF50"));
        } else if (Constants.STATUS_CANCELADO.equals(status)) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_cancelado);
            holder.tvStatus.setTextColor(Color.parseColor("#C62828"));
            holder.viewTimeline.setBackgroundColor(Color.parseColor("#E53935"));
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_agendado);
            holder.tvStatus.setTextColor(Color.parseColor("#0D47A1"));
            holder.viewTimeline.setBackgroundColor(Color.parseColor("#0D47A1"));
        }

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onLongClick(ag, position);
                return true;
            }
            return false;
        });

        holder.itemView.setAnimation(AnimationUtils.loadAnimation(context, android.R.anim.slide_in_left));
    }

    @Override
    public int getItemCount() {
        return agendamentos != null ? agendamentos.size() : 0;
    }

    public void removerItem(int position) {
        agendamentos.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, agendamentos.size());
    }

    static class HistoricoViewHolder extends RecyclerView.ViewHolder {
        TextView tvMentor, tvTema, tvData, tvHora, tvStatus;
        View viewTimeline;

        HistoricoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvMentor = itemView.findViewById(R.id.tv_mentor_historico);
            tvTema = itemView.findViewById(R.id.tv_tema_historico);
            tvData = itemView.findViewById(R.id.tv_data_historico);
            tvHora = itemView.findViewById(R.id.tv_hora_historico);
            tvStatus = itemView.findViewById(R.id.tv_status_historico);
            viewTimeline = itemView.findViewById(R.id.view_timeline);
        }
    }
}
