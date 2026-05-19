package com.restassured.practice;

import files.payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

public class ComplexJsonParse {

    //To mock the API
    //When we don't have any API that give the response

    public static void main(String[] args){
        JsonPath js = new JsonPath(payload.complexJsonResponse());
        System.out.println("Mocked Response !! " + js.prettyPrint());

        //1. Print No of courses returned by API
        int courses = js.getInt("courses.size()");
        System.out.println("Number of courses : " + courses);

        //2. Print Purchase Amount
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase amount : " + purchaseAmount );

        //3. Print Title of the first course
        String firstCourseTitle = js.getString("courses[0].title");
        System.out.println("First Course Title : "+ firstCourseTitle);

        //4. Print All course titles and their respective Prices
        for(int j=0; j<courses; j++){
            String titles = js.getString("courses["+j+"].title");
            String prices = js.getString("courses["+j+"].price");
            System.out.println("Title : "+ titles);
            System.out.println("Price : "+ prices);


        }

        //5. Print no of copies sold by RPA Course
        //First Method - Direct
        String rpaCopies = js.getString("courses[2].copies");
        System.out.println("Copies sold by RPA : "+ rpaCopies);

        //Second Method - Through loop
        for(int i=0;i<courses;i++){
            String titles = js.getString("courses["+i+"].title");
            if(titles.equals("RPA")){
                String copy = js.getString("courses["+i+"].copies");
                System.out.println("Copies sold : "+ copy);
                break;
            }
        }

    }
}
