public abstract class User {
    private String name;
    public String UniName;
    private int UserId;
    Semester Semester;

    public User(String name, int userId,String UniName,Semester semester) {
        this.name = name;


        this.UserId = userId;


        this.UniName = UniName;
        this.Semester = semester;
    }

    public String getName() {
        return name;
    }




}
