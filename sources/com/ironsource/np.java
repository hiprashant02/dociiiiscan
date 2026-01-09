package com.ironsource;

import com.ironsource.ag;
import com.unity3d.mediation.LevelPlay;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class np implements ag, ag.a {

    /* renamed from: a  reason: collision with root package name */
    private final j8 f26389a;

    /* renamed from: b  reason: collision with root package name */
    private final pa f26390b;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f26391a;

        static {
            int[] iArr = new int[n8.values().length];
            try {
                iArr[n8.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n8.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n8.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26391a = iArr;
        }
    }

    public np() {
        this(null, null, 3, null);
    }

    @Override // com.ironsource.ag
    public synchronized l8 a(String placementName, LevelPlay.AdFormat adFormat) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        String a10 = new sp(placementName, adFormat).a();
        l8 a11 = this.f26390b.a(a10);
        if (a11.d()) {
            return a11;
        }
        return this.f26389a.a(a10);
    }

    @Override // com.ironsource.ag.a
    public synchronized void b(String placementName, LevelPlay.AdFormat adFormat) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        String a10 = new sp(placementName, adFormat).a();
        if (!this.f26390b.a(a10).d()) {
            this.f26389a.b(a10);
        }
    }

    public np(j8 cappingService, pa deliveryHandler) {
        kotlin.jvm.internal.r.g(cappingService, "cappingService");
        kotlin.jvm.internal.r.g(deliveryHandler, "deliveryHandler");
        this.f26389a = cappingService;
        this.f26390b = deliveryHandler;
    }

    @Override // com.ironsource.ag.a
    public synchronized Object a(String placementName, LevelPlay.AdFormat adFormat, n8 cappingType, ef cappingConfig) {
        Object a10;
        kotlin.jvm.internal.r.g(placementName, "placementName");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(cappingType, "cappingType");
        kotlin.jvm.internal.r.g(cappingConfig, "cappingConfig");
        String a11 = new sp(placementName, adFormat).a();
        int i10 = a.f26391a[cappingType.ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            a10 = this.f26389a.a(a11, cappingType, cappingConfig);
        } else {
            a10 = this.f26390b.a(a11, cappingType, cappingConfig);
        }
        return a10;
    }

    public /* synthetic */ np(j8 j8Var, pa paVar, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? new j8(null, null, null, 7, null) : j8Var, (i10 & 2) != 0 ? new pa() : paVar);
    }
}
