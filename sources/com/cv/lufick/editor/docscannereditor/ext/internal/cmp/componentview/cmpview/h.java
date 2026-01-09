package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.content.Context;
import android.view.View;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn.OkBtn;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l f14312a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f14313b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OkBtn f14314c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ com.cv.lufick.common.model.p f14315d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ m7.f f14316e;

    public /* synthetic */ h(l lVar, Context context, OkBtn okBtn, com.cv.lufick.common.model.p pVar, m7.f fVar) {
        this.f14312a = lVar;
        this.f14313b = context;
        this.f14314c = okBtn;
        this.f14315d = pVar;
        this.f14316e = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f14312a.T(this.f14313b, this.f14314c, this.f14315d, this.f14316e, view);
    }
}
