package com.vungle.ads.internal.session;

import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f41073a;

    public /* synthetic */ c(d dVar) {
        this.f41073a = dVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        List m81readUnclosedAdFromFile$lambda4;
        m81readUnclosedAdFromFile$lambda4 = d.m81readUnclosedAdFromFile$lambda4(this.f41073a);
        return m81readUnclosedAdFromFile$lambda4;
    }
}
