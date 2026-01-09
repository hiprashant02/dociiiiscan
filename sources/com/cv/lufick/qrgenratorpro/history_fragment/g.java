package com.cv.lufick.qrgenratorpro.history_fragment;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f15423a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15424b;

    public /* synthetic */ g(long j10, String str) {
        this.f15423a = j10;
        this.f15424b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$renameQR$15;
        lambda$renameQR$15 = HistoryFragment.lambda$renameQR$15(this.f15423a, this.f15424b);
        return lambda$renameQR$15;
    }
}
