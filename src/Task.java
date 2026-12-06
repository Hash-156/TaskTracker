import java.io.Serializable;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;
    private String desc;
    private int id;
    private Status status;

    public Task(String desc, int id) {
        this.desc = desc;
        this.id = id;
        this.status = Status.PENDING;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getDesc() {
        return desc;
    }

    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }

    public void markCompleted() {
        this.status = Status.COMPLETED;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
