package com.ironsource;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
/* loaded from: classes4.dex */
public final class w6 extends FrameLayout {

    /* renamed from: a */
    private final sv f28209a;

    /* loaded from: classes4.dex */
    public static final class a implements sv {
        a() {
            w6.this = r1;
        }

        public static final void a(View this_apply) {
            kotlin.jvm.internal.r.g(this_apply, "$this_apply");
            this_apply.setEnabled(false);
            this_apply.setClickable(false);
        }

        public static final void c(w2 adTools, long j10) {
            kotlin.jvm.internal.r.g(adTools, "$adTools");
            adTools.d(new x10(adTools, j10));
        }

        public static final void d(w2 adTools, long j10) {
            kotlin.jvm.internal.r.g(adTools, "$adTools");
            adTools.e().h().a(j10);
        }

        public static final void b(w2 adTools, long j10) {
            kotlin.jvm.internal.r.g(adTools, "$adTools");
            adTools.e().h().a(true, j10);
        }

        @Override // com.ironsource.sv
        public void a(View view, FrameLayout.LayoutParams layoutParams, w2 adTools) {
            kotlin.jvm.internal.r.g(view, "view");
            kotlin.jvm.internal.r.g(layoutParams, "layoutParams");
            kotlin.jvm.internal.r.g(adTools, "adTools");
            View childAt = w6.this.getChildAt(0);
            long e10 = nm.f26352r.d().d().e();
            if (e10 <= 0) {
                w6.this.removeView(childAt);
                w6.this.addView(view, layoutParams);
                adTools.d(new s10(adTools, e10));
                return;
            }
            adTools.d(new t10(adTools, e10));
            view.setAlpha(0.0f);
            w6.this.addView(view, layoutParams);
            if (childAt != null) {
                childAt.animate().alpha(0.0f).setDuration(e10).withStartAction(new u10(childAt)).withEndAction(new v10(w6.this, childAt, childAt)).start();
            }
            view.animate().alpha(1.0f).setDuration(e10).withEndAction(new w10(adTools, e10)).start();
        }

        public static final void a(w2 adTools, long j10) {
            kotlin.jvm.internal.r.g(adTools, "$adTools");
            adTools.e().h().a(false, j10);
        }

        public static final void a(w6 this$0, View view, View this_apply) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            kotlin.jvm.internal.r.g(this_apply, "$this_apply");
            this$0.removeView(view);
            this_apply.setEnabled(true);
            this_apply.setClickable(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
        this.f28209a = new a();
    }

    public final sv getViewBinder() {
        return this.f28209a;
    }
}
