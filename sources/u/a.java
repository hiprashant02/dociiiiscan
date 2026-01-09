package u;

import androidx.camera.core.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import q.r0;
import v.h;
import w.a;
/* compiled from: Camera2CameraCoordinator.java */
/* loaded from: classes.dex */
public class a implements w.a {

    /* renamed from: a  reason: collision with root package name */
    private final r0 f53252a;

    /* renamed from: f  reason: collision with root package name */
    private int f53257f = 0;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<String>> f53254c = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private Set<Set<String>> f53256e = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final List<a.InterfaceC0732a> f53253b = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<s> f53255d = new ArrayList();

    public a(r0 r0Var) {
        this.f53252a = r0Var;
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0017 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e() {
        /*
            r10 = this;
            java.lang.String r0 = "Camera2CameraCoordinator"
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            q.r0 r2 = r10.f53252a     // Catch: androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat -> Le
            java.util.Set r1 = r2.e()     // Catch: androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat -> Le
            goto L13
        Le:
            java.lang.String r2 = "Failed to get concurrent camera ids"
            androidx.camera.core.n1.c(r0, r2)
        L13:
            java.util.Iterator r1 = r1.iterator()
        L17:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Ld0
            java.lang.Object r2 = r1.next()
            java.util.Set r2 = (java.util.Set) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            int r2 = r3.size()
            r4 = 2
            if (r2 < r4) goto L17
            r2 = 0
            java.lang.Object r5 = r3.get(r2)
            java.lang.String r5 = (java.lang.String) r5
            r6 = 1
            java.lang.Object r7 = r3.get(r6)
            java.lang.String r7 = (java.lang.String) r7
            q.r0 r8 = r10.f53252a     // Catch: androidx.camera.core.InitializationException -> L4f
            boolean r8 = androidx.camera.camera2.internal.n2.a(r8, r5)     // Catch: androidx.camera.core.InitializationException -> L4f
            if (r8 == 0) goto L70
            q.r0 r8 = r10.f53252a     // Catch: androidx.camera.core.InitializationException -> L4f
            boolean r8 = androidx.camera.camera2.internal.n2.a(r8, r7)     // Catch: androidx.camera.core.InitializationException -> L4f
            if (r8 == 0) goto L70
            r8 = r6
            goto L71
        L4f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Concurrent camera id pair: ("
            r8.append(r9)
            r8.append(r5)
            java.lang.String r9 = ", "
            r8.append(r9)
            r8.append(r7)
            java.lang.String r9 = ") is not backward compatible"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            androidx.camera.core.n1.a(r0, r8)
        L70:
            r8 = r2
        L71:
            if (r8 != 0) goto L74
            goto L17
        L74:
            java.util.Set<java.util.Set<java.lang.String>> r8 = r10.f53256e
            java.util.HashSet r9 = new java.util.HashSet
            java.lang.String[] r4 = new java.lang.String[r4]
            r4[r2] = r5
            r4[r6] = r7
            java.util.List r4 = java.util.Arrays.asList(r4)
            r9.<init>(r4)
            r8.add(r9)
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r10.f53254c
            boolean r4 = r4.containsKey(r5)
            if (r4 != 0) goto L9a
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r10.f53254c
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.put(r5, r8)
        L9a:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r10.f53254c
            boolean r4 = r4.containsKey(r7)
            if (r4 != 0) goto Lac
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r10.f53254c
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.put(r7, r8)
        Lac:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r10.f53254c
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r3.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            r4.add(r5)
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r10.f53254c
            java.lang.Object r4 = r4.get(r7)
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r2 = r3.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            r4.add(r2)
            goto L17
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.a.e():void");
    }

    @Override // w.a
    public void a(a.InterfaceC0732a interfaceC0732a) {
        this.f53253b.add(interfaceC0732a);
    }

    @Override // w.a
    public String b(String str) {
        if (!this.f53254c.containsKey(str)) {
            return null;
        }
        for (String str2 : this.f53254c.get(str)) {
            for (s sVar : this.f53255d) {
                if (str2.equals(h.a(sVar).b())) {
                    return str2;
                }
            }
        }
        return null;
    }

    @Override // w.a
    public int c() {
        return this.f53257f;
    }

    @Override // w.a
    public void d(int i10) {
        if (i10 != this.f53257f) {
            for (a.InterfaceC0732a interfaceC0732a : this.f53253b) {
                interfaceC0732a.a(this.f53257f, i10);
            }
        }
        if (this.f53257f == 2 && i10 != 2) {
            this.f53255d.clear();
        }
        this.f53257f = i10;
    }
}
