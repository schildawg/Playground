package org.schildawg.coding.steps;

import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.schildawg.coding.MoneyChanger;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

public class MoneyChangerSteps {
    private MoneyChanger moneyChanger;
    private List<?> result;

    @Given("a money changer")
    public void a_money_changer() {
        this.moneyChanger = new MoneyChanger();
    }

    @When("I exchange {int} cents")
    public void i_exchange_cents(Integer cents) {
        //noinspection unchecked
        this.result = moneyChanger.exchange(cents);
    }

    @Then("I should get no coins")
    public void i_should_get_no_coins() {
        Assertions.assertTrue(result == null || result.isEmpty(),
                "Expected no coins, but got: " + (result == null ? "null" : result.toString()));
    }

    @Then("I should get the following coins in order:")
    public void i_should_get_the_following_coins_in_order(List<Map<String, String>> rows) {
        Assertions.assertNotNull(result, "No result list was returned");
        Assertions.assertEquals(rows.size(), result.size(), "Coin list size differs");

        for (int i = 0; i < rows.size(); i++) {
            Map<String, String> expected = rows.get(i);
            Object tuple = result.get(i);

            int expectedCount = Integer.parseInt(expected.get("count"));
            String expectedName = expected.get("name");

            int actualCount = getElement0AsInt(tuple);
            String actualName = getElement1Name(tuple);

            Assertions.assertEquals(expectedCount, actualCount, "Mismatch at index " + i + " (count)");
            Assertions.assertEquals(expectedName, actualName, "Mismatch at index " + i + " (name)");
        }
    }

    // --- Helpers to avoid coupling to a specific tuple/coin class ---
    private int getElement0AsInt(Object tuple) {
        // Tries getElement0(), getValue0(), or _1()
        Integer v = tryInvokeInt(tuple, "getElement0");
        if (v == null) v = tryInvokeInt(tuple, "getValue0");
        if (v == null) v = tryInvokeInt(tuple, "_1");
        if (v == null) throw new IllegalStateException("Cannot read first element (count) from tuple: " + tuple);
        return v;
    }

    private String getElement1Name(Object tuple) {
        // Second element object may have getName()
        Object second = tryInvokeObject(tuple, "getElement1");
        if (second == null) second = tryInvokeObject(tuple, "getValue1");
        if (second == null) second = tryInvokeObject(tuple, "_2");
        if (second == null) throw new IllegalStateException("Cannot read second element (coin) from tuple: " + tuple);

        String name = tryInvokeString(second, "getName");
        if (name == null) name = tryInvokeString(second, "name"); // fallback for enums
        if (name == null) throw new IllegalStateException("Coin object has no getName()/name(): " + second);
        return name.toLowerCase();
    }

    private Integer tryInvokeInt(Object target, String method) {
        Object o = tryInvokeObject(target, method);
        return (o instanceof Number) ? ((Number) o).intValue() : null;
    }

    private String tryInvokeString(Object target, String method) {
        Object o = tryInvokeObject(target, method);
        return (o instanceof String) ? (String) o : null;
    }

    private Object tryInvokeObject(Object target, String methodName) {
        try {
            Method m = target.getClass().getMethod(methodName);
            return m.invoke(target);
        } catch (Exception ignored) {
            return null;
        }
    }
}