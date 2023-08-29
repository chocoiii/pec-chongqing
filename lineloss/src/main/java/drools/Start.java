package drools;

import org.springframework.stereotype.Service;

@Service
public class Start {


    private ReadExcel readExcel = new ReadExcel();


    private DroolsChargingPileFault droolsChargingPileFault = new DroolsChargingPileFault();

    public void start(String task_id){
        try {
            readExcel.setTask_id(task_id);
            droolsChargingPileFault.setTask_id(task_id);
            readExcel.start();
            droolsChargingPileFault.start();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Start start = new Start();
        start.start("111");
    }
}
