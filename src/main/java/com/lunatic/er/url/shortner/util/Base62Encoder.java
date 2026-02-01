package com.lunatic.er.url.shortner.util;

public class Base62Encoder {

    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String encode(long id) {
        StringBuilder response = new StringBuilder();
        while (id > 0){
            int rem = (int) (id % 62);
            char c = BASE62.charAt((rem));
            response.append(c);
            id = id / 62;
        }
        return response.reverse().toString();
    }

    public static long decode(String shortUrl) {
        long response = 0L;
        for(int i = 0; i < shortUrl.length() - 1; i++){
            char c = shortUrl.charAt(i);
            int index = BASE62.indexOf(c);
            response = response * 62 + index;
        }
        return response;
    }
}
