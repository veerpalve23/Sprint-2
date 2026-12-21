package com.todo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class EditDeleteTodoTest extends BaseTest {

    private void addTodo(String text) {
        driver.findElement(By.cssSelector(".new-todo")).sendKeys(text, Keys.ENTER);
    }

    @Test(priority = 1)
    public void editTodo() {
        addTodo("Old Task");

        WebElement label = driver.findElement(By.cssSelector(".todo-list li label"));
        new Actions(driver).doubleClick(label).perform();

        WebElement editBox = driver.findElement(
                By.cssSelector(".todo-list li input.edit, .todo-list li .input-container input"));
        editBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editBox.sendKeys("Updated Task", Keys.ENTER);

        String text = driver.findElement(By.cssSelector(".todo-list li label")).getText();
        Assert.assertEquals(text, "Updated Task", "Todo was not edited");
        System.out.println("Todo edited");
    }

    @Test(priority = 2)
    public void deleteTodo() {
        addTodo("Task to delete");

        WebElement item = driver.findElement(By.cssSelector(".todo-list li"));
        WebElement deleteBtn = item.findElement(By.cssSelector(".destroy"));
        new Actions(driver).moveToElement(item).click(deleteBtn).perform();

        List<WebElement> items = driver.findElements(By.cssSelector(".todo-list li"));
        Assert.assertEquals(items.size(), 0, "Todo was not deleted");
        System.out.println("Todo deleted");
    }

    @Test(priority = 3)
    public void deleteOneOfMany() {
        addTodo("Task 1");
        addTodo("Task 2");
        addTodo("Task 3");

        WebElement second = driver.findElement(By.cssSelector(".todo-list li:nth-child(2)"));
        WebElement deleteBtn = second.findElement(By.cssSelector(".destroy"));
        new Actions(driver).moveToElement(second).click(deleteBtn).perform();

        List<WebElement> items = driver.findElements(By.cssSelector(".todo-list li"));
        Assert.assertEquals(items.size(), 2, "Expected 2 todos after delete");
        System.out.println("One todo deleted from many");
    }
}