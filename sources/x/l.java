package x;

import java.util.List;
/* compiled from: CameraRequest.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private final List<androidx.camera.core.impl.g0> f54509a;

    /* renamed from: b  reason: collision with root package name */
    private final v0 f54510b;

    public l(List<androidx.camera.core.impl.g0> list, v0 v0Var) {
        this.f54509a = list;
        this.f54510b = v0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<androidx.camera.core.impl.g0> a() {
        return this.f54509a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.f54510b.isAborted();
    }
}
