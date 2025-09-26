package org.schildawg.coding.steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.schildawg.coding.ArithmeticCarry;

public class ArithmeticCarrySteps {

    private ArithmeticCarry arithmeticCarry;
    private int actualCount;

    @Given("an arithmetic carry calculator")
    public void an_arithmetic_carry_calculator() {
        arithmeticCarry = new ArithmeticCarry();
    }

    @When("I count the carry operations between {int} and {int}")
    public void i_count_the_carry_operations_between_and(Integer a, Integer b) throws Exception {
        actualCount = arithmeticCarry.numberOfCarryOperations(a, b);
    }

    @Then("the number of carry operations should be {int}")
    public void the_number_of_carry_operations_should_be(Integer expectedCount) {
        Assertions.assertEquals(expectedCount.intValue(), actualCount,
                String.format("Expected %d carry operations but got %d", expectedCount, actualCount));
    }
}