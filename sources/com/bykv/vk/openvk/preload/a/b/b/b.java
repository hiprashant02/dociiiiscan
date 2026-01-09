package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.d;
import java.lang.reflect.AccessibleObject;
/* compiled from: ReflectionAccessor.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private static final b f10200a;

    static {
        b cVar;
        if (d.a() < 9) {
            cVar = new a();
        } else {
            cVar = new c();
        }
        f10200a = cVar;
    }

    public static b a() {
        return f10200a;
    }

    public abstract void a(AccessibleObject accessibleObject);
}
