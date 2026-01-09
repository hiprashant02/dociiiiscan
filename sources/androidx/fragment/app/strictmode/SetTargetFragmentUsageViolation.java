package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.r;
/* compiled from: SetTargetFragmentUsageViolation.kt */
/* loaded from: classes.dex */
public final class SetTargetFragmentUsageViolation extends TargetFragmentUsageViolation {

    /* renamed from: b  reason: collision with root package name */
    private final Fragment f5575b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5576c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetTargetFragmentUsageViolation(Fragment fragment, Fragment targetFragment, int i10) {
        super(fragment, "Attempting to set target fragment " + targetFragment + " with request code " + i10 + " for fragment " + fragment);
        r.g(fragment, "fragment");
        r.g(targetFragment, "targetFragment");
        this.f5575b = targetFragment;
        this.f5576c = i10;
    }
}
