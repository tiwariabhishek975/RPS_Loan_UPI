package com.Leadservices.API.utility;

import java.util.Base64;

public class Base64Util {
    public static String decode(String base64Data) {
        return new String(Base64.getDecoder().decode(base64Data));
    }

}
