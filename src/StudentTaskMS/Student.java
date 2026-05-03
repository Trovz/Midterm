package StudentTaskMS;

public class Student{
    private int taskID;
    private String taskName;
    private String priorLevel;

    public int getTaskID() {

        return taskID;
    }
    public String getTaskName() {

        return taskName;
    }
    public String getPriorLevel() {

        return priorLevel;
    }

    public void setTaskID(int taskID) {

        this.taskID = taskID;
    }
    public void setTaskName(String taskName) {

        this.taskName = taskName;
    }
    public void setPriorLevel(String priorLevel) {

        this.priorLevel = priorLevel;
    }
}
