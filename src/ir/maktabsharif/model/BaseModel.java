package ir.maktabsharif.model;

public class BaseModel <ID extends Number>{
    private ID id;

    public ID getId() {
        return id;
    }

    public void setId(ID id) {
        this.id = id;
    }
}
