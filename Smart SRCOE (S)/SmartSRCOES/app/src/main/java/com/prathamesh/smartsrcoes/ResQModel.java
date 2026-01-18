package com.prathamesh.smartsrcoes;

public class ResQModel {

    String name;
    String description;
    String date;
    String time;
    String uid;
    String location;
    String ImgURL;

    public String getDisasterType() {
        return disasterType;
    }

    public void setDisasterType(String disasterType) {
        this.disasterType = disasterType;
    }

    String disasterType;

    public String getLocation() {
        return location;
    }


    public String getImgURL() {
        return ImgURL;
    }








    public ResQModel() {
    }

    public ResQModel(String name, String description, String date, String time, String uid ,String location,String Img_url, String disasterType) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.time = time;
        this.uid=uid;
        this.location=location;
        this.ImgURL=Img_url;
        this.disasterType=disasterType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

}
