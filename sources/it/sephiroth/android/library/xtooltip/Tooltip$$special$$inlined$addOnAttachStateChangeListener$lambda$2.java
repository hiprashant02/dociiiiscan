package it.sephiroth.android.library.xtooltip;

import android.animation.ValueAnimator;
import android.view.View;
import jk.p;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Tooltip.kt */
/* loaded from: classes5.dex */
public final class Tooltip$$special$$inlined$addOnAttachStateChangeListener$lambda$2 extends s implements p<View, View.OnAttachStateChangeListener, e0> {
    final /* synthetic */ Tooltip $this_run$inlined;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip$$special$$inlined$addOnAttachStateChangeListener$lambda$2(Tooltip tooltip) {
        super(2);
        this.$this_run$inlined = tooltip;
    }

    @Override // jk.p
    public /* bridge */ /* synthetic */ e0 invoke(View view, View.OnAttachStateChangeListener onAttachStateChangeListener) {
        invoke2(view, onAttachStateChangeListener);
        return e0.f54843a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(View view, View.OnAttachStateChangeListener listener) {
        ValueAnimator valueAnimator;
        r.h(listener, "listener");
        if (view != null) {
            view.removeOnAttachStateChangeListener(listener);
        }
        valueAnimator = this.$this_run$inlined.mAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.$this_run$inlined.removeCallbacks();
    }
}
