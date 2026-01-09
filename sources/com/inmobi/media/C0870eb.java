package com.inmobi.media;
/* renamed from: com.inmobi.media.eb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0870eb {

    /* renamed from: a  reason: collision with root package name */
    public final int f22436a;

    public C0870eb(int i10) {
        this.f22436a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0870eb) && this.f22436a == ((C0870eb) obj).f22436a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22436a);
    }

    public final String toString() {
        return "RenderViewTelemetryData(maxTemplateEvents=" + this.f22436a + ')';
    }
}
