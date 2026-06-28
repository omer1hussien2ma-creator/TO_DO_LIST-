/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.to_do_list;

import java.util.ArrayList;

/**
 *
 * @author DR.GEHAD
 */
public class TaskManager {
    private ArrayList<Task>tasks=new ArrayList<>();
    private int nextID=1;
    
    public void addTask(String title , int priority , String Date){
    Task newTask=new Task(nextID , priority , title , Date , "Incomplete");
    tasks.add(newTask);
    nextID++;          
    }
    public void displayTasks(String sortBy){
        if(sortBy.equals("date")){
        tasks.sort((a,b) ->a.getDate().compareTo(b.getDate()));
        }
        else if(sortBy.equals("priority")){
            tasks.sort((a,b) -> b.getPriority() - a.getPriority());
        }
        for(int i=0;i<tasks.size();i++){
        Task t=tasks.get(i);
            System.out.println(t.getId()+" , "+t.getTitle()+" , "+t.getPriority()+" , "+t.getDate()+" , "+t.getStatus());
        }
    }
    public void searchTasks(String keyword){
     for(int i=0;i<tasks.size();i++){
        Task t=tasks.get(i);
     if(t.getTitle().contains(keyword)){
     System.out.println(t.getId()+" , "+t.getTitle()+" , "+t.getPriority()+" , "+t.getDate()+" , "+t.getStatus());
     }
     
     }
    
    }
    public Task getTaskById(int id){
     for(int i=0;i<tasks.size();i++){
     if(tasks.get(i).getId()==id){
     return tasks.get(i);
     }
     }
     return null;
    }
    public void updateTask(int id ,int newPriority ,String newTitle ,String newDate){
    Task t=getTaskById(id);
    if(t!=null){
    t.setTitle(newTitle);
    t.setPriority(newPriority);
    t.setDate(newDate);
        System.out.println("Task Is Updated");
    }
    else{
        System.out.println("Task Isnot Updated");
    }}
    public void updateStatus(int id ,String newStatus){
    Task t=getTaskById(id);
    if(t!=null){
    t.setStatus(newStatus);
    System.out.println("Status Is Updated");
    }
    else{
        System.out.println("Status Isnot Updated");
    }
    }
    public void deleteTask(int id){
    for(int i=0;i<tasks.size();i++){
    if(tasks.get(i).getId()==id){
    tasks.remove(i);
        System.out.println("Task is deleted");
        return;
    }}
        System.out.println("Task isnot found");
    }

}
