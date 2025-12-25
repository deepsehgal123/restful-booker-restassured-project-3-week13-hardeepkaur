package com.restful.booker.steps;

import com.restful.booker.testbase.TestBase;

public class CucumberRunner {

    @RunWith(CucumberWithSerenity.class)
    @CucumberOptions(
            features = "src/test/resources/feature/",
            tags = "@sanity"
    )
    public class CucumberRunner extends TestBase {

    }
}
