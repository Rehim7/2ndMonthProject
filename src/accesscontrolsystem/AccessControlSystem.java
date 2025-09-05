package accesscontrolsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class AccessControlSystem<Workers> {
    ArrayList<Workers> workers;
    Scanner sc = new Scanner(System.in);

    public AccessControlSystem() {
        this.workers = new ArrayList<>();
    }

    public void addNewWorker(Workers item ){
        workers.add((Workers) item);

    }
    public Workers findById(int id) {
        for (Workers workers1 : workers) {
            if (workers1.getId == id){
                return workers1;
            }

        }
        return null;
    }
    public Workers loginAsWorker(int id){
        Workers byId = findById(id);
        if (byId == null){
            System.out.println("Bele bir isci tapilmadi");
        }
        return (Workers) ("Xos geldiniz" + findById(id));
    }

    public Workers loginAsBoss(int id){
        Workers byid = findById(id);
        if (byid == null){
            System.out.println("Bele bir boss tapilmadi");
        }
        return (Workers) ("Xos geldiniz : " + findById(id));
    }


    public void deleteWorker(int id){
        System.out.println("Silmek istediyiniz iscinin id-sini qeyd edin");
        Workers idToRemove = (Workers) sc.nextLine();
        if (idToRemove == findById(id)){
            workers.remove(idToRemove);
        } else {
            System.out.println("Bele bir isci tapilmadi");
        }
    }






}
