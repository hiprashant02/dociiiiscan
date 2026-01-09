package com.vungle.ads.fpd;

import kotlin.jvm.internal.j;
import ok.d;
/* compiled from: Demographic.kt */
/* loaded from: classes4.dex */
public enum AgeRange {
    AGE_18_20(1, new d(18, 20)),
    AGE_21_30(2, new d(21, 30)),
    AGE_31_40(3, new d(31, 40)),
    AGE_41_50(4, new d(41, 50)),
    AGE_51_60(5, new d(51, 60)),
    AGE_61_70(6, new d(61, 70)),
    AGE_71_75(7, new d(71, 75)),
    OTHERS(0, new d(Integer.MIN_VALUE, Integer.MAX_VALUE));
    
    public static final a Companion = new a(null);

    /* renamed from: id  reason: collision with root package name */
    private final int f40995id;
    private final d range;

    /* compiled from: Demographic.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final AgeRange fromAge$vungle_ads_release(int i10) {
            AgeRange ageRange;
            boolean z10;
            AgeRange[] values = AgeRange.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    ageRange = values[i11];
                    d range = ageRange.getRange();
                    int b10 = range.b();
                    if (i10 <= range.c() && b10 <= i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    ageRange = null;
                    break;
                }
            }
            if (ageRange == null) {
                return AgeRange.OTHERS;
            }
            return ageRange;
        }
    }

    AgeRange(int i10, d dVar) {
        this.f40995id = i10;
        this.range = dVar;
    }

    public final int getId() {
        return this.f40995id;
    }

    public final d getRange() {
        return this.range;
    }
}
