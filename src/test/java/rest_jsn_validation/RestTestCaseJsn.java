package rest_jsn_validation;

import io.restassured.RestAssured;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RestTestCaseJsn {

    // Smoke Test
    @Test
    public void validate_response_body() {
        get("https://reqres.in/api/users?page=2")
                .then()
                .assertThat()
                .statusCode(200)
                .body("page", equalTo(2))
                .body("data.size()", equalTo(6));
    }

    // Positive testcase to validate email of first user
    @Test
    public void validate_first_user_email() {
        get("https://reqres.in/api/users?page=2")
                .then()
                .assertThat()
                .statusCode(200)
                .body("data[0].email", equalTo("michael.lawson@reqres.in"))
                .body("data[0].first_name", equalTo("Michael"))
                .body("data[0].last_name", equalTo("Lawson"))
                .body("data[0].avatar", equalTo("https://reqres.in/img/faces/7-image.jpg"));
    }

    // Negative testcase
    @Test
    public void validate_non_existent_user() {
        String response = get("https://reqres.in/api/users/23")
                .then()
                .assertThat()
                .statusCode(404)
                .extract()
                .asString();

        System.out.println("Response for non-existent user: " + response);
    }

    // Data-driven test
    @Test(dataProvider = "userDataProvider")
    public void validate_user_data(int userId, String expectedEmail, String expectedFirstName, String expectedLastName) {
        get("https://reqres.in/api/users/" + userId)
                .then()
                .assertThat()
                .statusCode(200)
                .body("data.email", equalTo(expectedEmail))
                .body("data.first_name", equalTo(expectedFirstName))
                .body("data.last_name", equalTo(expectedLastName));
    }

    // DataProvider
    @DataProvider
    public Object[][] userDataProvider() throws IOException {
        read_data rd = new read_data();  // لازم يكون عندك class اسمه read_data
        return rd.read_data();           // لازم ترجع Object[][]
    }

}
