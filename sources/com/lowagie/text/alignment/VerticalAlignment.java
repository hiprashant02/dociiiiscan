package com.lowagie.text.alignment;

import java.util.Optional;
/* loaded from: classes4.dex */
public enum VerticalAlignment {
    UNDEFINED(-1),
    TOP(4),
    CENTER(5),
    BOTTOM(6),
    BASELINE(7);
    

    /* renamed from: id  reason: collision with root package name */
    private final int f28832id;

    VerticalAlignment(int i10) {
        this.f28832id = i10;
    }

    public static Optional<VerticalAlignment> of(int i10) {
        VerticalAlignment[] values;
        for (VerticalAlignment verticalAlignment : values()) {
            if (verticalAlignment.f28832id == i10) {
                return Optional.of(verticalAlignment);
            }
        }
        return Optional.empty();
    }

    public int getId() {
        return this.f28832id;
    }
}
