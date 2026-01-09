package com.inmobi.media;
/* renamed from: com.inmobi.media.f8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0882f8 {
    public static C0897g8 a() {
        synchronized (C0897g8.f22491d) {
            C0897g8 c0897g8 = C0897g8.f22492e;
            if (c0897g8 != null) {
                C0897g8.f22492e = c0897g8.f22496c;
                c0897g8.f22496c = null;
                C0897g8.f22493f--;
                return c0897g8;
            }
            return new C0897g8();
        }
    }
}
