public class JobApplication {

    int id;
    String companyName;
    String jobRole;
    String location;
    String status;

    public JobApplication(int id, String companyName,
                        String jobRole, String location,
                        String status) {

        this.id = id;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.location = location;
        this.status = status;
    }

    public void display() {

        System.out.println("Job ID: " + id);
        System.out.println("Company: " + companyName);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);
    }
}