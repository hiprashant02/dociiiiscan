package androidx.camera.core.impl;

import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.d0;
import com.ironsource.b9;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import w.a;
/* compiled from: CameraStateRegistry.java */
/* loaded from: classes.dex */
public final class d0 implements a.InterfaceC0732a {

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f2891a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    private final Object f2892b;

    /* renamed from: c  reason: collision with root package name */
    private int f2893c;

    /* renamed from: d  reason: collision with root package name */
    private final w.a f2894d;

    /* renamed from: e  reason: collision with root package name */
    private final Map<androidx.camera.core.n, a> f2895e;

    /* renamed from: f  reason: collision with root package name */
    private int f2896f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CameraStateRegistry.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private CameraInternal.State f2897a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2898b;

        /* renamed from: c  reason: collision with root package name */
        private final b f2899c;

        /* renamed from: d  reason: collision with root package name */
        private final c f2900d;

        a(CameraInternal.State state, Executor executor, b bVar, c cVar) {
            this.f2897a = state;
            this.f2898b = executor;
            this.f2899c = bVar;
            this.f2900d = cVar;
        }

        CameraInternal.State a() {
            return this.f2897a;
        }

        void b() {
            try {
                Executor executor = this.f2898b;
                final b bVar = this.f2899c;
                Objects.requireNonNull(bVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        d0.b.this.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                androidx.camera.core.n1.d("CameraStateRegistry", "Unable to notify camera to configure.", e10);
            }
        }

        void c() {
            try {
                Executor executor = this.f2898b;
                final c cVar = this.f2900d;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: androidx.camera.core.impl.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        d0.c.this.a();
                    }
                });
            } catch (RejectedExecutionException e10) {
                androidx.camera.core.n1.d("CameraStateRegistry", "Unable to notify camera to open.", e10);
            }
        }

        CameraInternal.State d(CameraInternal.State state) {
            CameraInternal.State state2 = this.f2897a;
            this.f2897a = state;
            return state2;
        }
    }

    /* compiled from: CameraStateRegistry.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* compiled from: CameraStateRegistry.java */
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    public d0(w.a aVar, int i10) {
        Object obj = new Object();
        this.f2892b = obj;
        this.f2895e = new HashMap();
        this.f2893c = i10;
        synchronized (obj) {
            this.f2894d = aVar;
            this.f2896f = this.f2893c;
        }
    }

    private a b(String str) {
        for (androidx.camera.core.n nVar : this.f2895e.keySet()) {
            if (str.equals(((w) nVar.c()).b())) {
                return this.f2895e.get(nVar);
            }
        }
        return null;
    }

    private static boolean d(CameraInternal.State state) {
        if (state != null && state.holdsCameraSlot()) {
            return true;
        }
        return false;
    }

    private void f() {
        String str;
        if (androidx.camera.core.n1.f("CameraStateRegistry")) {
            this.f2891a.setLength(0);
            this.f2891a.append("Recalculating open cameras:\n");
            this.f2891a.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            this.f2891a.append("-------------------------------------------------------------------\n");
        }
        int i10 = 0;
        for (Map.Entry<androidx.camera.core.n, a> entry : this.f2895e.entrySet()) {
            if (androidx.camera.core.n1.f("CameraStateRegistry")) {
                if (entry.getValue().a() != null) {
                    str = entry.getValue().a().toString();
                } else {
                    str = "UNKNOWN";
                }
                this.f2891a.append(String.format(Locale.US, "%-45s%-22s\n", entry.getKey().toString(), str));
            }
            if (d(entry.getValue().a())) {
                i10++;
            }
        }
        if (androidx.camera.core.n1.f("CameraStateRegistry")) {
            this.f2891a.append("-------------------------------------------------------------------\n");
            this.f2891a.append(String.format(Locale.US, "Open count: %d (Max allowed: %d)", Integer.valueOf(i10), Integer.valueOf(this.f2893c)));
            androidx.camera.core.n1.a("CameraStateRegistry", this.f2891a.toString());
        }
        this.f2896f = Math.max(this.f2893c - i10, 0);
    }

    private static void h(androidx.camera.core.n nVar, CameraInternal.State state) {
        if (y1.a.d()) {
            y1.a.f("CX:State[" + nVar + b9.i.f23668e, state.ordinal());
        }
    }

    private CameraInternal.State k(androidx.camera.core.n nVar) {
        a remove = this.f2895e.remove(nVar);
        if (remove != null) {
            f();
            return remove.a();
        }
        return null;
    }

    private CameraInternal.State l(androidx.camera.core.n nVar, CameraInternal.State state) {
        boolean z10;
        CameraInternal.State d10 = ((a) androidx.core.util.i.h(this.f2895e.get(nVar), "Cannot update state of camera which has not yet been registered. Register with CameraStateRegistry.registerCamera()")).d(state);
        CameraInternal.State state2 = CameraInternal.State.OPENING;
        if (state == state2) {
            if (!d(state) && d10 != state2) {
                z10 = false;
            } else {
                z10 = true;
            }
            androidx.core.util.i.j(z10, "Cannot mark camera as opening until camera was successful at calling CameraStateRegistry.tryOpenCamera()");
        }
        if (d10 != state) {
            h(nVar, state);
            f();
        }
        return d10;
    }

    @Override // w.a.InterfaceC0732a
    public void a(int i10, int i11) {
        int i12;
        boolean z10;
        synchronized (this.f2892b) {
            boolean z11 = true;
            if (i11 == 2) {
                i12 = 2;
            } else {
                i12 = 1;
            }
            this.f2893c = i12;
            if (i10 != 2 && i11 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i10 != 2 || i11 == 2) {
                z11 = false;
            }
            if (z10 || z11) {
                f();
            }
        }
    }

    public boolean c() {
        synchronized (this.f2892b) {
            for (Map.Entry<androidx.camera.core.n, a> entry : this.f2895e.entrySet()) {
                if (entry.getValue().a() == CameraInternal.State.CLOSING) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(androidx.camera.core.n r7, androidx.camera.core.impl.CameraInternal.State r8, boolean r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f2892b
            monitor-enter(r0)
            int r1 = r6.f2896f     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.RELEASED     // Catch: java.lang.Throwable -> Lbc
            if (r8 != r2) goto Le
            androidx.camera.core.impl.CameraInternal$State r2 = r6.k(r7)     // Catch: java.lang.Throwable -> Lbc
            goto L12
        Le:
            androidx.camera.core.impl.CameraInternal$State r2 = r6.l(r7, r8)     // Catch: java.lang.Throwable -> Lbc
        L12:
            if (r2 != r8) goto L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbc
            return
        L16:
            w.a r2 = r6.f2894d     // Catch: java.lang.Throwable -> Lbc
            int r2 = r2.c()     // Catch: java.lang.Throwable -> Lbc
            r3 = 2
            r4 = 0
            if (r2 != r3) goto L3b
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.CONFIGURED     // Catch: java.lang.Throwable -> Lbc
            if (r8 != r2) goto L3b
            androidx.camera.core.s r2 = r7.c()     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.w r2 = (androidx.camera.core.impl.w) r2     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r2 = r2.b()     // Catch: java.lang.Throwable -> Lbc
            w.a r3 = r6.f2894d     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r2 = r3.b(r2)     // Catch: java.lang.Throwable -> Lbc
            if (r2 == 0) goto L3b
            androidx.camera.core.impl.d0$a r2 = r6.b(r2)     // Catch: java.lang.Throwable -> Lbc
            goto L3c
        L3b:
            r2 = r4
        L3c:
            r3 = 1
            if (r1 >= r3) goto L7c
            int r1 = r6.f2896f     // Catch: java.lang.Throwable -> Lbc
            if (r1 <= 0) goto L7c
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lbc
            r4.<init>()     // Catch: java.lang.Throwable -> Lbc
            java.util.Map<androidx.camera.core.n, androidx.camera.core.impl.d0$a> r8 = r6.f2895e     // Catch: java.lang.Throwable -> Lbc
            java.util.Set r8 = r8.entrySet()     // Catch: java.lang.Throwable -> Lbc
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> Lbc
        L52:
            boolean r1 = r8.hasNext()     // Catch: java.lang.Throwable -> Lbc
            if (r1 == 0) goto L94
            java.lang.Object r1 = r8.next()     // Catch: java.lang.Throwable -> Lbc
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r3 = r1.getValue()     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.d0$a r3 = (androidx.camera.core.impl.d0.a) r3     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.CameraInternal$State r3 = r3.a()     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.CameraInternal$State r5 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch: java.lang.Throwable -> Lbc
            if (r3 != r5) goto L52
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.n r3 = (androidx.camera.core.n) r3     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.d0$a r1 = (androidx.camera.core.impl.d0.a) r1     // Catch: java.lang.Throwable -> Lbc
            r4.put(r3, r1)     // Catch: java.lang.Throwable -> Lbc
            goto L52
        L7c:
            androidx.camera.core.impl.CameraInternal$State r1 = androidx.camera.core.impl.CameraInternal.State.PENDING_OPEN     // Catch: java.lang.Throwable -> Lbc
            if (r8 != r1) goto L94
            int r8 = r6.f2896f     // Catch: java.lang.Throwable -> Lbc
            if (r8 <= 0) goto L94
            java.util.HashMap r4 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lbc
            r4.<init>()     // Catch: java.lang.Throwable -> Lbc
            java.util.Map<androidx.camera.core.n, androidx.camera.core.impl.d0$a> r8 = r6.f2895e     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> Lbc
            androidx.camera.core.impl.d0$a r8 = (androidx.camera.core.impl.d0.a) r8     // Catch: java.lang.Throwable -> Lbc
            r4.put(r7, r8)     // Catch: java.lang.Throwable -> Lbc
        L94:
            if (r4 == 0) goto L9b
            if (r9 != 0) goto L9b
            r4.remove(r7)     // Catch: java.lang.Throwable -> Lbc
        L9b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbc
            if (r4 == 0) goto Lb6
            java.util.Collection r7 = r4.values()
            java.util.Iterator r7 = r7.iterator()
        La6:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Lb6
            java.lang.Object r8 = r7.next()
            androidx.camera.core.impl.d0$a r8 = (androidx.camera.core.impl.d0.a) r8
            r8.c()
            goto La6
        Lb6:
            if (r2 == 0) goto Lbb
            r2.b()
        Lbb:
            return
        Lbc:
            r7 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbc
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.d0.e(androidx.camera.core.n, androidx.camera.core.impl.CameraInternal$State, boolean):void");
    }

    public void g(androidx.camera.core.n nVar, Executor executor, b bVar, c cVar) {
        boolean z10;
        synchronized (this.f2892b) {
            if (!this.f2895e.containsKey(nVar)) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "Camera is already registered: " + nVar);
            this.f2895e.put(nVar, new a(null, executor, bVar, cVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0074 A[Catch: all -> 0x009e, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001d, B:7:0x0052, B:9:0x0056, B:14:0x006c, B:16:0x0074, B:20:0x0083, B:22:0x0099, B:23:0x009c, B:13:0x0063), top: B:28:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099 A[Catch: all -> 0x009e, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x001d, B:7:0x0052, B:9:0x0056, B:14:0x006c, B:16:0x0074, B:20:0x0083, B:22:0x0099, B:23:0x009c, B:13:0x0063), top: B:28:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean i(androidx.camera.core.n r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f2892b
            monitor-enter(r0)
            java.util.Map<androidx.camera.core.n, androidx.camera.core.impl.d0$a> r1 = r10.f2895e     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r1 = r1.get(r11)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.core.impl.d0$a r1 = (androidx.camera.core.impl.d0.a) r1     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "Camera must first be registered with registerCamera()"
            java.lang.Object r1 = androidx.core.util.i.h(r1, r2)     // Catch: java.lang.Throwable -> L9e
            androidx.camera.core.impl.d0$a r1 = (androidx.camera.core.impl.d0.a) r1     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "CameraStateRegistry"
            boolean r2 = androidx.camera.core.n1.f(r2)     // Catch: java.lang.Throwable -> L9e
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L52
            java.lang.StringBuilder r2 = r10.f2891a     // Catch: java.lang.Throwable -> L9e
            r2.setLength(r4)     // Catch: java.lang.Throwable -> L9e
            java.lang.StringBuilder r2 = r10.f2891a     // Catch: java.lang.Throwable -> L9e
            java.util.Locale r5 = java.util.Locale.US     // Catch: java.lang.Throwable -> L9e
            java.lang.String r6 = "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]"
            r7 = 4
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> L9e
            r7[r4] = r11     // Catch: java.lang.Throwable -> L9e
            int r8 = r10.f2896f     // Catch: java.lang.Throwable -> L9e
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L9e
            r7[r3] = r8     // Catch: java.lang.Throwable -> L9e
            androidx.camera.core.impl.CameraInternal$State r8 = r1.a()     // Catch: java.lang.Throwable -> L9e
            boolean r8 = d(r8)     // Catch: java.lang.Throwable -> L9e
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> L9e
            r9 = 2
            r7[r9] = r8     // Catch: java.lang.Throwable -> L9e
            androidx.camera.core.impl.CameraInternal$State r8 = r1.a()     // Catch: java.lang.Throwable -> L9e
            r9 = 3
            r7[r9] = r8     // Catch: java.lang.Throwable -> L9e
            java.lang.String r5 = java.lang.String.format(r5, r6, r7)     // Catch: java.lang.Throwable -> L9e
            r2.append(r5)     // Catch: java.lang.Throwable -> L9e
        L52:
            int r2 = r10.f2896f     // Catch: java.lang.Throwable -> L9e
            if (r2 > 0) goto L63
            androidx.camera.core.impl.CameraInternal$State r2 = r1.a()     // Catch: java.lang.Throwable -> L9e
            boolean r2 = d(r2)     // Catch: java.lang.Throwable -> L9e
            if (r2 == 0) goto L61
            goto L63
        L61:
            r11 = r4
            goto L6c
        L63:
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.OPENING     // Catch: java.lang.Throwable -> L9e
            r1.d(r2)     // Catch: java.lang.Throwable -> L9e
            h(r11, r2)     // Catch: java.lang.Throwable -> L9e
            r11 = r3
        L6c:
            java.lang.String r1 = "CameraStateRegistry"
            boolean r1 = androidx.camera.core.n1.f(r1)     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L97
            java.lang.StringBuilder r1 = r10.f2891a     // Catch: java.lang.Throwable -> L9e
            java.util.Locale r2 = java.util.Locale.US     // Catch: java.lang.Throwable -> L9e
            java.lang.String r5 = " --> %s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L9e
            if (r11 == 0) goto L81
            java.lang.String r6 = "SUCCESS"
            goto L83
        L81:
            java.lang.String r6 = "FAIL"
        L83:
            r3[r4] = r6     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = java.lang.String.format(r2, r5, r3)     // Catch: java.lang.Throwable -> L9e
            r1.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = "CameraStateRegistry"
            java.lang.StringBuilder r2 = r10.f2891a     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L9e
            androidx.camera.core.n1.a(r1, r2)     // Catch: java.lang.Throwable -> L9e
        L97:
            if (r11 == 0) goto L9c
            r10.f()     // Catch: java.lang.Throwable -> L9e
        L9c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9e
            return r11
        L9e:
            r11 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9e
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.d0.i(androidx.camera.core.n):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean j(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f2892b
            monitor-enter(r0)
            w.a r1 = r5.f2894d     // Catch: java.lang.Throwable -> L59
            int r1 = r1.c()     // Catch: java.lang.Throwable -> L59
            r2 = 2
            r3 = 1
            if (r1 == r2) goto Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            return r3
        Lf:
            androidx.camera.core.impl.d0$a r6 = r5.b(r6)     // Catch: java.lang.Throwable -> L59
            r1 = 0
            if (r6 == 0) goto L1b
            androidx.camera.core.impl.CameraInternal$State r6 = r6.a()     // Catch: java.lang.Throwable -> L59
            goto L1c
        L1b:
            r6 = r1
        L1c:
            if (r7 == 0) goto L23
            androidx.camera.core.impl.d0$a r7 = r5.b(r7)     // Catch: java.lang.Throwable -> L59
            goto L24
        L23:
            r7 = r1
        L24:
            if (r7 == 0) goto L2a
            androidx.camera.core.impl.CameraInternal$State r1 = r7.a()     // Catch: java.lang.Throwable -> L59
        L2a:
            androidx.camera.core.impl.CameraInternal$State r7 = androidx.camera.core.impl.CameraInternal.State.OPEN     // Catch: java.lang.Throwable -> L59
            boolean r2 = r7.equals(r6)     // Catch: java.lang.Throwable -> L59
            r4 = 0
            if (r2 != 0) goto L3e
            androidx.camera.core.impl.CameraInternal$State r2 = androidx.camera.core.impl.CameraInternal.State.CONFIGURED     // Catch: java.lang.Throwable -> L59
            boolean r6 = r2.equals(r6)     // Catch: java.lang.Throwable -> L59
            if (r6 == 0) goto L3c
            goto L3e
        L3c:
            r6 = r4
            goto L3f
        L3e:
            r6 = r3
        L3f:
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Throwable -> L59
            if (r7 != 0) goto L50
            androidx.camera.core.impl.CameraInternal$State r7 = androidx.camera.core.impl.CameraInternal.State.CONFIGURED     // Catch: java.lang.Throwable -> L59
            boolean r7 = r7.equals(r1)     // Catch: java.lang.Throwable -> L59
            if (r7 == 0) goto L4e
            goto L50
        L4e:
            r7 = r4
            goto L51
        L50:
            r7 = r3
        L51:
            if (r6 == 0) goto L56
            if (r7 == 0) goto L56
            goto L57
        L56:
            r3 = r4
        L57:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            return r3
        L59:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L59
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.d0.j(java.lang.String, java.lang.String):boolean");
    }
}
