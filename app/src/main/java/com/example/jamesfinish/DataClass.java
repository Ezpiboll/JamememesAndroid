package com.example.jamesfinish;

public class DataClass {
    private String dataTitle;
    private String dataDesc;
    private String dataLang;

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    private String key;

    public DataClass(String dataTitle, String dataDesc, String dataLang) {
        this.dataTitle = dataTitle;
        this.dataDesc = dataDesc;
        this.dataLang = dataLang;
    }

    public String getDataTitle() { return dataTitle; }
    public String getDataDesc() { return dataDesc; }
    public String getDataLang() { return dataLang; }

    public void setTitle(String title) { this.dataTitle = dataTitle; }
    public void setDesc(String desc) { this.dataDesc = dataDesc; }
    public void setLang(String lang) { this.dataLang = dataLang; }




    public  DataClass(){

    }
}



