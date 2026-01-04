public class Person implements Payable, Comparable<Person>{
   private static int nextId = 1;
   private int id;
   private String name;
   private String surname;


   public Person(){
    this.id = nextId ++;
   }
   public Person(String name, String surname){
    this();
    this.name = name; 
    this.surname = surname;
   }


   public int getId(){
    return this.id;
   }
   public String getName(){
    return this.name;
   }
   public void setName(String name){
    this.name = name;
   }
   public String getSurname(){
    return this.surname;
   }
   public void setSurName(String Surname){
    this.surname = Surname;
   }


   @Override
   public String toString(){
    return this.getId() + ". " + this.getName() + " " + this.getSurname();
   }


   
   public String getPosition(){
    return "Student";
   }


   
    public double getPaymentAmount() {
        return 0.0; 
    }


    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
} 