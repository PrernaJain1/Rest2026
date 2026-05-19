package com.restassured.practice;

import files.payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumValidation {

    @Test
    public void sum(){
        JsonPath js = new JsonPath(payload.complexJsonResponse());
        int courses = js.getInt("courses.size()");
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");

        //6. Verify if Sum of all Course prices matches with Purchase Amount
        int totalAmount =0;
        for(int i=0;i<courses;i++){
            int prices = js.getInt("courses["+i+"].price");
            int copies = js.getInt("courses["+i+"].copies");
            totalAmount = totalAmount+prices*copies;
        }
        System.out.println("Total amount : "+ totalAmount);
        Assert.assertEquals(purchaseAmount,totalAmount);
    }
}
