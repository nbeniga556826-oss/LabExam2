package cce105;
import java.util.PriorityQueue;

class Patient implements Comparable<Patient>{
	PriorityQueue<Patient> er = new PriorityQueue<Patient>();
    String name, condition, arrivalTime;
    int priority;

    public Patient(String name, int priority, String condition, String arrivalTime) {
        this.name = name;
        this.priority = priority;
        this.condition = condition;
        this.arrivalTime= arrivalTime;
        
    }

	@Override
	public int compareTo(Patient other) {
		if (this.priority != other.priority) {
            return this.priority - other.priority;
        }
		
		return this.priority;
	}
	@Override
    public String toString() {
        return String.format("[P%d] %s | %s (%s)",
        		priority, name, condition, arrivalTime);
    }
} 


class ERQueue {
	PriorityQueue<Patient> er;
	public ERQueue() {
		er = new PriorityQueue<>();
	}
    void arrive(String name, int priority, String condition, String arrivalTime) {
    	Patient patient = new Patient(name, priority, condition, arrivalTime);
    	er.add(patient);
    }
    void treatNext() {
    	if(er.isEmpty()) {
    		System.out.println("No patient to treat...");
    	}else {
    		Patient next = er.poll();
    		System.out.println(">>> Treating patient now...");
    		System.out.println("Treated: " +next);
    	}
    	
    }
    void displayQueue() {
    	System.out.println("\n=== UPDATED QUEUE ===");
    	System.out.println("Patients waiting: " +er.size());
    	
    	int i = 1;
    	for(Patient patient : er) {
    		System.out.println(i + " " + patient);
    	}
    	
    	
    }
}

public class Exam{
	public static void main(String[] args) {
		ERQueue er = new ERQueue();
		 
		er.arrive("Pedro Cruz", 1, "Head injury - NOW UNCONSCIOUS! ", "23:52");
		er.arrive("Carlos Mendoza", 2, "Compound fracture - leg", "23:50");
		er.arrive("Lisa Wang", 2, "Severe asthma attack", "23:56");
		er.arrive("Maria Santos", 3, "Deep laceration on arm", "23:48");
		er.arrive("Ana Lim", 4, "Sprained ankle", "23:49");
		
		 
		er.displayQueue();
		er.treatNext();
		er.displayQueue();
		
		
	}
}

	