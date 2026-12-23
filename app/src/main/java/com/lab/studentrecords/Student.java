package com.lab.studentrecords;


public class Student {
    private String department;
    private String email;
    private long id;
    private String name;
    private String recordId;

    public Student(long id, String name, String recordId, String department, String email) {
        this.id = id;
        this.name = name;
        this.recordId = recordId;
        this.department = department;
        this.email = email;
    }

    public Student(String name, String recordId, String department, String email) {
        this(-1L, name, recordId, department, email);
    }

    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRecordId() {
        return this.recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getDepartment() {
        return this.department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
