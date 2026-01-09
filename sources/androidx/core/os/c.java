package androidx.core.os;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import kotlin.jvm.internal.r;
/* compiled from: Bundle.kt */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f4679a = new c();

    private c() {
    }

    public static final void a(Bundle bundle, String key, Size size) {
        r.g(bundle, "bundle");
        r.g(key, "key");
        bundle.putSize(key, size);
    }

    public static final void b(Bundle bundle, String key, SizeF sizeF) {
        r.g(bundle, "bundle");
        r.g(key, "key");
        bundle.putSizeF(key, sizeF);
    }
}
