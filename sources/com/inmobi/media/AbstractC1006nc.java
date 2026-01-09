package com.inmobi.media;

import android.content.Context;
import com.ironsource.b9;
import java.util.concurrent.ConcurrentHashMap;
/* renamed from: com.inmobi.media.nc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1006nc {

    /* renamed from: a  reason: collision with root package name */
    public static final C0865e6 f22773a;

    /* renamed from: b  reason: collision with root package name */
    public static int f22774b;

    /* renamed from: c  reason: collision with root package name */
    public static Integer f22775c;

    static {
        C0865e6 c0865e6;
        Context d10 = Kb.d();
        if (d10 != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            c0865e6 = AbstractC0850d6.a(d10, "imtelemetrydboverflow");
        } else {
            c0865e6 = null;
        }
        f22773a = c0865e6;
        f22774b = -1;
    }

    public static int a() {
        if (f22774b == -1) {
            C0865e6 c0865e6 = f22773a;
            int i10 = 0;
            if (c0865e6 != null) {
                kotlin.jvm.internal.r.g("count", b9.h.W);
                i10 = c0865e6.f22432a.getInt("count", 0);
            }
            f22774b = i10;
        }
        return f22774b;
    }
}
