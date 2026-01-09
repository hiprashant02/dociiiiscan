package com.ironsource.mediationsdk;
/* loaded from: classes4.dex */
public final class ISContainerParams {

    /* renamed from: a  reason: collision with root package name */
    private final int f25352a;

    /* renamed from: b  reason: collision with root package name */
    private final int f25353b;

    public ISContainerParams(int i10, int i11) {
        this.f25352a = i10;
        this.f25353b = i11;
    }

    public static /* synthetic */ ISContainerParams copy$default(ISContainerParams iSContainerParams, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = iSContainerParams.f25352a;
        }
        if ((i12 & 2) != 0) {
            i11 = iSContainerParams.f25353b;
        }
        return iSContainerParams.copy(i10, i11);
    }

    public final int component1() {
        return this.f25352a;
    }

    public final int component2() {
        return this.f25353b;
    }

    public final ISContainerParams copy(int i10, int i11) {
        return new ISContainerParams(i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ISContainerParams)) {
            return false;
        }
        ISContainerParams iSContainerParams = (ISContainerParams) obj;
        if (this.f25352a == iSContainerParams.f25352a && this.f25353b == iSContainerParams.f25353b) {
            return true;
        }
        return false;
    }

    public final int getHeight() {
        return this.f25353b;
    }

    public final int getWidth() {
        return this.f25352a;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f25352a) * 31) + Integer.hashCode(this.f25353b);
    }

    public String toString() {
        return "ISContainerParams(width=" + this.f25352a + ", height=" + this.f25353b + ')';
    }
}
