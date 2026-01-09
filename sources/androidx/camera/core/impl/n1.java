package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
/* compiled from: OutputSurface.java */
/* loaded from: classes.dex */
public abstract class n1 {
    public static n1 a(Surface surface, Size size, int i10) {
        return new f(surface, size, i10);
    }

    public abstract int b();

    public abstract Size c();

    public abstract Surface d();
}
