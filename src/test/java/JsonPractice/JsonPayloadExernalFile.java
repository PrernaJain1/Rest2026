package JsonPractice;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class JsonPayloadExernalFile {
    //Feed json payload from using excel from using hashmap - get data from external excel file
    //POJO classes

    public static void main(String[] args) throws IOException {
        //How to send static json files(payload) directly into post method of rest assured - payload from external file.

        //Convert content of file to string
        //There is a method to read content of file and convert into Byte -> convert byte data to string


        //add the place (POST) -> get id from response
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String responsePost = given()
                .log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type","application/json")
                .body(new String(Files.readAllBytes(Paths.get("C:\\Users\\91914\\Desktop\\Data\\Automation Interview\\API Rest assured\\RestAssured.txt"))))   //Get data from excel file
        .when()
                .post("/maps/api/place/add/json")
        .then()
                .log().all()
                .assertThat().statusCode(200)
                .body("scope",equalTo("APP"))
                .header("Server",equalTo("Apache/2.4.52 (Ubuntu)"))
                .extract().response().asString();

        System.out.println("Response POST !!!" + responsePost);

        //Parse the json to get the values
        JsonPath js = new JsonPath(responsePost);
        String place_Id = js.getString("place_id");
        System.out.println("Place id : "+place_Id);
        System.out.println("Successfully added the place");
    }

}
