package com.ogp.datasetcache.model;

public class DataPayload {

    public String op;
    public String key;
    public String value;

    public DataPayload() {}

    public DataPayload(String op, String key, String value) {
        this.op = op;
        this.key = key;
        this.value = value;
    }
}
