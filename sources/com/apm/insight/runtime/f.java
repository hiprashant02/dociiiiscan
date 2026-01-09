package com.apm.insight.runtime;

import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.o;
import java.util.Comparator;
/* compiled from: CpuInfo.java */
/* loaded from: classes.dex */
public final class f {
    static {
        new Comparator<Object>() { // from class: com.apm.insight.runtime.f.1
            @Override // java.util.Comparator
            public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                return 0;
            }
        };
    }

    public static long a(int i10) {
        return NativeImpl.c(i10) * o.a.a();
    }
}
