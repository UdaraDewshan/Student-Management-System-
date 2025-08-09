// ---------- Batch.java ----------
import java.util.*;

public class Batch {
    private int batchNo;
    private int count;
    private boolean status;

    public Batch() {
    }

    public Batch(int batchNo, int count, boolean status) {
        setBatchNo(batchNo);
        setCount(count);
        setStatus(status);
    }

    public Batch(int batchNo, int count) {
        this(batchNo, count, true);
    }

    public void setBatchNo(int batchNo) {
        this.batchNo = batchNo;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public int getBatchNo() {
        return batchNo;
    }

    public int getCount() {
        return count;
    }

    public boolean getStatus() {
        return status;
    }

    public String printStatus() {
        return status ? "ENROLLMENT OPEN" : "ENROLLMENT CLOSE";
    }

    // Optional helper for compatibility
    public boolean isEnrollmentOpen() {
        return status;
    }
}
