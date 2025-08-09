import java.util.*;
class Student{
	private String id;
	private String nic;
	private String name;
	private int batch;
	private int prfMarks;
	private int dbmsMarks;
	
	Student(){
		
	}
	Student(String id,String nic,String name,int batch,int prfMarks,int dbmsMarks){
		setId(id);
		setNic(nic);
		setName(name);
		setBatch(batch);
		setPrfMarks(prfMarks);
		setDbmsMarks(dbmsMarks);
	}
	Student(String id,String nic,String name,int batch){
		this(id,nic,name,batch,-2,-2);
	}
	
	public void setId(String id){
		this.id=id;
	}
	public void setNic(String nic){
		this.nic=nic;
	}
	public void setName(String name){
		this.name=name;
	}
	public void setBatch(int batch){
		this.batch=batch;
	}
	public void setPrfMarks(int prfMarks){
		this.prfMarks=prfMarks;
	}
	public void setDbmsMarks(int dbmsMarks){
		this.dbmsMarks=dbmsMarks;
	}
	
	public String getId(){
		return id;	
	}
	public String getNic(){
		return nic;	
	}
	public String getName(){
		return name;	
	}
	public int getBatch(){
	    return batch;
	}
	public int getPrfMarks(){
		return prfMarks;
	}
	public int getDbmsMarks(){
		return dbmsMarks;
	}
	
	public double findGpa(double marks){
		double gpa=-10;
		if(marks<20){
			gpa=0.00;
		}else if(marks<29){
			gpa=0.70;
		}else if(marks<39){
			gpa=1.00;
		}else if(marks<44){
			gpa=1.30;
		}else if(marks<49){
			gpa=1.70;
		}else if(marks<54){
			gpa=2.00;
		}else if(marks<59){
			gpa=2.30;
		}else if(marks<64){
			gpa=2.70;
		}else if(marks<69){
			gpa=3.00;
		}else if(marks<74){
			gpa=3.30;
		}else if(marks<79){
			gpa=3.70;
		}else if(marks<89){
			gpa=4.00;
		}else if(marks<100){
			gpa=4.25;
		}
		return gpa;
			
	
	}
	public double getGpa(){
		double gpa=(findGpa(prfMarks)+findGpa(dbmsMarks))/2;
		return gpa;
	}
	
	
	
	
	
	
}
