package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
/* loaded from: classes4.dex */
public final class fu {

    /* renamed from: a  reason: collision with root package name */
    private final String f24416a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24417b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f24418c;

    /* renamed from: d  reason: collision with root package name */
    private final Boolean f24419d;

    public fu(String str, boolean z10, Boolean bool, String str2) {
        this.f24416a = str2;
        this.f24417b = str;
        this.f24418c = z10;
        this.f24419d = bool;
    }

    public final String a() {
        return this.f24416a;
    }

    public final boolean b() {
        return kotlin.jvm.internal.r.b(this.f24419d, Boolean.TRUE);
    }

    public /* synthetic */ fu(String str, boolean z10, Boolean bool, String str2, int i10, kotlin.jvm.internal.j jVar) {
        this(str, z10, (i10 & 4) != 0 ? Boolean.FALSE : bool, (i10 & 8) != 0 ? null : str2);
    }

    public final boolean a(NetworkSettings networkSettings, IronSource.AD_UNIT adUnit) {
        kotlin.jvm.internal.r.g(networkSettings, "networkSettings");
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        String str = this.f24417b;
        if (str == null || str.length() == 0) {
            return true;
        }
        mu muVar = mu.f26240a;
        return kotlin.jvm.internal.r.b(muVar.a(networkSettings), this.f24417b) && muVar.a(networkSettings, adUnit) == this.f24418c;
    }
}
