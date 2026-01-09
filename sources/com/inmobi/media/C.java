package com.inmobi.media;

import android.graphics.RectF;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class C {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f21337a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f21338b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21339c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21340d;

    public C(RectF visibleRect, ArrayList obstructions, int i10, int i11) {
        kotlin.jvm.internal.r.g(visibleRect, "visibleRect");
        kotlin.jvm.internal.r.g(obstructions, "obstructions");
        this.f21337a = visibleRect;
        this.f21338b = obstructions;
        this.f21339c = i10;
        this.f21340d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c10 = (C) obj;
        if (kotlin.jvm.internal.r.b(this.f21337a, c10.f21337a) && kotlin.jvm.internal.r.b(this.f21338b, c10.f21338b) && this.f21339c == c10.f21339c && this.f21340d == c10.f21340d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f21338b.hashCode();
        int hashCode2 = Integer.hashCode(this.f21339c);
        return Integer.hashCode(this.f21340d) + ((hashCode2 + ((hashCode + (this.f21337a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExposureInputData(visibleRect=" + this.f21337a + ", obstructions=" + this.f21338b + ", screenWidth=" + this.f21339c + ", screenHeight=" + this.f21340d + ')';
    }
}
