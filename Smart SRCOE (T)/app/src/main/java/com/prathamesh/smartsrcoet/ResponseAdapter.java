package com.prathamesh.smartsrcoet;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ResponseAdapter extends RecyclerView.Adapter<ResponseAdapter.ViewHolder> {
    private final List<String> responses;

    public ResponseAdapter(List<String> responses) {
        this.responses = responses;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_response, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String response = responses.get(position);
        holder.tvResponse.setText(response);
        Log.d("ResponseAdapter", "Binding response: " + response);
    }

    @Override
    public int getItemCount() {
        return responses.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvResponse;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvResponse = itemView.findViewById(R.id.tv_response);
        }
    }
}