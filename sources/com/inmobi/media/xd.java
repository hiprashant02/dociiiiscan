package com.inmobi.media;

import com.inmobi.media.xd;
import com.inmobi.media.yd;
/* loaded from: classes4.dex */
public final class xd extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ yd f23114a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(yd ydVar) {
        super(0);
        this.f23114a = ydVar;
    }

    public static final void a(yd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f23140c.post((td) this$0.f23148k.getValue());
    }

    @Override // jk.a
    /* renamed from: a */
    public final Runnable invoke() {
        final yd ydVar = this.f23114a;
        return new Runnable() { // from class: af.w7
            @Override // java.lang.Runnable
            public final void run() {
                xd.a(yd.this);
            }
        };
    }
}
