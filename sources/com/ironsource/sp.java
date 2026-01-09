package com.ironsource;

import com.unity3d.mediation.LevelPlay;
/* loaded from: classes4.dex */
public final class sp {

    /* renamed from: a  reason: collision with root package name */
    private final String f27641a;

    /* renamed from: b  reason: collision with root package name */
    private final LevelPlay.AdFormat f27642b;

    public sp(String placementName, LevelPlay.AdFormat adFormat) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        this.f27641a = placementName;
        this.f27642b = adFormat;
    }

    public final String a() {
        return this.f27641a + '_' + this.f27642b;
    }
}
