package com.vungle.ads.fpd;

import kotlin.jvm.internal.j;
import ok.d;
/* compiled from: Demographic.kt */
/* loaded from: classes4.dex */
public enum MedianHomeValueUSD {
    UNDER_100K(0, new d(Integer.MIN_VALUE, 100000)),
    FROM_100K_TO_300K(1, new d(100001, 300000)),
    FROM_300K_TO_500K(2, new d(300001, 500000)),
    FROM_500K_TO_700K(3, new d(500001, 700000)),
    FROM_700K_TO_900K(4, new d(700001, 900000)),
    FROM_900K_TO_1M1(5, new d(900001, 1100000)),
    FROM_1M1_TO_1M3(6, new d(1100001, 1300000)),
    FROM_1M3_TO_1M5(7, new d(1300001, 1500000)),
    FROM_1M5_TO_1M7(8, new d(1500001, 1700000)),
    OVER_1M7(9, new d(1700001, Integer.MAX_VALUE));
    
    public static final a Companion = new a(null);

    /* renamed from: id  reason: collision with root package name */
    private final int f40997id;
    private final d range;

    /* compiled from: Demographic.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final MedianHomeValueUSD fromPrice$vungle_ads_release(int i10) {
            MedianHomeValueUSD medianHomeValueUSD;
            boolean z10;
            MedianHomeValueUSD[] values = MedianHomeValueUSD.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    medianHomeValueUSD = values[i11];
                    d range = medianHomeValueUSD.getRange();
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
                    medianHomeValueUSD = null;
                    break;
                }
            }
            if (medianHomeValueUSD == null) {
                return MedianHomeValueUSD.UNDER_100K;
            }
            return medianHomeValueUSD;
        }
    }

    MedianHomeValueUSD(int i10, d dVar) {
        this.f40997id = i10;
        this.range = dVar;
    }

    public final int getId() {
        return this.f40997id;
    }

    public final d getRange() {
        return this.range;
    }
}
