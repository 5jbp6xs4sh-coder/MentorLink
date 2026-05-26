package com.example.mentorlink.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mentorlink.R;
import com.example.mentorlink.models.Feedback;

import java.util.List;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.FeedbackViewHolder> {

    private final Context context;
    private final List<Feedback> feedbacks;

    public FeedbackAdapter(Context context, List<Feedback> feedbacks) {
        this.context = context;
        this.feedbacks = feedbacks;
    }

    @NonNull
    @Override
    public FeedbackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_feedback, parent, false);
        return new FeedbackViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedbackViewHolder holder, int position) {
        Feedback fb = feedbacks.get(position);
        holder.ratingBar.setRating(fb.getNota());
        holder.tvComentario.setText(fb.getComentario() != null && !fb.getComentario().isEmpty()
                ? fb.getComentario() : "Sem comentário");
        holder.tvNota.setText(String.valueOf((int) fb.getNota()) + "/5");
    }

    @Override
    public int getItemCount() {
        return feedbacks != null ? feedbacks.size() : 0;
    }

    static class FeedbackViewHolder extends RecyclerView.ViewHolder {
        RatingBar ratingBar;
        TextView tvComentario, tvNota;

        FeedbackViewHolder(@NonNull View itemView) {
            super(itemView);
            ratingBar = itemView.findViewById(R.id.rating_bar_item);
            tvComentario = itemView.findViewById(R.id.tv_comentario_item);
            tvNota = itemView.findViewById(R.id.tv_nota_item);
        }
    }
}
