package com.example.listycity;

/**
 * This class represents a City object.
 * It stores the name of the city and the province it belongs to.
 */
public class City implements Comparable<City> {

    private String name;
    private String province;

    /**
     * Constructor used to create a new City.
     * @param name Name of the city
     * @param province Province of the city
     */
    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     * @return city name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the province of the city.
     * @return province
     */
    public String getProvince() {
        return province;
    }

    /**
     * Updates the name of the city.
     * @param name new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the province of the city.
     * @param province new province
     */
    public void setProvince(String province) {
        this.province = province;
    }

    /**
     * Used to compare cities alphabetically.
     */
    @Override
    public int compareTo(City city) {
        return this.name.compareTo(city.getName());
    }

    /**
     * Two City objects are considered equal if they have the same name and province.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (getClass() != obj.getClass()) return false;

        City other = (City) obj;

        if (name == null) {
            if (other.name != null) return false;
        } else if (!name.equals(other.name)) return false;

        if (province == null) {
            return other.province == null;
        } else {
            return province.equals(other.province);
        }
    }

    /**
     * Hash code consistent with equals().
     */
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + (name == null ? 0 : name.hashCode());
        result = 31 * result + (province == null ? 0 : province.hashCode());
        return result;
    }

}