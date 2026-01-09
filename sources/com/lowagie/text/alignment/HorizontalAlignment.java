package com.lowagie.text.alignment;

import java.util.Optional;
/* loaded from: classes4.dex */
public enum HorizontalAlignment {
    UNDEFINED(-1),
    LEFT(0),
    CENTER(1),
    RIGHT(2),
    JUSTIFIED(3),
    JUSTIFIED_ALL(8);
    

    /* renamed from: id  reason: collision with root package name */
    private final int f28831id;

    HorizontalAlignment(int i10) {
        this.f28831id = i10;
    }

    public static Optional<HorizontalAlignment> of(int i10) {
        HorizontalAlignment[] values;
        for (HorizontalAlignment horizontalAlignment : values()) {
            if (horizontalAlignment.f28831id == i10) {
                return Optional.of(horizontalAlignment);
            }
        }
        return Optional.empty();
    }

    public int getId() {
        return this.f28831id;
    }
}
