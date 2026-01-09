package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import kotlin.jvm.internal.r;
/* compiled from: Bundle.kt */
/* loaded from: classes.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f4678a = new b();

    private b() {
    }

    public static final void a(Bundle bundle, String key, IBinder iBinder) {
        r.g(bundle, "bundle");
        r.g(key, "key");
        bundle.putBinder(key, iBinder);
    }
}
