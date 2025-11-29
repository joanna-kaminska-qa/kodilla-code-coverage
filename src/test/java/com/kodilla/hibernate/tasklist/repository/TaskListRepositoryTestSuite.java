package com.kodilla.hibernate.tasklist.repository;

import com.kodilla.hibernate.task.Task;
import com.kodilla.hibernate.task.TaskFinancialDetails;
import com.kodilla.hibernate.tasklist.TaskList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class TaskListRepositoryTestSuite {

    @Autowired
    private TaskListRepository taskListRepository;

    private static final String LISTNAME = "To do list";
    private static final String DESCRIPTION = "The list shows the most important tasks to do today";

    @Test
    void testFindByListName() {
        //Given
        TaskList taskList = new TaskList(LISTNAME, DESCRIPTION);

        Task task = new Task("Task 1", 5);
        TaskFinancialDetails financialDetails = new TaskFinancialDetails(new BigDecimal("50"), false);
        task.setTaskFinancialDetails(financialDetails);
        financialDetails.setTask(task);

        // przypisanie zadania do listy
        task.setTaskList(taskList);
        taskList.getTasks().add(task);

        taskListRepository.save(taskList);

        //When
        List<TaskList> listOfLists = taskListRepository.findByListName(LISTNAME);

        //Then
        Assertions.assertEquals(1, listOfLists.size());

        //CleanUp
        int id = listOfLists.get(0).getId();
        taskListRepository.deleteById(id);
    }
}
