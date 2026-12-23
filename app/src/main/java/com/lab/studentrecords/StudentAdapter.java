package com.lab.studentrecords;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;


public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {
    private final OnStudentActionListener listener;
    private final List<Student> students;

    public interface OnStudentActionListener {
        void onDelete(Student student);

        void onEdit(Student student);
    }

    public StudentAdapter(List<Student> students, OnStudentActionListener listener) {
        this.students = students;
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new ViewHolder(view);
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        final Student s = this.students.get(position);
        holder.tvName.setText(s.getName());
        holder.tvRecordId.setText(s.getRecordId());
        holder.tvDept.setText("Department: " + s.getDepartment());
        holder.tvEmail.setText("Email: " + s.getEmail());
        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StudentAdapter.this.handle_onBindViewHolder_0(s, view);
            }
        });
        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                StudentAdapter.this.handle_onBindViewHolder_1(s, view);
            }
        });
    }

    
    public  void handle_onBindViewHolder_0(Student s, View v) {
        if (this.listener != null) {
            this.listener.onEdit(s);
        }
    }

    
    public  void handle_onBindViewHolder_1(Student s, View v) {
        if (this.listener != null) {
            this.listener.onDelete(s);
        }
    }

    public int getItemCount() {
        return this.students.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialButton btnDelete;
        MaterialButton btnEdit;
        TextView tvDept;
        TextView tvEmail;
        TextView tvName;
        TextView tvRecordId;

        ViewHolder(View itemView) {
            super(itemView);
            this.tvName = (TextView) itemView.findViewById(R.id.tvStudentName);
            this.tvRecordId = (TextView) itemView.findViewById(R.id.tvStudentRoll);
            this.tvDept = (TextView) itemView.findViewById(R.id.tvStudentDept);
            this.tvEmail = (TextView) itemView.findViewById(R.id.tvStudentEmail);
            this.btnEdit = itemView.findViewById(R.id.btnEdit);
            this.btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
