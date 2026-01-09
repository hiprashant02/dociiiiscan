package com.ironsource;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
/* loaded from: classes4.dex */
public class a extends Thread {

    /* renamed from: l  reason: collision with root package name */
    private static final int f23195l = 1;

    /* renamed from: m  reason: collision with root package name */
    private static final com.ironsource.b f23196m = new C0400a();

    /* renamed from: n  reason: collision with root package name */
    private static final zi f23197n = new b();

    /* renamed from: d  reason: collision with root package name */
    private final int f23201d;

    /* renamed from: a  reason: collision with root package name */
    private com.ironsource.b f23198a = f23196m;

    /* renamed from: b  reason: collision with root package name */
    private zi f23199b = f23197n;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f23200c = new Handler(Looper.getMainLooper());

    /* renamed from: e  reason: collision with root package name */
    private String f23202e = "";

    /* renamed from: f  reason: collision with root package name */
    private boolean f23203f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f23204g = false;

    /* renamed from: h  reason: collision with root package name */
    private volatile int f23205h = 0;

    /* renamed from: i  reason: collision with root package name */
    private int f23206i = 1;

    /* renamed from: j  reason: collision with root package name */
    private int f23207j = 0;

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f23208k = new c();

    /* loaded from: classes4.dex */
    class b implements zi {
        b() {
        }

        @Override // com.ironsource.zi
        public void a(InterruptedException interruptedException) {
            Log.w("ANRHandler", "Interrupted: " + interruptedException.getMessage());
        }
    }

    /* loaded from: classes4.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            aVar.f23205h = (aVar.f23205h + 1) % Integer.MAX_VALUE;
        }
    }

    public a(int i10) {
        this.f23201d = i10;
    }

    public int a() {
        return this.f23207j;
    }

    public int b() {
        return this.f23206i;
    }

    public a c() {
        this.f23202e = null;
        return this;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("|ANR-ANRHandler|");
        int i10 = -1;
        while (!isInterrupted() && this.f23207j < this.f23206i) {
            int i11 = this.f23205h;
            this.f23200c.post(this.f23208k);
            try {
                Thread.sleep(this.f23201d);
                if (this.f23205h == i11) {
                    if (!this.f23204g && Debug.isDebuggerConnected()) {
                        if (this.f23205h != i10) {
                            Log.w("ANRHandler", "An ANR was detected but ignored because the debugger is connected (you can prevent this with setIgnoreDebugger(true))");
                        }
                        i10 = this.f23205h;
                    } else {
                        this.f23207j++;
                        this.f23198a.a();
                        String str = o9.f26493l;
                        if (str != null && !str.trim().isEmpty()) {
                            new lc(o9.f26493l, String.valueOf(System.currentTimeMillis()), "ANR").a();
                        }
                    }
                } else {
                    this.f23207j = 0;
                }
            } catch (InterruptedException e10) {
                this.f23199b.a(e10);
                return;
            }
        }
        if (this.f23207j >= this.f23206i) {
            this.f23198a.b();
        }
    }

    public a b(boolean z10) {
        this.f23203f = z10;
        return this;
    }

    public a a(com.ironsource.b bVar) {
        if (bVar == null) {
            bVar = f23196m;
        }
        this.f23198a = bVar;
        return this;
    }

    public a a(zi ziVar) {
        if (ziVar == null) {
            ziVar = f23197n;
        }
        this.f23199b = ziVar;
        return this;
    }

    public a a(String str) {
        if (str == null) {
            str = "";
        }
        this.f23202e = str;
        return this;
    }

    public a a(boolean z10) {
        this.f23204g = z10;
        return this;
    }

    private String a(StackTraceElement[] stackTraceElementArr) {
        String str = "";
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement != null) {
                    str = str + stackTraceElement.toString() + ";\n";
                }
            }
        }
        return str;
    }

    public void a(int i10) {
        this.f23206i = i10;
    }

    /* renamed from: com.ironsource.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    class C0400a implements com.ironsource.b {
        C0400a() {
        }

        @Override // com.ironsource.b
        public void b() {
            throw new RuntimeException("ANRHandler has given up");
        }

        @Override // com.ironsource.b
        public void a() {
        }
    }
}
