package rest_first_data_driven;

// ✅ المكتبات اللي هنستخدمها
import io.restassured.RestAssured;                      // علشان نستخدم RestAssured
import io.qameta.allure.Description;                   // علشان نضيف وصف لكل تيست في Allure
import io.qameta.allure.Step;                          // علشان نسجل خطوات التيست
import org.testng.annotations.DataProvider;             // علشان نستخدم DataProvider
import org.testng.annotations.Test;                     // علشان نستخدم TestNG test annotation
import java.io.IOException;                             // علشان نقدر نرمي Exception لو حصل خطأ في قراءة الملف
import static io.restassured.RestAssured.*;             // علشان نقدر نستخدم given() و when() و then() مباشرة
import static org.hamcrest.Matchers.*;                  // علشان نقدر نستخدم equalTo وغيرها من matchers

public class RestDataDriven {

    // ✳️ دى الميثود اللى بتقرأ البيانات من الإكسيل وبتوفرها لأي تيست محتاجها
    @DataProvider(name = "excelDataofcustomer")
    public Object[][] getDataFromExcel() throws IOException {
        String filePath = "/home/mohamed-elkholy/Music/ra_data2.xlsx";
        String sheetName = "Sheet1";
        return ReadDataExel.getExelData(filePath, sheetName);
    }

    // ✳️ دى التيست نفسها، بتستخدم البيانات اللى راجعة من DataProvider فوق
    @Test(dataProvider = "excelDataofcustomer")
    @Description("Data-driven test for validating customer info from bank API")
    public void dataDrivenTestCase(
            String id,
            String firstName,
            String lastName,
            String address,
            String city,
            String state,
            String zipCode,
            String phone,
            String ssn
    ) {
        testStep_log("Testing Customer ID: " + id);
        testStep_log("Expected First Name: " + firstName);
        testStep_log("Expected Last Name: " + lastName);

        io.restassured.response.Response response =
                given()
                        .baseUri("https://parabank.parasoft.com")
                        .when()
                        .get("/parabank/services/bank/customers/" + id)
                        .then()
                        .log().all() // هيسجل كل الطلب والاستجابة في التقرير
                        .extract()
                        .response();

        if (response.asString().contains("Could not find customer")) {
            testStep_log("⚠️ Customer ID not found: " + id);
            return; // skip this test
        }

        response.then()
                .statusCode(200)
                .body("customer.firstName", equalTo(firstName))
                .body("customer.lastName", equalTo(lastName));
    }

    // هذة خطوة مساعدة لتسجيل خطوات في Allure
    @Step("{message}")
    public void testStep_log(String message) {
        System.out.println(message);
    }
}
