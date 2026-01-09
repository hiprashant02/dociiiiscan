package com.inmobi.media;

import java.util.TimerTask;
/* renamed from: com.inmobi.media.xc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1148xc extends TimerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1162yc f23112a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte f23113b;

    public C1148xc(C1162yc c1162yc, byte b10) {
        this.f23112a = c1162yc;
        this.f23113b = b10;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f23112a.a(this.f23113b);
    }
}
