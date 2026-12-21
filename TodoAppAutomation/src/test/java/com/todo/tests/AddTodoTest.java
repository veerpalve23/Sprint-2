package com.todo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class AddTodoTest extends BaseTest {

    @Test(priority = 1)
    public void addSingleTodo() {
        WebElement input = driver.findElement(By.cssSelector(".new-todo"));
        input.sendKeys("Learn Selenium", Keys.ENTER);

        List<WebElement> items = driver.findElements(By.cssSelector(".todo-list li"));
        Assert.assertEquals(items.size(), 1, "Todo was not added");
        Assert.assertEquals(items.get(0).getText(), "Learn Selenium");
        System.out.println("Single todo added");
    }

    @Test(priority = 2)
    public void addMultipleTodos() {
        WebElement input = driver.findElement(By.cssSelector(".new-todo"));
        input.sendKeys("Task 1", Keys.ENTER);
        input.sendKeys("Task 2", Keys.ENTER);
        input.sendKeys("Task 3", Keys.ENTER);

        List<WebElement> items = driver.findElements(By.cssSelector(".todo-list li"));
        Assert.assertEquals(items.size(), 3, "Expected 3 todos");
        System.out.println("Multiple todos added");
    }

    @Test(priority = 3)
    public void addEmptyTodo() {
        driver.findElement(By.cssSelector(".new-todo")).sendKeys(Keys.ENTER);

        List<WebElement> items = driver.findElements(By.cssSelector(".todo-list li"));
        Assert.assertEquals(items.size(), 0, "Empty todo should not be added");
        System.out.println("Empty todo rejected");
    }
}