package com.vungle.ads.fpd;

import com.ironsource.mediationsdk.demandOnly.e;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlin.jvm.internal.j;
import ok.d;
/* compiled from: Demographic.kt */
/* loaded from: classes4.dex */
public enum MonthlyHousingCosts {
    UNDER_500(0, new d(Integer.MIN_VALUE, 500)),
    FROM_500_TO_1000(1, new d(501, 1000)),
    FROM_1000_TO_1500(2, new d(1001, 1500)),
    FROM_1500_TO_2000(3, new d(1501, 2000)),
    FROM_2000_TO_2500(4, new d(2001, e.b.f25543p)),
    FROM_2500_TO_3000(5, new d(2501, 3000)),
    FROM_3000_TO_3500(6, new d(3001, IronSourceConstants.BN_AUCTION_REQUEST)),
    FROM_3500_TO_4000(7, new d(IronSourceConstants.BN_AUCTION_FAILED, 4000)),
    FROM_4000_TO_4500(8, new d(IronSourceConstants.NT_LOAD, IronSourceConstants.NT_AUCTION_REQUEST)),
    OVER_4500(9, new d(IronSourceConstants.NT_AUCTION_FAILED, Integer.MAX_VALUE));
    
    public static final a Companion = new a(null);

    /* renamed from: id  reason: collision with root package name */
    private final int f40998id;
    private final d range;

    /* compiled from: Demographic.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final MonthlyHousingCosts fromCost$vungle_ads_release(int i10) {
            MonthlyHousingCosts monthlyHousingCosts;
            boolean z10;
            MonthlyHousingCosts[] values = MonthlyHousingCosts.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    monthlyHousingCosts = values[i11];
                    d range = monthlyHousingCosts.getRange();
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
                    monthlyHousingCosts = null;
                    break;
                }
            }
            if (monthlyHousingCosts == null) {
                return MonthlyHousingCosts.UNDER_500;
            }
            return monthlyHousingCosts;
        }
    }

    MonthlyHousingCosts(int i10, d dVar) {
        this.f40998id = i10;
        this.range = dVar;
    }

    public final int getId() {
        return this.f40998id;
    }

    public final d getRange() {
        return this.range;
    }
}
