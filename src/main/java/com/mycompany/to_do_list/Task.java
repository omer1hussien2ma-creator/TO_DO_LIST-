/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.to_do_list;

/**
 *
 * @author DR.GEHAD
 */
public class Task {
    
    private int id;
    private int priority;
    private String title;
    private String Date;
    private String status;

    public Task(int id, int priority, String title, String Date, String status) {
        this.id = id;
        this.priority = priority;
        this.title = title;
        this.Date = Date;
        this.status = status;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getPriority() {
        return priority;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return Date;
    }

    public String getStatus() {
        return status;
    }   
}
