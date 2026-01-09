package androidx.camera.camera2.internal;

import android.content.Context;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.impl.CameraInternal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: Camera2CameraFactory.java */
/* loaded from: classes.dex */
public final class x implements androidx.camera.core.impl.v {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2579a;

    /* renamed from: b  reason: collision with root package name */
    private final w.a f2580b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.camera.core.impl.e0 f2581c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.impl.d0 f2582d;

    /* renamed from: e  reason: collision with root package name */
    private final q.r0 f2583e;

    /* renamed from: f  reason: collision with root package name */
    private final List<String> f2584f;

    /* renamed from: g  reason: collision with root package name */
    private final g3 f2585g;

    /* renamed from: h  reason: collision with root package name */
    private final long f2586h;

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, s0> f2587i = new HashMap();

    public x(Context context, androidx.camera.core.impl.e0 e0Var, androidx.camera.core.u uVar, long j10) {
        this.f2579a = context;
        this.f2581c = e0Var;
        q.r0 b10 = q.r0.b(context, e0Var.c());
        this.f2583e = b10;
        this.f2585g = g3.c(context);
        this.f2584f = e(o2.b(this, uVar));
        u.a aVar = new u.a(b10);
        this.f2580b = aVar;
        androidx.camera.core.impl.d0 d0Var = new androidx.camera.core.impl.d0(aVar, 1);
        this.f2582d = d0Var;
        aVar.a(d0Var);
        this.f2586h = j10;
    }

    private List<String> e(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (!str.equals("0") && !str.equals("1")) {
                if (n2.a(this.f2583e, str)) {
                    arrayList.add(str);
                } else {
                    androidx.camera.core.n1.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                }
            } else {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Override // androidx.camera.core.impl.v
    public CameraInternal a(String str) {
        if (this.f2584f.contains(str)) {
            return new Camera2CameraImpl(this.f2579a, this.f2583e, str, f(str), this.f2580b, this.f2582d, this.f2581c.b(), this.f2581c.c(), this.f2585g, this.f2586h);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // androidx.camera.core.impl.v
    public Set<String> b() {
        return new LinkedHashSet(this.f2584f);
    }

    @Override // androidx.camera.core.impl.v
    public w.a d() {
        return this.f2580b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s0 f(String str) {
        try {
            s0 s0Var = this.f2587i.get(str);
            if (s0Var == null) {
                s0 s0Var2 = new s0(str, this.f2583e);
                this.f2587i.put(str, s0Var2);
                return s0Var2;
            }
            return s0Var;
        } catch (CameraAccessExceptionCompat e10) {
            throw q2.a(e10);
        }
    }

    @Override // androidx.camera.core.impl.v
    /* renamed from: g */
    public q.r0 c() {
        return this.f2583e;
    }
}
