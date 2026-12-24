/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 2: Inheritance (Projector)
 */
public class Projector extends CampusAsset {
    private final int lumens;

    public Projector(String assetTag, String location, boolean operational, int lumens) {
        super(assetTag, location, operational);
        this.lumens = lumens;
    }

    @Override
    public String getSummary() {
        return super.getSummary() + String.format(" - Projector (%d lumens)", lumens);
    }
}