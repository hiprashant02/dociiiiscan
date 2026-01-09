package edu.umd.cs.findbugs.annotations;
@Deprecated
/* loaded from: classes5.dex */
public enum Priority {
    HIGH(1),
    MEDIUM(2),
    LOW(3),
    IGNORE(5);
    
    private final int priorityValue;

    Priority(int i10) {
        this.priorityValue = i10;
    }

    public int getPriorityValue() {
        return this.priorityValue;
    }
}
