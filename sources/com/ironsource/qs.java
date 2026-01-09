package com.ironsource;

import com.ironsource.ai;
/* loaded from: classes4.dex */
public class qs implements ai.b {

    /* renamed from: a  reason: collision with root package name */
    private String f26894a;

    /* renamed from: b  reason: collision with root package name */
    private int f26895b;

    public qs(String str, int i10) {
        this.f26894a = str;
        this.f26895b = i10;
    }

    @Override // com.ironsource.ai.b
    public int b() {
        return this.f26895b;
    }

    @Override // com.ironsource.ai.b
    public String c() {
        return this.f26894a;
    }
}
