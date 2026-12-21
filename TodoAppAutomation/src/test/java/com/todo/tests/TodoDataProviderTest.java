package com.todo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TodoDataProviderTest extends BaseTest {

    @DataProvider(name = "todoData")
    public Object[][] getTodoData() {
        return new Object[][] {
            {"Buy milk"},
            {"Learn TestNG"},
            {"Call 9876543210"},
            {"Special chars !@#$%"},
            {"A very long todo item to check that long text is accepted properly"}
        };
    }

    @Test(dataProvider = "todoData")
    public void addTodoWithData(String todoText) {
        driver.findElement(By.cssSelector(".new-todo")).sendKeys(todoText, Keys.ENTER);

        String actual = driver.findElement(By.cssSelector(".todo-list li label")).getText();
        System.out.println("Added: " + todoText);
        Assert.assertEquals(actual, todoText, "Todo text mismatch");
    }
}