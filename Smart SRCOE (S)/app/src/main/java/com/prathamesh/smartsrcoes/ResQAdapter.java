package com.prathamesh.smartsrcoes;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ResQAdapter extends RecyclerView.Adapter<ResQAdapter.ViewHolder> {

    private Context context;
    private ArrayList<ResQModel> arrayList;

    public ResQAdapter(Context context, ArrayList<ResQModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recyclerview_disasters, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ResQModel currentItem = arrayList.get(position);

        // **Binding Firestore Data to UI**
        holder.noticeTitle.setText(currentItem.getSubject());  // "subject" from Firestore
        holder.noticeDescription.setText(currentItem.getDescription()); // "description"
        holder.noticeDate.setText(currentItem.getDate());  // "date"
        holder.noticeTime.setText(currentItem.getTime());  // "time"

        // **Opening Details Activity ONLY IF USED IN NoticeActivity**
        holder.details.setOnClickListener(v -> {
            if (context instanceof NoticeActivity) {  // Prevent redirection in TimetableActivity
                Intent intent = new Intent(context, RecyclerDetailActivity.class);
                intent.putExtra("status", currentItem.getStatus());
                intent.putExtra("name", currentItem.getName());
                intent.putExtra("date", currentItem.getDate());
                intent.putExtra("time", currentItem.getTime());
                intent.putExtra("subject", currentItem.getSubject());
                intent.putExtra("description", currentItem.getDescription());
                intent.putExtra("uid", currentItem.getUid());
                intent.putExtra("contact", "1234567890");
                intent.putExtra("image_url", currentItem.getImgURL()); // Ensure this is set

                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView noticeTitle, noticeDescription, noticeDate, noticeTime;
        LinearLayout details;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            noticeTitle = itemView.findViewById(R.id.notice_title);
            noticeDescription = itemView.findViewById(R.id.notice_description);
            noticeDate = itemView.findViewById(R.id.notice_date);
            noticeTime = itemView.findViewById(R.id.notice_time);
            details = itemView.findViewById(R.id.details);
        }
    }

    public void updateData(ArrayList<ResQModel> newList) {
        this.arrayList.clear();
        this.arrayList.addAll(newList);
        notifyDataSetChanged();
        Log.d("ResQAdapter", "Updated with " + newList.size() + " items");
        Toast.makeText(context, "New notice added", Toast.LENGTH_SHORT).show();
    }
}
