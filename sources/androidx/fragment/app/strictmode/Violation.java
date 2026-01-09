package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.r;
/* compiled from: Violation.kt */
/* loaded from: classes.dex */
public abstract class Violation extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f5578a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Violation(Fragment fragment, String str) {
        super(str);
        r.g(fragment, "fragment");
        this.f5578a = fragment;
    }

    public final Fragment a() {
        return this.f5578a;
    }
}
