package com.cv.lufick.qrgenratorpro.history_fragment;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f15419a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f15420b;

    public /* synthetic */ e(long j10, String str) {
        this.f15419a = j10;
        this.f15420b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return HistoryFragment.r(this.f15419a, this.f15420b);
    }
}
