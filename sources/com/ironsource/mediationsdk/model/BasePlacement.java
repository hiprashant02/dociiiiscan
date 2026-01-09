package com.ironsource.mediationsdk.model;

import com.ironsource.mp;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public abstract class BasePlacement {

    /* renamed from: a  reason: collision with root package name */
    private final int f25800a;

    /* renamed from: b  reason: collision with root package name */
    private final String f25801b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f25802c;

    /* renamed from: d  reason: collision with root package name */
    private final mp f25803d;

    public BasePlacement(int i10, String placementName, boolean z10, mp mpVar) {
        r.g(placementName, "placementName");
        this.f25800a = i10;
        this.f25801b = placementName;
        this.f25802c = z10;
        this.f25803d = mpVar;
    }

    public final mp getPlacementAvailabilitySettings() {
        return this.f25803d;
    }

    public final int getPlacementId() {
        return this.f25800a;
    }

    public final String getPlacementName() {
        return this.f25801b;
    }

    public final boolean isDefault() {
        return this.f25802c;
    }

    public final boolean isPlacementId(int i10) {
        if (this.f25800a == i10) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "placement name: " + this.f25801b;
    }

    public /* synthetic */ BasePlacement(int i10, String str, boolean z10, mp mpVar, int i11, j jVar) {
        this((i11 & 1) != 0 ? 0 : i10, str, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? null : mpVar);
    }
}
