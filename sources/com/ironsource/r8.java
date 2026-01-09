package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public class r8 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f26928a = true;

    /* renamed from: b  reason: collision with root package name */
    private IronSourceError f26929b = null;

    public IronSourceError a() {
        return this.f26929b;
    }

    public boolean b() {
        return this.f26928a;
    }

    public void c() {
        this.f26928a = true;
        this.f26929b = null;
    }

    public String toString() {
        StringBuilder sb2;
        if (b()) {
            sb2 = new StringBuilder();
            sb2.append("valid:");
            sb2.append(this.f26928a);
        } else {
            sb2 = new StringBuilder();
            sb2.append("valid:");
            sb2.append(this.f26928a);
            sb2.append(", IronSourceError:");
            sb2.append(this.f26929b);
        }
        return sb2.toString();
    }

    public void a(IronSourceError ironSourceError) {
        this.f26928a = false;
        this.f26929b = ironSourceError;
    }
}
