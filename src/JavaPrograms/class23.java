package JavaPrograms;
// Private access modifiers 

class Data {
    // private variable
    private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}

public class class23 {
    public static void main(String[] main){

        // create an object of Data
        Data d = new Data();

        // access private variable and field from another class
        d.setName("Bangalore");
    }
}