/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.to_do_list;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author DR.GEHAD
 */
public class To_Do_List {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    FileHandler fileHandler = new FileHandler("tasks.txt");
    TaskManager taskManager = new TaskManager();
    ArrayList<Task> loadedTasks = fileHandler.loadTasks();
for (int i = 0; i < loadedTasks.size(); i++) {
    taskManager.addTask(
        loadedTasks.get(i).getTitle(),
        loadedTasks.get(i).getPriority(),
        loadedTasks.get(i).getDate()
    );
}

boolean running = true;
while (running) {
    System.out.println(" To-Do App ");
    System.out.println("1. Add Task");
    System.out.println("2. Display Tasks");
    System.out.println("3. Search Tasks");
    System.out.println("4. Update Task");
    System.out.println("5. Update Status");
    System.out.println("6. Delete Task");
    System.out.println("7. Exit");
    System.out.print("Choose: ");
    int choice = input.nextInt();
    input.nextLine();
switch (choice) {
    case 1:
        System.out.print("Title: ");
        String title = input.nextLine();
        System.out.print("Priority (1-5): ");
        int priority = input.nextInt();
        input.nextLine();
        System.out.print("Due Date (YYYY-MM-DD): ");
        String dueDate = input.nextLine();
        taskManager.addTask(title, priority, dueDate);
        break;

    case 2:
        System.out.print("Sort by (date/priority): ");
        String sortBy = input.nextLine();
        taskManager.displayTasks(sortBy);
        break;

    case 3:
        System.out.print("Keyword: ");
        String keyword = input.nextLine();
        taskManager.searchTasks(keyword);
        break;

    case 4:
        System.out.print("Task ID: ");
        int updateId = input.nextInt();
        input.nextLine();
        System.out.print("New Title: ");
        String newTitle = input.nextLine();
        System.out.print("New Priority (1-5): ");
        int newPriority = input.nextInt();
        input.nextLine();
        System.out.print("New Due Date: ");
        String newDueDate =input.nextLine();
        taskManager.updateTask(updateId, newPriority,newTitle , newDueDate);
        break;

    case 5:
        System.out.print("Task ID: ");
        int statusId = input.nextInt();
        input.nextLine();
        System.out.print("New Status (Incomplete/Completed): ");
        String newStatus = input.nextLine();
        taskManager.updateStatus(statusId, newStatus);
        break;

    case 6:
        System.out.print("Task ID: ");
        int deleteId = input.nextInt();
        taskManager.deleteTask(deleteId);
        break;

    case 7:
        fileHandler.saveTasks(loadedTasks);
        running = false;
        break;
}
}
    }
}

   

