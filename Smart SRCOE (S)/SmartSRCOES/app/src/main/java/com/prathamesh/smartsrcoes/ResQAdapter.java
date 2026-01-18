package com.prathamesh.smartsrcoes;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ResQAdapter extends RecyclerView.Adapter<ResQAdapter.ViewHolder> {

    Context context;
    static ArrayList<ResQModel> arrayList;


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
        holder.displayName.setText(arrayList.get(position).getDisasterType());
        holder.displayDescription.setText(arrayList.get(position).getDescription());
        holder.displaydate.setText(arrayList.get(position).getDate());
        holder.displaytime.setText(arrayList.get(position).getTime());
        holder.details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, RecyclerDetailActivity.class);
                intent.putExtra("status", "Active");
                intent.putExtra("type", currentItem.getDisasterType());
                intent.putExtra("location", currentItem.getLocation());
                intent.putExtra("date", currentItem.getDate());
                intent.putExtra("time", currentItem.getTime());
                intent.putExtra("uid", currentItem.getUid());
                intent.putExtra("name", currentItem.getName());
                intent.putExtra("contact", "1234567890");
                intent.putExtra("description", currentItem.getDescription());
                intent.putExtra("image_url", currentItem.getImgURL()); // Image from drawable
                context.startActivity(intent);
            }
        });
        holder.approved.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Approved", Toast.LENGTH_SHORT).show();
            }
        });
        holder.rejected.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                removeItem(holder.getAdapterPosition());
                Toast.makeText(context, "Rejected", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView displayName, displayDescription, displaydate, displaytime;
        LinearLayout approved, rejected, details;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            displayName = itemView.findViewById(R.id.disaster_name);
            displayDescription = itemView.findViewById(R.id.disaster_description);
            displaydate = itemView.findViewById(R.id.disaster_date);
            displaytime = itemView.findViewById(R.id.disaster_time);
            approved = itemView.findViewById(R.id.disaster_approved);
            rejected = itemView.findViewById(R.id.disaster_rejected);
            details = itemView.findViewById(R.id.details);
        }
    }

    public void updateData(ArrayList<ResQModel> newList) {

        this.arrayList.clear();
        this.arrayList.addAll(newList);
        notifyDataSetChanged();
        sendLocalNotification();
        Log.d("ResQAdapter", "Updated with " + newList.size() + " items");
        Toast.makeText(context, "new entry added", Toast.LENGTH_SHORT).show();
    }

    private  void  removeItem(int position) {
        ResQModel current_uid = arrayList.get(position);

        arrayList.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, arrayList.size());
        MainActivity.deleteDataOfFirestore(current_uid.getUid());
        Log.d("ResQAdapter", "Item removed at position " + position);

    }

    private void sendLocalNotification() {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        // Create notification channel (for Android 8.0 and above)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "RecyclerViewChannel",
                    "RecyclerView Updates",
                    NotificationManager.IMPORTANCE_DEFAULT
            );
            notificationManager.createNotificationChannel(channel);
        }

        // Create notification
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "RecyclerViewChannel")
                .setSmallIcon(R.drawable.user_ic)
                .setContentTitle("Data Updated")
                .setContentText("RecyclerView has been updated with new items.")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        // Show notification
        notificationManager.notify(1, builder.build());
    }

}


