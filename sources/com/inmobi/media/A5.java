package com.inmobi.media;
/* loaded from: classes4.dex */
public final class A5 {
    private final boolean GPID;

    public A5() {
        this(false, 1, null);
    }

    public final boolean a() {
        return this.GPID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof A5) && this.GPID == ((A5) obj).GPID) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        boolean z10 = this.GPID;
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    public final String toString() {
        return "IncludeIdParams(GPID=" + this.GPID + ')';
    }

    public A5(boolean z10) {
        this.GPID = z10;
    }

    public /* synthetic */ A5(boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? true : z10);
    }
}
