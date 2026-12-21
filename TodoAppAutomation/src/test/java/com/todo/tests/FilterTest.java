package com.todo.tests;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FilterTest extends BaseTest {

    private void addTodo(String text) {
        driver.findElement(By.cssSelector(".new-todo")).sendKeys(text, Keys.ENTER);
    }

    private int countItems() {
        return driver.findElements(By.cssSelector(".todo-list li")).size();
    }

    private void addThreeAndCompleteFirst() {
        addTodo("Task 1");
        addTodo("Task 2");
        addTodo("Task 3");
        driver.findElement(By.cssSelector(".todo-list li:first-child .toggle")).click();
    }

    @Test(priority = 1)
    public void filterActive() {
        addThreeAndCompleteFirst();
        driver.findElement(By.linkText("Active")).click();
        Assert.assertEquals(countItems(), 2, "Active filter should show 2 items");
        System.out.println("Active filter verified");
    }

    @Test(priority = 2)
    public void filterCompleted() {
        addThreeAndCompleteFirst();
        driver.findElement(By.linkText("Completed")).click();
        Assert.assertEquals(countItems(), 1, "Completed filter should show 1 item");
        System.out.println("Completed filter verified");
    }

    @Test(priority = 3)
    public void filterAll() {
        addThreeAndCompleteFirst();
        driver.findElement(By.linkText("Active")).click();
        driver.findElement(By.linkText("All")).click();
        Assert.assertEquals(countItems(), 3, "All filter should show 3 items");
        System.out.println("All filter verified");
    }

    @Test(priority = 4)
    public void clearCompleted() {
        addThreeAndCompleteFirst();
        driver.findElement(By.cssSelector(".clear-completed")).click();
        Assert.assertEquals(countItems(), 2, "Completed item should be cleared");
        System.out.println("Clear completed verified");
    }
    @Test(priority = 5)
    public void toggleAll() {
        addTodo("Task 1");
        addTodo("Task 2");
        addTodo("Task 3");

        WebElement toggleAll = driver.findElement(
                By.cssSelector("input.toggle-all, #toggle-all"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", toggleAll);

        int completed = driver.findElements(By.cssSelector(".todo-list li.completed")).size();
        Assert.assertEquals(completed, 3, "All todos should be completed");
        System.out.println("Toggle all verified");
    }
}