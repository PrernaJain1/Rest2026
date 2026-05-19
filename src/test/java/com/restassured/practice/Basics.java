package com.restassured.practice;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class Basics {
    public static void main(String[] args){
        //Validate if add api is working as expected
        //Given - all input parameters
        //When - submit the  API -> resource and http method
        //Then - response validation

        //add the place (POST) -> get id from response
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String responsePost = given()
                .log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type","application/json")
                .body(payload.getData())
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

        //Update the address in PUT api and use the id from POST API response
        String newAddress = "Hello World";

        String responsePut = given()
                .log().all()
                .queryParam("key","qaclick123")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "\"place_id\":\""+ place_Id + "\",\n" +
                        "\"address\":\""+newAddress+"\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}\n")
        .when()
                .put("/maps/api/place/update/json")
        .then()
                .log().all()
                .assertThat().statusCode(200)
                .body("msg",equalTo("Address successfully updated"))
                .header("Content-Length",equalTo("38"))
                .extract().response().asString();

        System.out.println("Response PUT : " + responsePut);

        //check the address is updated through get Api and the id retrieved in POST API response
        String getResponse = given()
                .log().all()
                .queryParam("key","qaclick123")
                .queryParam("place_id",place_Id)
        .when()
                .get("/maps/api/place/get/json")
        .then()
                .assertThat().statusCode(200)
                .body("accuracy",equalTo("50"))
                .header("Connection", equalTo("Keep-Alive"))
                .extract().response().asString();

        System.out.println("Get response : " + getResponse);

        JsonPath js1 = new JsonPath(getResponse);
        String updatedAddress = js1.getString("address");

        System.out.println("Updated Address!! "+ updatedAddress);

        Assert.assertEquals(updatedAddress, newAddress);

        //To parse complex json use Json Editor online

    }

}
