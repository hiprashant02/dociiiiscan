package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.j;
/* compiled from: StreamSpec.java */
/* loaded from: classes.dex */
public abstract class f2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Range<Integer> f2931a = new Range<>(0, 0);

    /* compiled from: StreamSpec.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract f2 a();

        public abstract a b(androidx.camera.core.b0 b0Var);

        public abstract a c(Range<Integer> range);

        public abstract a d(Config config);

        public abstract a e(Size size);

        public abstract a f(boolean z10);
    }

    public static a a(Size size) {
        return new j.b().e(size).c(f2931a).b(androidx.camera.core.b0.f2715d).f(false);
    }

    public abstract androidx.camera.core.b0 b();

    public abstract Range<Integer> c();

    public abstract Config d();

    public abstract Size e();

    public abstract boolean f();

    public abstract a g();
}
