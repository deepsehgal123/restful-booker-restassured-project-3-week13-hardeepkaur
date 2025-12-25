package com.restful.booker.testsuite;

import com.restful.booker.bookingifo.BookingSteps;
import com.restful.booker.testbase.TestBase;
import com.restful.booker.utils.TestUtils;
import junit.framework.Assert;


    @RunWith(SerenityRunner.class)
    public class PostBooking extends TestBase {

        static String firstname = TestUtils.getRandomValue() + "TestUser";
        static String lastname = TestUtils.getRandomValue() + "TestUser";
        static int totalprice = Integer.parseInt(TestUtils.getRandomValue());
        static boolean depositpaid = true;
        static String additionalneeds = "No needs";
        static int bookingID;
        static String authToken;

        @Steps
        BookingSteps steps;

//    @Test
//    public void test001() {
//        Response response = steps.authToken();
//        authToken = response.jsonPath().getString("token");
//    }

        @Test
        public void test001() {
            ValidatableResponse response = steps.createBooking(firstname, lastname, totalprice, depositpaid, additionalneeds);
            response.log().all().statusCode(200);

        }

        @Test
        public void test002() {
            Response response = steps.getBookingByFirstName(firstname);
            bookingID = response.jsonPath().getInt("[0].bookingid");
        }

        @Test
        public void test003() {
            Response response = steps.getBookingByID(bookingID);
            Assert.assertEquals(firstname, response.jsonPath().getString("firstname"));
        }

        @Test
        public void test004() {
            firstname = "Update" + firstname;
            steps.updateBooking(bookingID, firstname, lastname, totalprice, depositpaid, additionalneeds);
            Response response = steps.getBookingByFirstName(firstname);
            bookingID = response.jsonPath().getInt("[0].bookingid");
        }

        @Test
        public void test005(){
            steps.deleteBooking(bookingID).statusCode(204);
            Response response = steps.getBookingByID(bookingID);
            response.then().log().all().statusCode(404);
        }
    }

