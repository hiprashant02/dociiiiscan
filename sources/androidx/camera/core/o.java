package androidx.camera.core;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: CameraEffect.java */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: h  reason: collision with root package name */
    private static final List<Integer> f3221h = Arrays.asList(1, 2, 3, 7);

    /* renamed from: a  reason: collision with root package name */
    private final int f3222a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3223b;

    /* renamed from: c  reason: collision with root package name */
    private final int f3224c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f3225d;

    /* renamed from: e  reason: collision with root package name */
    private final j2 f3226e;

    /* renamed from: f  reason: collision with root package name */
    private final h1 f3227f;

    /* renamed from: g  reason: collision with root package name */
    private final androidx.core.util.a<Throwable> f3228g;

    public f0.r0 a() {
        return new f0.y0(this);
    }

    public androidx.core.util.a<Throwable> b() {
        return this.f3228g;
    }

    public Executor c() {
        return this.f3225d;
    }

    public h1 d() {
        return this.f3227f;
    }

    public int e() {
        return this.f3223b;
    }

    public j2 f() {
        return this.f3226e;
    }

    public int g() {
        return this.f3222a;
    }

    public int h() {
        return this.f3224c;
    }
}
