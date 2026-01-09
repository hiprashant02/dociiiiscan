package androidx.camera.core.impl;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.List;
/* compiled from: ImageOutputConfig.java */
/* loaded from: classes.dex */
public interface x0 extends w1 {

    /* renamed from: n  reason: collision with root package name */
    public static final Config.a<Integer> f3124n = Config.a.a("camerax.core.imageOutput.targetAspectRatio", androidx.camera.core.e.class);

    /* renamed from: o  reason: collision with root package name */
    public static final Config.a<Integer> f3125o;

    /* renamed from: p  reason: collision with root package name */
    public static final Config.a<Integer> f3126p;

    /* renamed from: q  reason: collision with root package name */
    public static final Config.a<Integer> f3127q;

    /* renamed from: r  reason: collision with root package name */
    public static final Config.a<Size> f3128r;

    /* renamed from: s  reason: collision with root package name */
    public static final Config.a<Size> f3129s;

    /* renamed from: t  reason: collision with root package name */
    public static final Config.a<Size> f3130t;

    /* renamed from: u  reason: collision with root package name */
    public static final Config.a<List<Pair<Integer, Size[]>>> f3131u;

    /* renamed from: v  reason: collision with root package name */
    public static final Config.a<i0.c> f3132v;

    /* renamed from: w  reason: collision with root package name */
    public static final Config.a<List<Size>> f3133w;

    /* compiled from: ImageOutputConfig.java */
    /* loaded from: classes.dex */
    public interface a<B> {
        B b(int i10);

        B c(Size size);
    }

    static {
        Class cls = Integer.TYPE;
        f3125o = Config.a.a("camerax.core.imageOutput.targetRotation", cls);
        f3126p = Config.a.a("camerax.core.imageOutput.appTargetRotation", cls);
        f3127q = Config.a.a("camerax.core.imageOutput.mirrorMode", cls);
        f3128r = Config.a.a("camerax.core.imageOutput.targetResolution", Size.class);
        f3129s = Config.a.a("camerax.core.imageOutput.defaultResolution", Size.class);
        f3130t = Config.a.a("camerax.core.imageOutput.maxResolution", Size.class);
        f3131u = Config.a.a("camerax.core.imageOutput.supportedResolutions", List.class);
        f3132v = Config.a.a("camerax.core.imageOutput.resolutionSelector", i0.c.class);
        f3133w = Config.a.a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    static void w(x0 x0Var) {
        boolean z10;
        boolean z11 = x0Var.z();
        if (x0Var.M(null) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z11 && z10) {
            throw new IllegalArgumentException("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        }
        if (x0Var.P(null) != null) {
            if (z11 || z10) {
                throw new IllegalArgumentException("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int C() {
        return ((Integer) a(f3124n)).intValue();
    }

    default int E(int i10) {
        return ((Integer) g(f3125o, Integer.valueOf(i10))).intValue();
    }

    default List<Size> H(List<Size> list) {
        List list2 = (List) g(f3133w, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    default Size I(Size size) {
        return (Size) g(f3129s, size);
    }

    default Size M(Size size) {
        return (Size) g(f3128r, size);
    }

    default i0.c P(i0.c cVar) {
        return (i0.c) g(f3132v, cVar);
    }

    default int W(int i10) {
        return ((Integer) g(f3127q, Integer.valueOf(i10))).intValue();
    }

    default Size i(Size size) {
        return (Size) g(f3130t, size);
    }

    default List<Pair<Integer, Size[]>> k(List<Pair<Integer, Size[]>> list) {
        return (List) g(f3131u, list);
    }

    default i0.c l() {
        return (i0.c) a(f3132v);
    }

    default int t(int i10) {
        return ((Integer) g(f3126p, Integer.valueOf(i10))).intValue();
    }

    default boolean z() {
        return b(f3124n);
    }
}
