package entities;

public class Manager extends Employee {

    private int managerID;
    private boolean goodManager;

    public Manager(String name, String surname, int age, double height, int salary, String department, int managerID, boolean goodManager) {
        super(name, surname, age, height, salary, department);
        this.managerID = managerID;
        this.goodManager = goodManager;
    }

    public int getManagerID() {
        return managerID;
    }

    public void setManagerID(int managerID) {
        this.managerID = managerID;
    }

    public boolean isGoodManager() {
        return goodManager;
    }

    public void setGoodManager(boolean goodManager) {
        this.goodManager = goodManager;
    }
}
