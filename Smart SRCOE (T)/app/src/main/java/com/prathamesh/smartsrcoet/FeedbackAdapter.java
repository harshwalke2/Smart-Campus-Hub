package com.prathamesh.smartsrcoet;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Map;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.ViewHolder> {

    private final Context context;
    private final ArrayList<FeedbackModel> items;

    public FeedbackAdapter(Context context, ArrayList<FeedbackModel> items) {
        this.context = context;
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.recyclerview_feedback, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FeedbackModel item = items.get(position);

        holder.tvName.setText(item.getManualName());
        holder.tvDate.setText(item.getDate());
        holder.tvClass.setText("     "+item.getClassName());
        setTeacherAverages(holder, item.getTeacherAverages(), item.getClassName());

        holder.itemView.setOnClickListener(v -> openDetailActivity(item));
    }

    private void setTeacherAverages(ViewHolder holder, Map<String, Double> averages, String className) {
        if (averages == null) return;

        String[] teacherNames;
        if (className.equals("3rd Year")) {
            teacherNames = new String[]{
                    "Pratiksha Raut (MGT)",
                    "Kadambari Ghodekar (PWP)",
                    "Harshada Khandre (MAD)",
                    "Ajinkya Farkade (ETI)",
                    "Priyanka Wagh (NIS/PHP)",
                    "Neha Pavitrakar (EDE)",
                    "Ajinkya Farkade (CPE)"
            };
        } else {
            teacherNames = new String[]{
                    "Gulnaaz Sayyad (DCN)",
                    "Sachin Gaikwad (MIC)",
                    "Neha Pavitrakar (JPR)",
                    "Sujeet Hanchate (ESS)",
                    "Priyanka Wagh (PWP)",
                    "Ajinkya Farkade (UI/UX)"
            };
        }

        holder.tvTeacher1.setText(formatAverage(teacherNames[0], averages));
        holder.tvTeacher2.setText(formatAverage(teacherNames[1], averages));
        holder.tvTeacher3.setText(formatAverage(teacherNames[2], averages));
        holder.tvTeacher4.setText(formatAverage(teacherNames[3], averages));
        holder.tvTeacher5.setText(formatAverage(teacherNames[4], averages));

        if (teacherNames.length > 5) {
            holder.tvTeacher6.setVisibility(View.VISIBLE);
            holder.tvTeacher6.setText(formatAverage(teacherNames[5], averages));
        } else {
            holder.tvTeacher6.setVisibility(View.GONE);
        }

        if (teacherNames.length > 6) {
            holder.tvTeacher7.setVisibility(View.VISIBLE);
            holder.tvTeacher7.setText(formatAverage(teacherNames[6], averages));
        } else {
            holder.tvTeacher7.setVisibility(View.GONE);
        }
    }

    private String formatAverage(String teacher, Map<String, Double> averages) {
        return teacher + ": " + String.format("%.1f", averages.getOrDefault(teacher, 0.0));
    }

    private void openDetailActivity(FeedbackModel item) {
        Intent intent = new Intent(context, RecyclerDetailActivity.class);
        intent.putExtra("feedbackId", item.getGmail());
        intent.putExtra("date", item.getDate());
        intent.putExtra("className", item.getClassName());
        intent.putExtra("manualName", item.getManualName());
        intent.putExtra("googleName", item.getGoogleName());
        intent.putExtra("responses", (java.io.Serializable) item.getResponses());
        intent.putExtra("teacherAverages", (java.io.Serializable) item.getTeacherAverages());

        // Log the data being passed
        Log.d("FeedbackAdapter", "Responses: " + item.getResponses().toString());
        Log.d("FeedbackAdapter", "Teacher Averages: " + item.getTeacherAverages().toString());

        context.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDate,tvClass, tvTeacher1, tvTeacher2, tvTeacher3, tvTeacher4, tvTeacher5, tvTeacher6, tvTeacher7;
        LinearLayout details;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvClass = itemView.findViewById(R.id.tv_class);
            tvTeacher1 = itemView.findViewById(R.id.tv_teacher1);
            tvTeacher2 = itemView.findViewById(R.id.tv_teacher2);
            tvTeacher3 = itemView.findViewById(R.id.tv_teacher3);
            tvTeacher4 = itemView.findViewById(R.id.tv_teacher4);
            tvTeacher5 = itemView.findViewById(R.id.tv_teacher5);
            tvTeacher6 = itemView.findViewById(R.id.tv_teacher6);
            tvTeacher7 = itemView.findViewById(R.id.tv_teacher7);
            details = itemView.findViewById(R.id.details);
        }
    }
}