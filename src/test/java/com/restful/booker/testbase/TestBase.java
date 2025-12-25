package com.restful.booker.testbase;

import com.restful.booker.constants.Path;



    /**
     * Created by Jay
     */
    public class TestBase {

   @BeforeClass
        public static void setUp() {
            RestAssured.baseURI="https://restful-booker.herokuapp.com";
            RestAssured.basePath= Path.BOOKING;
        }
    }

