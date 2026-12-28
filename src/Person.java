public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person(){
        id = idGenerator++;
        name = "Unknown";
        age = 0;
    }

    public Person(String name, int age){
        this();
        setName(name);
        setAge(age);
    }

    public void setName(String name) {
        if (name != null || name != ""){
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (0 <= age || age <= 120) {
            this.age = age;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    @Override
    public String toString(){
        return "Name: " + name + ", Age: " + age;
    }
}
