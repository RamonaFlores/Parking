package org.example.model;

public class Driver {
    String uid;
    String name;
    String occupation;
    IDType idType;
    String id;
    boolean active;
    public Driver() {

    }
    public Driver(String uid, String name, String occupation, IDType idType, String id) {
        this.uid = uid;
        this.name = name;
        this.occupation = occupation;
        this.idType = idType;
        this.id = id;
        this.active = true;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public IDType getIdType() {
        return idType;
    }

    public void setIdType(IDType idType) {
        this.idType = idType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Driver) {
            Driver driver = (Driver) obj;
            return this.uid.equals(driver.uid);
        }else  {
            return false;
        }
    }
}
