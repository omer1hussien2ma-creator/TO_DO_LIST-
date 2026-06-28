/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.to_do_list;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author DR.GEHAD
 */
public class FileHandler {
    private String fileName;

    public FileHandler(String fileName) {
        this.fileName = fileName;
    }
   public void saveTasks(ArrayList<Task> tasks){
   try{
   FileWriter fw=new FileWriter(fileName);
   for(int i=0;i<tasks.size();i++){
   Task t=tasks.get(i);
   fw.write(t.getId()+" , "+t.getTitle()+" , "+t.getPriority()+" , "+t.getDate()+" , "+t.getStatus() );
   }
   fw.close();
   }
   catch(IOException e){
       System.out.println("Erorr Donot Save The Task ");
   }} 
  public ArrayList<Task> loadTasks() {
    ArrayList<Task> tasks = new ArrayList<>();
    try {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[0]);
            String title = parts[1];
            int priority = Integer.parseInt(parts[2]);
            String dueDate = parts[3];
            String status = parts[4];
            tasks.add(new Task(id, priority, title, dueDate, status));
        }
        br.close();
    } catch (IOException e) {
        System.out.println("No saved tasks found!");
    }
    return tasks;
}
  
}
