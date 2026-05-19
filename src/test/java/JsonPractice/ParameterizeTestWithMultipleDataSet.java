package JsonPractice;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ParameterizeTestWithMultipleDataSet {

    @Test(dataProvider = "addBooks")
    public void addBook(String isbn, String aisle){
        //Parameterize the API tests with multiple data sets - 1 payload with 10 different data
        RestAssured.baseURI = "http://216.10.245.166";
        String getResponse = given()
                .log().all()
                .header("Content-Type","application/json")
                .body(payload.addBookBody(isbn,aisle))       //To handle the data from test case through data provider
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
        System.out.println("Book Added Successfully");

        given()
                .log().all()
                .header("Content-Type","application/json")
                .body(payload.deleteBook(id))
        .when()
                .delete("/Library/DeleteBook.php")
        .then()
                .assertThat().statusCode(200)
                .body("msg",equalTo("book is successfully deleted"));
        System.out.println("Book Deleted Successfully");

    }

    @DataProvider(name = "addBooks")
    public Object[][] bookAddGetData(){
        return new Object[][]{
                {"wrewb","2345"},
                {"gwrth","2257"},
                {"hsdfg","26768"}};
    }
}
