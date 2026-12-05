public class Complaint{

    int citizenId;

    String type;
    String description;
    String location;
    String priority;


    public Complaint(
            int citizenId,
            String type,
            String description,
            String location,
            String priority
    ){

        this.citizenId=citizenId;
        this.type=type;
        this.description=description;
        this.location=location;
        this.priority=priority;

    }

}