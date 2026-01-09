package com.yubico.yubikit.piv;
/* loaded from: classes5.dex */
public enum TouchPolicy {
    DEFAULT(0),
    NEVER(1),
    ALWAYS(2),
    CACHED(3);
    
    public final int value;

    TouchPolicy(int i10) {
        this.value = i10;
    }

    public static TouchPolicy fromValue(int i10) {
        TouchPolicy[] values;
        for (TouchPolicy touchPolicy : values()) {
            if (touchPolicy.value == i10) {
                return touchPolicy;
            }
        }
        throw new IllegalArgumentException("Not a valid TouchPolicy :" + i10);
    }
}
