package com.unity3d.mediation.rewarded;

import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayReward {

    /* renamed from: a  reason: collision with root package name */
    private final String f40981a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40982b;

    public LevelPlayReward(String name, int i10) {
        r.g(name, "name");
        this.f40981a = name;
        this.f40982b = i10;
    }

    public static /* synthetic */ LevelPlayReward copy$default(LevelPlayReward levelPlayReward, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = levelPlayReward.f40981a;
        }
        if ((i11 & 2) != 0) {
            i10 = levelPlayReward.f40982b;
        }
        return levelPlayReward.copy(str, i10);
    }

    public final String component1() {
        return this.f40981a;
    }

    public final int component2() {
        return this.f40982b;
    }

    public final LevelPlayReward copy(String name, int i10) {
        r.g(name, "name");
        return new LevelPlayReward(name, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayReward)) {
            return false;
        }
        LevelPlayReward levelPlayReward = (LevelPlayReward) obj;
        if (r.b(this.f40981a, levelPlayReward.f40981a) && this.f40982b == levelPlayReward.f40982b) {
            return true;
        }
        return false;
    }

    public final int getAmount() {
        return this.f40982b;
    }

    public final String getName() {
        return this.f40981a;
    }

    public int hashCode() {
        return (this.f40981a.hashCode() * 31) + Integer.hashCode(this.f40982b);
    }

    public String toString() {
        return "LevelPlayReward(name=" + this.f40981a + ", amount=" + this.f40982b + ')';
    }
}
