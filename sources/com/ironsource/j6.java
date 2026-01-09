package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class j6 extends f1 {

    /* renamed from: f  reason: collision with root package name */
    private final LevelPlayAdSize f24920f;

    /* renamed from: g  reason: collision with root package name */
    private final Boolean f24921g;

    /* renamed from: h  reason: collision with root package name */
    private final Long f24922h;

    public j6() {
        this(mf.f26096a.a(), "", null, null, null, null, null, 124, null);
    }

    public final LevelPlayAdSize g() {
        return this.f24920f;
    }

    public final Boolean h() {
        return this.f24921g;
    }

    public final Long i() {
        return this.f24922h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(UUID adId, String adUnitId, Placement placement, LevelPlayAdSize adSize, Boolean bool, Long l10, fu fuVar) {
        super(IronSource.AD_UNIT.BANNER, adId, adUnitId, placement, fuVar);
        kotlin.jvm.internal.r.g(adId, "adId");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(adSize, "adSize");
        this.f24920f = adSize;
        this.f24921g = bool;
        this.f24922h = l10;
    }

    public /* synthetic */ j6(UUID uuid, String str, Placement placement, LevelPlayAdSize levelPlayAdSize, Boolean bool, Long l10, fu fuVar, int i10, kotlin.jvm.internal.j jVar) {
        this(uuid, str, (i10 & 4) != 0 ? null : placement, (i10 & 8) != 0 ? LevelPlayAdSize.BANNER : levelPlayAdSize, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : l10, (i10 & 64) != 0 ? null : fuVar);
    }
}
