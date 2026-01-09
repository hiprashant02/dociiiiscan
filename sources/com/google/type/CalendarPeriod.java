package com.google.type;

import com.google.protobuf.c0;
/* loaded from: classes2.dex */
public enum CalendarPeriod implements c0.c {
    CALENDAR_PERIOD_UNSPECIFIED(0),
    DAY(1),
    WEEK(2),
    FORTNIGHT(3),
    MONTH(4),
    QUARTER(5),
    HALF(6),
    YEAR(7),
    UNRECOGNIZED(-1);
    
    public static final int CALENDAR_PERIOD_UNSPECIFIED_VALUE = 0;
    public static final int DAY_VALUE = 1;
    public static final int FORTNIGHT_VALUE = 3;
    public static final int HALF_VALUE = 6;
    public static final int MONTH_VALUE = 4;
    public static final int QUARTER_VALUE = 5;
    public static final int WEEK_VALUE = 2;
    public static final int YEAR_VALUE = 7;
    private static final c0.d<CalendarPeriod> internalValueMap = new a();
    private final int value;

    /* loaded from: classes2.dex */
    class a implements c0.d<CalendarPeriod> {
        a() {
        }

        @Override // com.google.protobuf.c0.d
        /* renamed from: a */
        public CalendarPeriod findValueByNumber(int i10) {
            return CalendarPeriod.forNumber(i10);
        }
    }

    /* loaded from: classes2.dex */
    private static final class b implements c0.e {

        /* renamed from: a  reason: collision with root package name */
        static final c0.e f20329a = new b();

        private b() {
        }

        @Override // com.google.protobuf.c0.e
        public boolean isInRange(int i10) {
            if (CalendarPeriod.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    CalendarPeriod(int i10) {
        this.value = i10;
    }

    public static CalendarPeriod forNumber(int i10) {
        switch (i10) {
            case 0:
                return CALENDAR_PERIOD_UNSPECIFIED;
            case 1:
                return DAY;
            case 2:
                return WEEK;
            case 3:
                return FORTNIGHT;
            case 4:
                return MONTH;
            case 5:
                return QUARTER;
            case 6:
                return HALF;
            case 7:
                return YEAR;
            default:
                return null;
        }
    }

    public static c0.d<CalendarPeriod> internalGetValueMap() {
        return internalValueMap;
    }

    public static c0.e internalGetVerifier() {
        return b.f20329a;
    }

    @Override // com.google.protobuf.c0.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static CalendarPeriod valueOf(int i10) {
        return forNumber(i10);
    }
}
