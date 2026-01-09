package com.apm.insight.runtime;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* compiled from: CallbackCenter.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<ICrashCallback> f9210a = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<ICrashCallback> f9211b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<ICrashCallback> f9212c = new CopyOnWriteArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final List<ICrashCallback> f9213d = new CopyOnWriteArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final List<IOOMCallback> f9214e = new CopyOnWriteArrayList();

    /* compiled from: CallbackCenter.java */
    /* renamed from: com.apm.insight.runtime.c$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9215a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f9215a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9215a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9215a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9215a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9215a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(ICrashCallback iCrashCallback, CrashType crashType) {
        int i10 = AnonymousClass1.f9215a[crashType.ordinal()];
        if (i10 == 1) {
            this.f9210a.add(iCrashCallback);
            this.f9211b.add(iCrashCallback);
            this.f9212c.add(iCrashCallback);
            this.f9213d.add(iCrashCallback);
        } else if (i10 == 2) {
            this.f9213d.add(iCrashCallback);
        } else if (i10 == 3) {
            this.f9211b.add(iCrashCallback);
        } else if (i10 == 4) {
            this.f9210a.add(iCrashCallback);
        } else if (i10 != 5) {
        } else {
            this.f9212c.add(iCrashCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(ICrashCallback iCrashCallback, CrashType crashType) {
        int i10 = AnonymousClass1.f9215a[crashType.ordinal()];
        if (i10 == 1) {
            this.f9210a.remove(iCrashCallback);
            this.f9211b.remove(iCrashCallback);
            this.f9212c.remove(iCrashCallback);
            this.f9213d.remove(iCrashCallback);
        } else if (i10 == 2) {
            this.f9213d.remove(iCrashCallback);
        } else if (i10 == 3) {
            this.f9211b.remove(iCrashCallback);
        } else if (i10 == 4) {
            this.f9210a.remove(iCrashCallback);
        } else if (i10 != 5) {
        } else {
            this.f9212c.remove(iCrashCallback);
        }
    }

    public final List<ICrashCallback> c() {
        return this.f9211b;
    }

    public final List<ICrashCallback> d() {
        return this.f9212c;
    }

    public final List<ICrashCallback> e() {
        return this.f9213d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(IOOMCallback iOOMCallback) {
        this.f9214e.add(iOOMCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b(IOOMCallback iOOMCallback) {
        this.f9214e.remove(iOOMCallback);
    }

    public final List<IOOMCallback> a() {
        return this.f9214e;
    }

    public final List<ICrashCallback> b() {
        return this.f9210a;
    }
}
