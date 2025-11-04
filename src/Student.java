public class Student {
    private String id;
    private String fullname;
    private String email;

    public Student(String id, String fullname, String email) {
        this.id = id;
        this.fullname = fullname;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getFullname() {
        return fullname;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("Student[ID=%s, Name=%s, Email=%s]", id, fullname, email);
    }
}
