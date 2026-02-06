public class seats {
    private String name;
    private int age;
    private String gender;
    private int seatno;

    public seats(String name, int age, String gender, int seatno) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.seatno = seatno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    
    public int getseatno(){
        return seatno;
    }

    
}
