package models;


public class Country {
    private Integer countryId;
    private String name;
    private String flag;
    private Integer countryCode;
    
    public Country(Integer countryId) {
        this.countryId = countryId;
    }

    public Integer getCountryId() {
        return countryId;
    }
    public void setCountryId(Integer countryId) {
        this.countryId = countryId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getFlag() {
        return flag;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }
    public Integer getCountryCode() {
        return countryCode;
    }
    public void setCountryCode(Integer countryCode) {
        this.countryCode = countryCode;
    }
}
