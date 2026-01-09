package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final Map f20287a = new HashMap();

    /* compiled from: com.google.mlkit:vision-common@@17.3.0 */
    @KeepForSdk
    /* renamed from: com.google.mlkit.vision.common.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0379a {

        /* renamed from: a  reason: collision with root package name */
        private final Class f20288a;

        /* renamed from: b  reason: collision with root package name */
        private final ad.b f20289b;

        /* renamed from: c  reason: collision with root package name */
        private final int f20290c;

        final int a() {
            return this.f20290c;
        }

        final ad.b b() {
            return this.f20289b;
        }

        final Class c() {
            return this.f20288a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Set set) {
        HashMap hashMap = new HashMap();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            C0379a c0379a = (C0379a) it2.next();
            Class c10 = c0379a.c();
            if (!this.f20287a.containsKey(c10) || c0379a.a() >= ((Integer) Preconditions.checkNotNull((Integer) hashMap.get(c10))).intValue()) {
                this.f20287a.put(c10, c0379a.b());
                hashMap.put(c10, Integer.valueOf(c0379a.a()));
            }
        }
    }
}
