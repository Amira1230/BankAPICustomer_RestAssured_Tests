package restdemo.tests;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class CustomerTest {

    @Test
    public void validate_response_body() {

        given()
                .baseUri("https://parabank.parasoft.com")
                .when()
                .get("/parabank/services/bank/customers/12212/")
                .then()
                .assertThat()
                .statusCode(200)
                .body("customer.id", equalTo("12212"))
                .body("customer.firstName", equalTo("John"))
                .body("customer.lastName", equalTo("Smith"))
                .body("customer.address.street",equalTo("1431 Main St"))
                .body("customer.address.city",equalTo("Beverly Hills"))
                .body("customer.address.state",equalTo("CA"))
                .body("customer.address.zipCode",equalTo("90210"))
                .body("customer.phoneNumber",equalTo("310-447-4121"))
                .body("customer.ssn",equalTo("622-11-9999"));
        //how to make data driven with rest assured

    }
}
