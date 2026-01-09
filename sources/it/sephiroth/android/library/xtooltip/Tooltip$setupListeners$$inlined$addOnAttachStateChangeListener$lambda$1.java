package it.sephiroth.android.library.xtooltip;

import android.view.View;
import gp.a;
import jk.p;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: Tooltip.kt */
/* loaded from: classes5.dex */
final class Tooltip$setupListeners$$inlined$addOnAttachStateChangeListener$lambda$1 extends s implements p<View, View.OnAttachStateChangeListener, e0> {
    final /* synthetic */ Tooltip this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tooltip$setupListeners$$inlined$addOnAttachStateChangeListener$lambda$1(Tooltip tooltip) {
        super(2);
        this.this$0 = tooltip;
    }

    @Override // jk.p
    public /* bridge */ /* synthetic */ e0 invoke(View view, View.OnAttachStateChangeListener onAttachStateChangeListener) {
        invoke2(view, onAttachStateChangeListener);
        return e0.f54843a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(View view, View.OnAttachStateChangeListener listener) {
        r.h(listener, "listener");
        a.c("anchorView detached from parent", new Object[0]);
        if (view != null) {
            view.removeOnAttachStateChangeListener(listener);
        }
        this.this$0.dismiss();
    }
}
