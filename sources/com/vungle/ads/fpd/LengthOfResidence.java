package com.vungle.ads.fpd;

import kotlin.jvm.internal.j;
import ok.d;
/* compiled from: Demographic.kt */
/* loaded from: classes4.dex */
public enum LengthOfResidence {
    LESS_THAN_ONE_YEAR(0, new d(Integer.MIN_VALUE, 0)),
    ONE_TO_FIVE_YEARS(1, new d(1, 5)),
    SIX_TO_TEN_YEARS(2, new d(6, 10)),
    ELEVEN_TO_TWENTY_YEARS(3, new d(11, 20)),
    TWENTY_ONE_TO_THIRTY_YEARS(4, new d(21, 30)),
    THIRTY_ONE_TO_FORTY_YEARS(5, new d(31, 40)),
    FORTY_ONE_TO_FIFTY_YEARS(6, new d(41, 50)),
    FIFTY_ONE_TO_SIXTY_YEARS(7, new d(51, 60)),
    SIXTY_ONE_TO_SEVENTY_YEARS(8, new d(61, 70)),
    OVER_SEVENTY_ONE_YEARS(9, new d(71, Integer.MAX_VALUE));
    
    public static final a Companion = new a(null);

    /* renamed from: id  reason: collision with root package name */
    private final int f40996id;
    private final d range;

    /* compiled from: Demographic.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        public final LengthOfResidence fromYears$vungle_ads_release(int i10) {
            LengthOfResidence lengthOfResidence;
            boolean z10;
            LengthOfResidence[] values = LengthOfResidence.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    lengthOfResidence = values[i11];
                    d range = lengthOfResidence.getRange();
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
                    lengthOfResidence = null;
                    break;
                }
            }
            if (lengthOfResidence == null) {
                return LengthOfResidence.LESS_THAN_ONE_YEAR;
            }
            return lengthOfResidence;
        }
    }

    LengthOfResidence(int i10, d dVar) {
        this.f40996id = i10;
        this.range = dVar;
    }

    public final int getId() {
        return this.f40996id;
    }

    public final d getRange() {
        return this.range;
    }
}
