package com.inmobi.media;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes4.dex */
public abstract class Yc {
    public static final C0812ad a(C8 videoAsset, D7 asset) {
        ArrayList arrayList;
        double d10;
        double d11;
        double d12;
        kotlin.jvm.internal.r.g(videoAsset, "videoAsset");
        kotlin.jvm.internal.r.g(asset, "asset");
        InterfaceC0962kd d13 = videoAsset.d();
        Point point = asset.f21388d.f21440a;
        C0812ad c0812ad = null;
        if (d13 != null) {
            arrayList = ((C0947jd) d13).f22626i;
        } else {
            arrayList = null;
        }
        float f10 = N3.d().f21783c;
        double d14 = point.y / f10;
        double d15 = point.x / f10;
        double d16 = d15 / d14;
        double d17 = d15 * d14;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            double d18 = -1.0d;
            double d19 = 0.0d;
            while (it2.hasNext()) {
                C0812ad c0812ad2 = (C0812ad) it2.next();
                int i10 = c0812ad2.f22244b;
                Iterator it3 = it2;
                double d20 = c0812ad2.f22243a;
                C0812ad c0812ad3 = c0812ad;
                double d21 = i10;
                if (d16 > d20 / d21) {
                    d11 = (d14 / d21) * d20;
                    d10 = d14;
                } else {
                    d10 = (d15 / d20) * d21;
                    d11 = d15;
                }
                if (d21 >= d10 * 0.33d && d20 >= 0.33d * d11) {
                    double d22 = d11 * d10;
                    if (d22 > 0.5d * d17) {
                        if (d22 > d18) {
                            d19 = d21 / d10;
                            c0812ad = c0812ad2;
                            d18 = d22;
                            it2 = it3;
                        } else if (d22 == d18) {
                            float f11 = N3.d().f21783c;
                            double d23 = d21 / d10;
                            d12 = d14;
                            if (d23 <= d19 || d19 >= f11) {
                                double d24 = f11;
                                if (d19 > d24 && d23 < d19 && d23 > d24) {
                                }
                                it2 = it3;
                                c0812ad = c0812ad3;
                                d14 = d12;
                            }
                            it2 = it3;
                            d19 = d23;
                            d14 = d12;
                            c0812ad = c0812ad2;
                        }
                    }
                }
                d12 = d14;
                it2 = it3;
                c0812ad = c0812ad3;
                d14 = d12;
            }
        }
        return c0812ad;
    }
}
