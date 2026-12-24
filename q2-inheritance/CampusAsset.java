/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 2: Inheritance (CampusAsset)
 */
public class CampusAsset {
    protected final String assetTag;
    protected final String location;
    protected boolean operational;

    public CampusAsset(String assetTag, String location, boolean operational) {
        this.assetTag = assetTag;
        this.location = location;
        this.operational = operational;
    }

    public String getAssetTag() {
        return assetTag;
    }

    public String getLocation() {
        return location;
    }

    public boolean isOperational() {
        return operational;
    }

    public void setOperational(boolean operational) {
        this.operational = operational;
    }

    public String getSummary() {
        return String.format("[%s] %s (%s)", assetTag, location, operational ? "Operational" : "Out of Service");
    }
}