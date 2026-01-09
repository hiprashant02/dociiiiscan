package com.ironsource;

import com.ironsource.xh;
/* loaded from: classes4.dex */
public final class mr implements xh, xh.a {

    /* renamed from: a  reason: collision with root package name */
    private lr f26144a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f26145b;

    @Override // com.ironsource.xh
    public fl a() {
        lr lrVar = this.f26144a;
        if (lrVar != null) {
            return new fl(lrVar);
        }
        return null;
    }

    @Override // com.ironsource.xh
    public uj b() {
        lr lrVar = this.f26144a;
        if (lrVar != null) {
            return new uj(lrVar);
        }
        return null;
    }

    @Override // com.ironsource.xh
    public boolean c() {
        return this.f26145b;
    }

    @Override // com.ironsource.xh.a
    public void d() {
        this.f26145b = true;
    }

    @Override // com.ironsource.xh.a
    public void a(lr sdkConfig) {
        kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
        this.f26144a = sdkConfig;
    }
}
