package com.ironsource;
/* loaded from: classes4.dex */
public enum dt {
    LoadSuccess(0),
    ShowSuccess(1),
    ShowFailed(2),
    Destroyed(3),
    LoadRequest(-1);
    

    /* renamed from: a  reason: collision with root package name */
    private final int f24032a;

    dt(int i10) {
        this.f24032a = i10;
    }

    public final int b() {
        return this.f24032a;
    }
}
