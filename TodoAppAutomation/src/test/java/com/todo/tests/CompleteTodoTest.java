package com.todo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CompleteTodoTest extends BaseTest {

    private void addTodo(String text) {
        driver.findElement(By.cssSelector(".new-todo")).sendKeys(text, Keys.ENTER);
    }

    @Test(priority = 1)
    public void markTodoComplete() {
        addTodo("Task 1");
        addTodo("Task 2");

        driver.findElement(By.cssSelector(".todo-list li:first-child .toggle")).click();

        String itemClass = driver.findElement(
                By.cssSelector(".todo-list li:first-child")).getAttribute("class");
        Assert.assertTrue(itemClass.contains("completed"), "Todo not marked complete");
        System.out.println("Todo marked complete");
    }

    @Test(priority = 2)
    public void verifyItemsLeftCounter() {
        addTodo("Task 1");
        addTodo("Task 2");
        addTodo("Task 3");

        driver.findElement(By.cssSelector(".todo-list li:first-child .toggle")).click();

        String count = driver.findElement(By.cssSelector(".todo-count")).getText();
        System.out.println("Counter: " + count);
        Assert.assertTrue(count.contains("2"), "Counter should show 2 items left");
    }

    @Test(priority = 3)
    public void unCompleteTodo() {
        addTodo("Task 1");

        driver.findElement(By.cssSelector(".todo-list li .toggle")).click();
        driver.findElement(By.cssSelector(".todo-list li .toggle")).click();

        String itemClass = driver.findElement(By.cssSelector(".todo-list li")).getAttribute("class");
        Assert.assertFalse(itemClass.contains("completed"), "Todo should be active again");
        System.out.println("Todo un-completed");
    }
}