package JsonPractice;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DynamicJsonPayload {

    @Test
    public void addBook(){
        //Dynamically build the json payload with external data inputs
        RestAssured.baseURI = "http://216.10.245.166";
        String getResponse = given()
                .log().all()
                .header("Content-Type","application/json")
                .body(payload.addBookBody("beufhgh","2207"))       //To handle the data from test case
        .when()
                .post("/Library/Addbook.php")
        .then()
                .assertThat().statusCode(200)
                .header("Server", "Apache")
                .body("Msg",equalTo("successfully added"))
                .extract().response().asString();

        JsonPath js = new JsonPath(getResponse);
        String id = js.get("ID");

        System.out.println("ID is : "+ id);
    }
}
