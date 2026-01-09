package com.apm.insight.a;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b.i;
import com.apm.insight.runtime.n;
/* compiled from: AlogUploadManager.java */
/* loaded from: classes.dex */
public class a implements ICrashCallback {

    /* renamed from: d  reason: collision with root package name */
    private static volatile a f8745d;

    /* renamed from: a  reason: collision with root package name */
    private volatile String f8746a;

    /* renamed from: b  reason: collision with root package name */
    private volatile i.a f8747b;

    /* renamed from: c  reason: collision with root package name */
    private volatile i.a f8748c;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f8749e = false;

    private a() {
    }

    public static a a() {
        if (f8745d == null) {
            synchronized (a.class) {
                if (f8745d == null) {
                    f8745d = new a();
                }
            }
        }
        return f8745d;
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(CrashType crashType, String str, Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }

    public final void a(String str, i.a aVar, i.a aVar2) {
        this.f8746a = str;
        this.f8747b = aVar;
        this.f8748c = aVar2;
        if (this.f8749e) {
            return;
        }
        this.f8749e = true;
        n.a().a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }
}
