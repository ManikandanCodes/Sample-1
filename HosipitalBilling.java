class Patient{
    private String name;
    private int age;
    private String inTime;
    private String outTime;
    private String disease;
    private String doctorName;

    public Patient(String name,int age,String inTime,String outTime,String disease,String doctorName){
        this.name = name;
        this.age= age;
        this.inTime = inTime;
        this.outTime = outTime;
        this.disease = disease;
        this.doctorName = doctorName;

    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String GetInTime(){
        return inTime;
    }

    public String GetOutTime(){
        return outTime;
    }

    public String getDisease(){
        return disease;
    }

    public String getDoctorName(){
        return doctorName;
    }
}

class Billing extends Patient{
    private int billAmount;

    public Billing(String name,int age,String inTime,String outTime,int billAmount,String disease,String doctorName){
        super(name,age,inTime,outTime,disease,doctorName);
        this.billAmount = billAmount;
    }
        public int getBillAmount(){
            return billAmount;
        }

        public void setBillAmount(int billAmount){
            this.billAmount = billAmount;
        }
    public void printBill(){
        System.out.println("---------Patient Billing Details-----------------");
        System.out.println("Name: "+getName());
        System.out.println("Age: "+getAge());
        System.out.println("In Time: "+GetInTime());
        System.out.println("Out Time: "+GetOutTime());
        System.out.println("Disease: "+getDisease());
        System.out.println("Doctor Name: "+getDoctorName());
        System.out.println("Bill Amount Rs."+getBillAmount());
    }
}


public class HosipitalBilling{
    public static void main(String [] args){
            Billing bill = new Billing("Arun",45,"10.00 AM","04.00 PM",4500,"Fever","Dr.Suresh");
            bill.printBill();

    }
}