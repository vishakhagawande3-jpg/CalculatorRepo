package stepDef;

import DriverSetup.DriverFactory;
import POM.Calculatorpage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefCalculator {

    private Calculatorpage calculatorpage;

    @Given("I open the calculator application URL")
    public void openapplication()

    {
        calculatorpage = new Calculatorpage(DriverFactory.getDriver());
    }


    @Then("I Verify the calculator display screen is visible")
    public void calculatordisplay() {
        calculatorpage.verifypage();
    }

    @When("I click the addition button")
    public void clickaddbtn()
    {
        calculatorpage.clickAdd();
    }

    @When("I click the subtraction button")
    public void clicksubtractbtn()
    {
        calculatorpage.clickSubtract();
    }

    @When("I click the multiplication button")
    public void clickmultiplybtn()
    {
        calculatorpage.clickMultiply();
    }

    @When("I click the division button")
    public void clickdivisionbtn()
    {
        calculatorpage.clickDivide();
    }

    @Then("I Verify number buttons from 0 to 9 are displayed")
    public void verfiydigit() {
        calculatorpage.enterNumber(DriverFactory.getDriver(), "0123456789");
    }
    @When("I click the equals button")
    public void verifyequalbtn()
    {
        calculatorpage.clickEquals();
    }

    @Then("I Verify clear and equals buttons are available")
    public void verifyclearbutton()
    {
        org.testng.Assert.assertTrue(calculatorpage.getClearButton().isDisplayed(), "Clear button is not displayed");
        org.testng.Assert.assertTrue(calculatorpage.getEqualsButton().isDisplayed(), "Equals button is not displayed");
    }

    @When("I click the clear button")
    public void verifyclearbtn()
    {
        calculatorpage.clickClear();
    }

    @Then("I Verify addition, subtraction, multiplication, and division buttons are displayed")
    public void verifyoperationbtn()
    {
        calculatorpage.verifyOperationButtonDisplay();
    }

    @When("I Enter the number {string}")
    public void enterNumber(String number)
    {
        calculatorpage.enterDisplayValue(number);
    }


    @Then("I Verify the displayed result is {string}")
    public void result(String expected) {
        String actual = calculatorpage.result();
        org.testng.Assert.assertEquals(actual, expected);
    }


    @Then("I Verify an error is displayed")
    public void errorresult()
    {
        String actual = calculatorpage.result();
        org.testng.Assert.assertTrue(
            actual != null && !actual.isEmpty() && !actual.matches("-?\\d+(\\.\\d+)?"),
            "Expected an error message for divide by zero, but got: " + actual
        );
    }

    @Then("I Verify the display is cleared")
    public void verifycleardisplaybutton()
    {
        String actual = calculatorpage.result();
        org.testng.Assert.assertEquals(actual, "", "Expected display to be empty after clear, but got: " + actual);
    }

    @When("I click the multiplication button and enter {string}")
    public void clickMultiplyAndEnter(String number) {
        calculatorpage.clickMultiply();
        calculatorpage.enterDisplayValue(number);
    }

    @When("I click the addition button and enter {string}")
    public void clickAddAndEnter(String number) {
        calculatorpage.clickAdd();
        calculatorpage.enterDisplayValue(number);
    }

}