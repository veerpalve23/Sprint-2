package com.todo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.List;

public class TodoEndToEndTest extends BaseTest {

    private int countItems() {
        return driver.findElements(By.cssSelector(".todo-list li")).size();
    }

    @Test
    public void completeTodoFlow() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Step 1: Verify app is open
        Assert.assertTrue(driver.getCurrentUrl().contains("todomvc"), "Wrong website");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".new-todo")));
        System.out.println("Step 1: App opened");

        // Step 2: Add three todos
        WebElement input = driver.findElement(By.cssSelector(".new-todo"));
        input.sendKeys("Write test cases", Keys.ENTER);
        input.sendKeys("Run test suite", Keys.ENTER);
        input.sendKeys("Submit project", Keys.ENTER);
        Assert.assertEquals(countItems(), 3, "Expected 3 todos");
        System.out.println("Step 2: Three todos added");

        // Step 3: Edit the first todo
        WebElement firstLabel = driver.findElement(By.cssSelector(".todo-list li:first-child label"));
        new Actions(driver).doubleClick(firstLabel).perform();
        WebElement editBox = driver.findElement(
                By.cssSelector(".todo-list li input.edit, .todo-list li .input-container input"));
        editBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editBox.sendKeys("Write automation test cases", Keys.ENTER);
        Assert.assertEquals(
                driver.findElement(By.cssSelector(".todo-list li:first-child label")).getText(),
                "Write automation test cases");
        System.out.println("Step 3: First todo edited");

        // Step 4: Complete the first two todos
        driver.findElement(By.cssSelector(".todo-list li:nth-child(1) .toggle")).click();
        driver.findElement(By.cssSelector(".todo-list li:nth-child(2) .toggle")).click();
        Assert.assertEquals(
                driver.findElements(By.cssSelector(".todo-list li.completed")).size(), 2);
        Assert.assertTrue(driver.findElement(By.cssSelector(".todo-count")).getText().contains("1"),
                "Counter should show 1 item left");
        System.out.println("Step 4: Two todos completed");

        // Step 5: Check the Active filter
        driver.findElement(By.linkText("Active")).click();
        Assert.assertEquals(countItems(), 1, "Active filter should show 1 item");
        System.out.println("Step 5: Active filter verified");

        // Step 6: Check the Completed filter
        driver.findElement(By.linkText("Completed")).click();
        Assert.assertEquals(countItems(), 2, "Completed filter should show 2 items");
        System.out.println("Step 6: Completed filter verified");

        // Step 7: Clear completed todos
        driver.findElement(By.cssSelector(".clear-completed")).click();
        driver.findElement(By.linkText("All")).click();
        Assert.assertEquals(countItems(), 1, "Only 1 todo should remain");
        System.out.println("Step 7: Completed todos cleared");

        // Step 8: Delete the last todo
        WebElement item = driver.findElement(By.cssSelector(".todo-list li"));
        WebElement deleteBtn = item.findElement(By.cssSelector(".destroy"));
        new Actions(driver).moveToElement(item).click(deleteBtn).perform();
        Assert.assertEquals(countItems(), 0, "List should be empty");
        System.out.println("Step 8: Last todo deleted. Flow complete");
    }
}