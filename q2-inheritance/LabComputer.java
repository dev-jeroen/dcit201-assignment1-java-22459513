/*
 * Name: Jeroen Nii Atchere Cobblah
 * Student ID: 22459513
 * Question 2: Inheritance (LabComputer)
 */
public class LabComputer extends CampusAsset {
    private final String cpuSpec;
    private final int ramGb;

    public LabComputer(String assetTag, String location, boolean operational, String cpuSpec, int ramGb) {
        super(assetTag, location, operational);
        this.cpuSpec = cpuSpec;
        this.ramGb = ramGb;
    }

    @Override
    public String getSummary() {
        return super.getSummary() + String.format(" - LabComputer (%s, %dGB RAM)", cpuSpec, ramGb);
    }
}