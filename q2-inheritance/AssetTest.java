/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 2: Inheritance (AssetTest)
 */
public class AssetTest {
    public static void main(String[] args) {
        CampusAsset genericAsset = new CampusAsset("UG-GEN-01", "Balme Library", true);
        LabComputer pc = new LabComputer("UG-CS-12", "DCIT Lab 2", true, "Core i7", 16);
        Projector proj = new Projector("UG-PJ-04", "Lecture Hall B", false, 4200);

        CampusAsset[] assets = { genericAsset, pc, proj };
        for (CampusAsset asset : assets) {
            System.out.println(asset.getSummary());
        }
    }
}