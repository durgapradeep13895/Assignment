package stepDefinitions;

import businesslayer.CPJacketsBL;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CPJackets {
	private CPJacketsBL cpJacketsBL;

    public CPJackets() {
    	cpJacketsBL = new CPJacketsBL();
    }
    
	@Given("User launches CP application")
	public void user_launches_cp_application() {
		cpJacketsBL.launchApplication();
	}

	@When("User navigates to Shop men")
	public void user_navigates_to_shop_men() {
		cpJacketsBL.clickonShopMenu();
	}
	
	@When("User Close the popup")
	public void user_close_the_popup() {
		cpJacketsBL.closeThePopUp();
	}

	@When("User selects Mens category")
	public void user_selects_mens_category() {
		cpJacketsBL.selectMensMenu();
	}

	@When("user selects jackets radio button")
	public void user_selects_jackets_radio_button() {
		cpJacketsBL.selectJacketsRadioButton();
	}


	@When("User retrieves all Jackets titles and prices from all paginated pages")
	public void user_retrieves_all_jackets_titles_and_prices_from_all_paginated_pages() {
		cpJacketsBL.storeNamesandJacketPrices();
	}

	@Then("Jacket information should be written into a text file")
	public void jacket_information_should_be_written_into_a_text_file() {
	    
	}

	@Then("Generated text file should be attached to execution report")
	public void generated_text_file_should_be_attached_to_execution_report() {
	    
	}

}