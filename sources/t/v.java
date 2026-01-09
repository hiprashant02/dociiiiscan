package t;

import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.core.impl.v1;
/* compiled from: SessionResetPolicy.java */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52768a;

    public v(v1 v1Var) {
        this.f52768a = v1Var.a(Preview3AThreadCrashQuirk.class);
    }

    public boolean a() {
        return this.f52768a;
    }
}
