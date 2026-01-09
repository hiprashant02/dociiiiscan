package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
/* compiled from: com.google.mlkit:common@@18.8.0 */
@KeepForSdk
/* loaded from: classes2.dex */
public class i {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f20180b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private static i f20181c;

    /* renamed from: a  reason: collision with root package name */
    private hc.n f20182a;

    private i() {
    }

    @KeepForSdk
    public static i c() {
        boolean z10;
        i iVar;
        synchronized (f20180b) {
            if (f20181c != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10, "MlKitContext has not been initialized");
            iVar = (i) Preconditions.checkNotNull(f20181c);
        }
        return iVar;
    }

    public static i d(Context context) {
        boolean z10;
        i iVar;
        synchronized (f20180b) {
            if (f20181c == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkState(z10, "MlKitContext is already initialized");
            i iVar2 = new i();
            f20181c = iVar2;
            Context e10 = e(context);
            hc.n e11 = hc.n.m(TaskExecutors.MAIN_THREAD).d(hc.f.c(e10, MlKitComponentDiscoveryService.class).b()).b(hc.c.s(e10, Context.class, new Class[0])).b(hc.c.s(iVar2, i.class, new Class[0])).e();
            iVar2.f20182a = e11;
            e11.p(true);
            iVar = f20181c;
        }
        return iVar;
    }

    private static Context e(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            return applicationContext;
        }
        return context;
    }

    @KeepForSdk
    public <T> T a(Class<T> cls) {
        boolean z10;
        if (f20181c == this) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkState(z10, "MlKitContext has been deleted");
        Preconditions.checkNotNull(this.f20182a);
        return (T) this.f20182a.a(cls);
    }

    @KeepForSdk
    public Context b() {
        return (Context) a(Context.class);
    }
}
