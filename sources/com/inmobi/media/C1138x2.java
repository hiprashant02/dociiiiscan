package com.inmobi.media;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.inmobi.media.C1138x2;
/* renamed from: com.inmobi.media.x2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1138x2 {

    /* renamed from: a  reason: collision with root package name */
    public final Ya f23098a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f23099b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f23100c;

    /* renamed from: d  reason: collision with root package name */
    public final InterfaceC0879f5 f23101d;

    public C1138x2(Ya renderView, boolean z10, boolean z11, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        this.f23098a = renderView;
        this.f23099b = z10;
        this.f23100c = z11;
        this.f23101d = interfaceC0879f5;
    }

    public final void a(final Nd insets) {
        Handler handler;
        kotlin.jvm.internal.r.g(insets, "insets");
        final ViewGroup viewGroup = (ViewGroup) this.f23098a.getRootView().findViewById(65534);
        if (viewGroup == null || (handler = viewGroup.getHandler()) == null) {
            return;
        }
        handler.post(new Runnable() { // from class: af.v7
            @Override // java.lang.Runnable
            public final void run() {
                C1138x2.a(C1138x2.this, viewGroup, insets);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
        if (r2 == null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(com.inmobi.media.C1138x2 r10, android.view.ViewGroup r11, com.inmobi.media.Nd r12) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1138x2.a(com.inmobi.media.x2, android.view.ViewGroup, com.inmobi.media.Nd):void");
    }

    public final xj.o a() {
        float f10 = N3.d().f21783c;
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: af.u7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C1138x2.a(C1138x2.this, view);
            }
        };
        int i10 = (int) (50 * f10);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i10, i10);
        layoutParams.addRule(11);
        return xj.u.a(onClickListener, layoutParams);
    }

    public static final void a(C1138x2 this$0, View view) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            this$0.f23098a.a();
        } catch (Exception unused) {
            I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
        }
    }
}
