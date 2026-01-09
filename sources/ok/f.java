package ok;

import kotlin.jvm.internal.r;
/* compiled from: Ranges.kt */
/* loaded from: classes5.dex */
class f {
    public static final void a(boolean z10, Number step) {
        r.g(step, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }
}
