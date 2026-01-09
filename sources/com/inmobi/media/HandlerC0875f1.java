package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* renamed from: com.inmobi.media.f1  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC0875f1 extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public boolean f22445a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0875f1(Looper looper) {
        super(looper);
        kotlin.jvm.internal.r.g(looper, "looper");
        this.f22445a = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        boolean z10;
        kotlin.jvm.internal.r.g(msg, "msg");
        z10 = C0920i1.f22554c;
        if (z10) {
            return;
        }
        int i10 = msg.what;
        if (i10 == 1001 && this.f22445a) {
            this.f22445a = false;
            C0920i1.a(C0920i1.f22552a, false);
            kotlin.jvm.internal.r.f(C0920i1.b(), "access$getTAG$p(...)");
        } else if (i10 == 1002 && !this.f22445a) {
            this.f22445a = true;
            C0920i1.a(C0920i1.f22552a, true);
            kotlin.jvm.internal.r.f(C0920i1.b(), "access$getTAG$p(...)");
        }
    }
}
