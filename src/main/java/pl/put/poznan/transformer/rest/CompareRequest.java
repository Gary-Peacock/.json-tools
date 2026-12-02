package pl.put.poznan.transformer.rest;

public class CompareRequest {
    private String firstJson;
    private String secondJson;

    public String getFirstJson(){
        return firstJson;
    }

    public void setFirstJson(String firstJson){
        this.firstJson = firstJson;
    }

    public String getSecondJson(){
        return secondJson;
    }

    public void setSecondJson(String secondJson){
        this.secondJson = secondJson;
    }
}
