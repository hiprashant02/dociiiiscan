package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ReferenceQueue f20164a = new ReferenceQueue();

    /* renamed from: b  reason: collision with root package name */
    private final Set f20165b = Collections.synchronizedSet(new HashSet());

    /* compiled from: com.google.mlkit:common@@18.8.0 */
    /* renamed from: com.google.mlkit.common.sdkinternal.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0378a {
        @KeepForSdk
        void a();
    }

    private a() {
    }

    @KeepForSdk
    public static a a() {
        a aVar = new a();
        aVar.b(aVar, p.f20221a);
        Thread thread = new Thread(new o(aVar.f20164a, aVar.f20165b), "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return aVar;
    }

    @KeepForSdk
    public InterfaceC0378a b(Object obj, Runnable runnable) {
        r rVar = new r(obj, this.f20164a, this.f20165b, runnable, null);
        this.f20165b.add(rVar);
        return rVar;
    }
}
