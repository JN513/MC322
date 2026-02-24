
class Person {
    private String name;
    private String occupation;

    public Person(String name, String occupation) {
        this.name = name;
        this.occupation = occupation;
    }

    public String introduce() {
        return "Hello, my name is " + name + ".";
    }

    public String describeJob() {
        return "I work as a(n) " + occupation + ".";
    }
}

class ComputerProgrammer extends Person {
    public ComputerProgrammer(String name) {
        super(name, "Computer Programmer");
    }

    public String describeJob() {
        return "I work as a(n) Computer Programmer,  I'm learning OPP and Java!";
    }
}

class WebDeveloper extends ComputerProgrammer {
    public WebDeveloper(String name) {
        super(name);
    }

    public String describeWebsite() {
        return "My professional website is made from HTML, CSS, JavaScript and Java!";
    }
}

public class App {
    public static void main(String[] args) throws Exception {
        Person p1 = new Person("Alice", "Engineer");
        System.out.println(p1.introduce());
        System.out.println(p1.describeJob());
        System.out.println();

        ComputerProgrammer p2 = new ComputerProgrammer("Bruno");
        System.out.println(p2.introduce());
        System.out.println(p2.describeJob());
        System.out.println();

        WebDeveloper p3 = new WebDeveloper("Carla");
        System.out.println(p3.introduce());
        System.out.println(p3.describeJob());
        System.out.println(p3.describeWebsite());
        System.out.println();

        System.out.println(p2 instanceof Person ? "Bruno is a ComputerProgrammer and a Person!" : "Bruno is a ComputerProgrammer but not a Person, ComputerProgrammer should extend Person");
        System.out.println(p3 instanceof ComputerProgrammer ? "Carla is a WebDeveloper and a ComputerProgrammer!" : "Carla is a WebDeveloper but not a ComputerProgrammer, WebDeveloper should extend ComputerProgrammer");
    }
}
