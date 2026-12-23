package com.lab.studentrecords;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {
    private StudentAdapter adapter;
    private MaterialButton btnSave;
    private DatabaseHelper databaseHelper;
    private TextInputEditText etDept;
    private TextInputEditText etEmail;
    private TextInputEditText etName;
    private TextInputEditText etRecordId;
    private TextInputEditText etSearch;
    private RecyclerView rvStudents;
    private final List<Student> studentList = new ArrayList();
    private TextView tvEmpty;
    private TextView tvRecordCount;

    
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        this.databaseHelper = new DatabaseHelper(this);
        initializeViews();
        setupRecyclerView();
        setupAddStudentForm();
        setupSearchFilter();
        loadStudents("");
    }

    private void initializeViews() {
        this.etName = findViewById(R.id.etName);
        this.etRecordId = findViewById(R.id.etRecordId);
        this.etDept = findViewById(R.id.etDept);
        this.etEmail = findViewById(R.id.etEmail);
        this.btnSave = findViewById(R.id.btnSave);
        this.etSearch = findViewById(R.id.etSearch);
        this.tvRecordCount = (TextView) findViewById(R.id.tvRecordCount);
        this.tvEmpty = (TextView) findViewById(R.id.tvEmpty);
        this.rvStudents = findViewById(R.id.rvStudents);
    }

    
    private void setupRecyclerView() {
        this.rvStudents.setLayoutManager(new LinearLayoutManager(this));
        this.adapter = new StudentAdapter(this.studentList, new StudentAdapter.OnStudentActionListener() {
            @Override // com.lab.studentrecords.StudentAdapter.OnStudentActionListener
            public void onEdit(Student student) {
                MainActivity.this.showEditStudentDialog(student);
            }

            @Override // com.lab.studentrecords.StudentAdapter.OnStudentActionListener
            public void onDelete(Student student) {
                MainActivity.this.confirmDeleteStudent(student);
            }
        });
        this.rvStudents.setAdapter(this.adapter);
    }

    private void setupAddStudentForm() {
        this.btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                MainActivity.this.handle_setupAddStudentForm_0(view);
            }
        });
    }

    
    
    public  void handle_setupAddStudentForm_0(View v) {
        String name = this.etName.getText() != null ? this.etName.getText().toString().trim() : "";
        String roll = this.etRecordId.getText() != null ? this.etRecordId.getText().toString().trim() : "";
        String dept = this.etDept.getText() != null ? this.etDept.getText().toString().trim() : "";
        String email = this.etEmail.getText() != null ? this.etEmail.getText().toString().trim() : "";
        if (TextUtils.isEmpty(name)) {
            this.etName.setError("Name is required");
            this.etName.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(roll)) {
            this.etRecordId.setError("Record ID is required");
            this.etRecordId.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(dept)) {
            this.etDept.setError("Department is required");
            this.etDept.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(email)) {
            this.etEmail.setError("Email is required");
            this.etEmail.requestFocus();
            return;
        }
        if (this.databaseHelper.isRecordIdExists(roll, -1L)) {
            this.etRecordId.setError("Record ID already exists in database!");
            Toast.makeText((Context) this, (CharSequence) "Error: Duplicate Record ID is not permitted", 1).show();
            return;
        }
        Student newStudent = new Student(name, roll, dept, email);
        long insertId = this.databaseHelper.insertStudent(newStudent);
        if (insertId != -1) {
            Toast.makeText((Context) this, (CharSequence) ("Student record saved successfully (ID: " + insertId + ")"), 0).show();
            clearFormFields();
            loadStudents(this.etSearch.getText() != null ? this.etSearch.getText().toString() : "");
            return;
        }
        Toast.makeText((Context) this, (CharSequence) "Failed to insert record into SQLite", 0).show();
    }

    private void clearFormFields() {
        this.etName.setText("");
        this.etRecordId.setText("");
        this.etDept.setText("");
        this.etEmail.setText("");
        this.etName.clearFocus();
        this.etRecordId.clearFocus();
        this.etDept.clearFocus();
        this.etEmail.clearFocus();
    }

    private void setupSearchFilter() {
        this.etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                MainActivity.this.loadStudents(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    
    public void loadStudents(String query) {
        this.studentList.clear();
        this.studentList.addAll(this.databaseHelper.searchStudents(query));
        this.adapter.notifyDataSetChanged();
        this.tvRecordCount.setText(this.studentList.size() + " Records");
        boolean zIsEmpty = this.studentList.isEmpty();
        TextView textView = this.tvEmpty;
        if (zIsEmpty) {
            textView.setVisibility(0);
            this.rvStudents.setVisibility(8);
        } else {
            textView.setVisibility(8);
            this.rvStudents.setVisibility(0);
        }
    }

    
    
    public void showEditStudentDialog(final Student student) {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_edit_student, (ViewGroup) null);
        final TextInputEditText etEditName = dialogView.findViewById(R.id.etEditName);
        final TextInputEditText etEditRoll = dialogView.findViewById(R.id.etEditRoll);
        final TextInputEditText etEditDept = dialogView.findViewById(R.id.etEditDept);
        final TextInputEditText etEditEmail = dialogView.findViewById(R.id.etEditEmail);
        etEditName.setText(student.getName());
        etEditRoll.setText(student.getRecordId());
        etEditDept.setText(student.getDepartment());
        etEditEmail.setText(student.getEmail());
        new AlertDialog.Builder(this).setTitle("Edit Student Record").setView(dialogView).setPositiveButton("Update", new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.this.handle_showEditStudentDialog_0(etEditName, etEditRoll, etEditDept, etEditEmail, student, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    
    
    public  void handle_showEditStudentDialog_0(TextInputEditText etEditName, TextInputEditText etEditRoll, TextInputEditText etEditDept, TextInputEditText etEditEmail, Student student, DialogInterface dialog, int which) {
        String updatedName = etEditName.getText() != null ? etEditName.getText().toString().trim() : "";
        String updatedRoll = etEditRoll.getText() != null ? etEditRoll.getText().toString().trim() : "";
        String updatedDept = etEditDept.getText() != null ? etEditDept.getText().toString().trim() : "";
        String updatedEmail = etEditEmail.getText() != null ? etEditEmail.getText().toString().trim() : "";
        if (TextUtils.isEmpty(updatedName) || TextUtils.isEmpty(updatedRoll) || TextUtils.isEmpty(updatedDept) || TextUtils.isEmpty(updatedEmail)) {
            Toast.makeText((Context) this, (CharSequence) "Update cancelled: All fields are required", 0).show();
            return;
        }
        if (this.databaseHelper.isRecordIdExists(updatedRoll, student.getId())) {
            Toast.makeText((Context) this, (CharSequence) "Cannot update: Record ID already assigned to another student", 1).show();
            return;
        }
        student.setName(updatedName);
        student.setRecordId(updatedRoll);
        student.setDepartment(updatedDept);
        student.setEmail(updatedEmail);
        int rows = this.databaseHelper.updateStudent(student);
        if (rows > 0) {
            Toast.makeText((Context) this, (CharSequence) "Student record updated in SQLite", 0).show();
            loadStudents(this.etSearch.getText() != null ? this.etSearch.getText().toString() : "");
        } else {
            Toast.makeText((Context) this, (CharSequence) "Failed to update record", 0).show();
        }
    }

    
    
    public void confirmDeleteStudent(final Student student) {
        new AlertDialog.Builder(this).setTitle("Delete Student Record").setMessage("Are you sure you want to permanently delete " + student.getName() + " (" + student.getRecordId() + ") from the database?").setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.this.handle_confirmDeleteStudent_0(student, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
    }

    
    
    public  void handle_confirmDeleteStudent_0(Student student, DialogInterface dialog, int which) {
        int rows = this.databaseHelper.deleteStudent(student.getId());
        if (rows > 0) {
            Toast.makeText((Context) this, (CharSequence) "Record deleted from SQLite", 0).show();
            loadStudents(this.etSearch.getText() != null ? this.etSearch.getText().toString() : "");
        } else {
            Toast.makeText((Context) this, (CharSequence) "Failed to delete record", 0).show();
        }
    }

    protected void onResume() {
        super.onResume();
        loadStudents(this.etSearch.getText() != null ? this.etSearch.getText().toString() : "");
    }
}
