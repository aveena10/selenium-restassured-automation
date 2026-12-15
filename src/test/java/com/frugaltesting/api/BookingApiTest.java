package com.frugaltesting.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class BookingApiTest {

    static String token;
    static int bookingId;

    static final String BOOKING_JSON = """
            {"firstname":"Aveena","lastname":"Gowd","totalprice":500,
             "depositpaid":true,
             "bookingdates":{"checkin":"2026-12-10","checkout":"2026-12-15"},
             "additionalneeds":"Breakfast"}""";

    static final String UPDATED_JSON = """
            {"firstname":"Updated","lastname":"Gowd","totalprice":700,
             "depositpaid":false,
             "bookingdates":{"checkin":"2026-12-11","checkout":"2026-12-16"},
             "additionalneeds":"Lunch"}""";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }

    // ---------- (a) Happy path chain ----------

    @Test
    public void getAuthToken() {
        Response r = given().header("Content-Type", "application/json")
                .body("{\"username\":\"admin\",\"password\":\"password123\"}")
                .post("/auth");
        Assert.assertEquals(r.getStatusCode(), 200);
        token = r.jsonPath().getString("token");
        Assert.assertNotNull(token);
    }

    @Test(dependsOnMethods = "getAuthToken")
    public void createBooking() {
        Response r = given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(BOOKING_JSON).post("/booking");
        Assert.assertEquals(r.getStatusCode(), 200);
        bookingId = r.jsonPath().getInt("bookingid");
        Assert.assertEquals(r.jsonPath().getString("booking.firstname"), "Aveena");
    }

    @Test(dependsOnMethods = "createBooking")
    public void getBooking() {
        Response r = given().header("Accept", "application/json")
                .get("/booking/" + bookingId);
        Assert.assertEquals(r.getStatusCode(), 200);
        Assert.assertEquals(r.jsonPath().getString("lastname"), "Gowd");
        Assert.assertEquals(r.jsonPath().getInt("totalprice"), 500);
    }

    @Test(dependsOnMethods = "getBooking")
    public void updateBooking() {
        Response r = given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(UPDATED_JSON).put("/booking/" + bookingId);
        Assert.assertEquals(r.getStatusCode(), 200);
        Assert.assertEquals(r.jsonPath().getString("firstname"), "Updated");
        Assert.assertEquals(r.jsonPath().getInt("totalprice"), 700);
    }

    // ---------- (b)(i) Update without token ----------

    @Test(dependsOnMethods = "updateBooking")
    public void updateWithoutToken() {
        Response r = given().header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(UPDATED_JSON).put("/booking/" + bookingId);
        Assert.assertEquals(r.getStatusCode(), 403);
    }

    @Test(dependsOnMethods = "updateWithoutToken")
    public void deleteBooking() {
        Response r = given().header("Cookie", "token=" + token)
                .delete("/booking/" + bookingId);
        Assert.assertEquals(r.getStatusCode(), 201);
    }

    // ---------- (b)(iii) Fetch deleted booking ----------

    @Test(dependsOnMethods = "deleteBooking")
    public void getDeletedBooking() {
        Response r = given().get("/booking/" + bookingId);
        Assert.assertEquals(r.getStatusCode(), 404);
    }

    // ---------- (b)(ii) Non-existent id ----------

    @Test
    public void getNonExistentBooking() {
        Response r = given().get("/booking/99999999");
        Assert.assertEquals(r.getStatusCode(), 404);
    }
}