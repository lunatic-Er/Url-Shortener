package com.lunatic.er.url.shortner.intf;

public interface ShortUrlIntf {

    public String generateShortUrl(String longUrl) throws Exception;
    public String getLongUrl(String shorturl);
}
