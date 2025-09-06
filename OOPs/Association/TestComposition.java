package Association;

class College{
  private String collName;
  private int estYear;
  private final Department dept;

  public College(String collName,int estYear,String deptName,String hodName ){
      this.collName=collName;
      this.estYear=estYear;
      dept=new Department(hodName, hodName);
      

  }

  private class Department{
    private String deptName;
    private String hodName;

    public Department(String deptName,String hodName){
      this.deptName=deptName;
      this.hodName=hodName;
    }

    public String toString(){
      return "Department Name: "+this.deptName+ " , Hod name: "+this.hodName;
    }

  
  }

  public void showDetails(){
    System.out.println("college name: "+this.collName+",Establishment Year: "+this.estYear);
    System.out.println("department detail : "+dept);
  }
}
public class TestComposition {
  public static void main(String[] args) {
    College coll=new College("IIT delhi", 1993, "computerSCience", "Mr Kumar");
    coll.showDetails();
  } 
}
