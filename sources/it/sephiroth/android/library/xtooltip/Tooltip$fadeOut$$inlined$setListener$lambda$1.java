package it.sephiroth.android.library.xtooltip;

import android.view.animation.Animation;
import jk.l;
import kotlin.jvm.internal.s;
import xj.e0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Tooltip.kt */
/* loaded from: classes5.dex */
public final class Tooltip$fadeOut$$inlined$setListener$lambda$1 extends s implements l<Animation, e0> {
    final /* synthetic */ Tooltip this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip$fadeOut$$inlined$setListener$lambda$1(Tooltip tooltip) {
        super(1);
        this.this$0 = tooltip;
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ e0 invoke(Animation animation) {
        invoke2(animation);
        return e0.f54843a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(Animation animation) {
        this.this$0.isVisible = false;
        this.this$0.removeCallbacks();
        this.this$0.dismiss();
    }
}
