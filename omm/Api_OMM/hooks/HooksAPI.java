package Api_OMM.hooks;

import config_Requirements.InstuLearnConfigLoader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import utilities.InstuLearnAPI_Utilities.InstuLearnAuthentication;

public class HooksAPI {
    public static RequestSpecification spec;
    static InstuLearnConfigLoader instuLearnConfigLoader = new InstuLearnConfigLoader();

    public static void setUpApi(String userType) {
        String token;
        if (userType.equals("provider")) {
            token = InstuLearnAuthentication.generateToken();
        } else {
            token = InstuLearnConfigLoader.getApiConfig("invalidApiKey");
        }

        spec = new RequestSpecBuilder()
                .setBaseUri(InstuLearnConfigLoader.getApiConfig("base_url"))
                .addHeader("Accept", "application/json")
                .addHeader("token", token)
                .build();
    }
}

