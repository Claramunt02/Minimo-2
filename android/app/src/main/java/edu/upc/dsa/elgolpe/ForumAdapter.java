package edu.upc.dsa.elgolpe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import edu.upc.dsa.elgolpe.models.ForumMessage;

/** Llista dels missatges del fòrum: qui l'ha escrit, quan i què diu. */
public class ForumAdapter extends RecyclerView.Adapter<ForumAdapter.ViewHolder> {

    private final List<ForumMessage> missatges = new ArrayList<>();

    public void setMissatges(List<ForumMessage> nous) {
        missatges.clear();
        if (nous != null) missatges.addAll(nous);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_forum, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        ForumMessage m = missatges.get(position);
        h.tvAutor.setText(m.getUser());
        h.tvData.setText(m.getDate());
        h.tvText.setText(m.getMessage());
    }

    @Override
    public int getItemCount() {
        return missatges.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvAutor, tvData, tvText;

        ViewHolder(View v) {
            super(v);
            tvAutor = v.findViewById(R.id.tvAutor);
            tvData = v.findViewById(R.id.tvData);
            tvText = v.findViewById(R.id.tvText);
        }
    }
}
