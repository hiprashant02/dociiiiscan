package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
/* compiled from: ImageInputConfig.java */
/* loaded from: classes.dex */
public interface w0 extends w1 {

    /* renamed from: l  reason: collision with root package name */
    public static final Config.a<Integer> f3122l = Config.a.a("camerax.core.imageInput.inputFormat", Integer.TYPE);

    /* renamed from: m  reason: collision with root package name */
    public static final Config.a<androidx.camera.core.b0> f3123m = Config.a.a("camerax.core.imageInput.inputDynamicRange", androidx.camera.core.b0.class);

    default androidx.camera.core.b0 G() {
        return (androidx.camera.core.b0) androidx.core.util.i.g((androidx.camera.core.b0) g(f3123m, androidx.camera.core.b0.f2714c));
    }

    default int n() {
        return ((Integer) a(f3122l)).intValue();
    }
}
