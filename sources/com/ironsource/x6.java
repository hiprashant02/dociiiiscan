package com.ironsource;
/* loaded from: classes4.dex */
public interface x6 extends mm<Integer, Integer> {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f28337a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f28338b = 3009;

        /* renamed from: c  reason: collision with root package name */
        public static final int f28339c = 3008;

        private a() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f28340a = new b();

        /* renamed from: b  reason: collision with root package name */
        public static final int f28341b = 3002;

        /* renamed from: c  reason: collision with root package name */
        public static final int f28342c = 3005;

        /* renamed from: d  reason: collision with root package name */
        public static final int f28343d = 3300;

        /* renamed from: e  reason: collision with root package name */
        public static final int f28344e = 3503;

        /* renamed from: f  reason: collision with root package name */
        public static final int f28345f = 3504;

        private b() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements x6 {
        public Integer a(int i10) {
            int i11;
            if (i10 == 206) {
                i11 = 3503;
            } else if (i10 == 207) {
                i11 = b.f28345f;
            } else if (i10 == 405) {
                i11 = 3009;
            } else if (i10 != 406) {
                switch (i10) {
                    case 101:
                        i11 = 83500;
                        break;
                    case 102:
                        i11 = 83510;
                        break;
                    case 103:
                        i11 = d.f28353h;
                        break;
                    case 104:
                        i11 = 83300;
                        break;
                    default:
                        switch (i10) {
                            case 109:
                                i11 = 88002;
                                break;
                            case 110:
                                i11 = 83004;
                                break;
                            case 111:
                                break;
                            case 112:
                                i11 = 3305;
                                break;
                            default:
                                switch (i10) {
                                    case 201:
                                        i11 = 3002;
                                        break;
                                    case 202:
                                        i11 = 3005;
                                        break;
                                    case 203:
                                        i11 = 3300;
                                        break;
                                    default:
                                        throw new IllegalArgumentException("Unknown event code: " + i10);
                                }
                        }
                    case 105:
                        i11 = 83302;
                        break;
                }
            } else {
                i11 = 3008;
            }
            return Integer.valueOf(i11);
        }

        @Override // com.ironsource.mm
        public /* bridge */ /* synthetic */ Integer a(Integer num) {
            return a(num.intValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static final d f28346a = new d();

        /* renamed from: b  reason: collision with root package name */
        public static final int f28347b = 83500;

        /* renamed from: c  reason: collision with root package name */
        public static final int f28348c = 83510;

        /* renamed from: d  reason: collision with root package name */
        public static final int f28349d = 83300;

        /* renamed from: e  reason: collision with root package name */
        public static final int f28350e = 83302;

        /* renamed from: f  reason: collision with root package name */
        public static final int f28351f = 83004;

        /* renamed from: g  reason: collision with root package name */
        public static final int f28352g = 88002;

        /* renamed from: h  reason: collision with root package name */
        public static final int f28353h = 83301;

        /* renamed from: i  reason: collision with root package name */
        public static final int f28354i = 83302;

        /* renamed from: j  reason: collision with root package name */
        public static final int f28355j = 3305;

        private d() {
        }
    }
}
