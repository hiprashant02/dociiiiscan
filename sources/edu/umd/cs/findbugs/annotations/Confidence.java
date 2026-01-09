package edu.umd.cs.findbugs.annotations;
/* loaded from: classes5.dex */
public enum Confidence {
    HIGH(1),
    MEDIUM(2),
    LOW(3),
    IGNORE(5);
    
    private final int confidenceValue;

    Confidence(int i10) {
        this.confidenceValue = i10;
    }

    public static Confidence getConfidence(int i10) {
        Confidence[] values;
        for (Confidence confidence : values()) {
            if (i10 <= confidence.confidenceValue) {
                return confidence;
            }
        }
        return IGNORE;
    }

    public int getConfidenceValue() {
        return this.confidenceValue;
    }
}
