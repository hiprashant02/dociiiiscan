package com.ironsource;
/* loaded from: classes4.dex */
public interface ar extends mm<Integer, Integer> {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f23345a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f23346b = 1201;

        /* renamed from: c  reason: collision with root package name */
        public static final int f23347c = 1202;

        /* renamed from: d  reason: collision with root package name */
        public static final int f23348d = 1005;

        /* renamed from: e  reason: collision with root package name */
        public static final int f23349e = 1206;

        /* renamed from: f  reason: collision with root package name */
        public static final int f23350f = 1006;

        /* renamed from: g  reason: collision with root package name */
        public static final int f23351g = 1203;

        /* renamed from: h  reason: collision with root package name */
        public static final int f23352h = 1507;

        /* renamed from: i  reason: collision with root package name */
        public static final int f23353i = 1010;

        /* renamed from: j  reason: collision with root package name */
        public static final int f23354j = 1210;

        /* renamed from: k  reason: collision with root package name */
        public static final int f23355k = 1211;

        private a() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f23356a = new b();

        private b() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public static final c f23357a = new c();

        /* renamed from: b  reason: collision with root package name */
        public static final int f23358b = 1001;

        /* renamed from: c  reason: collision with root package name */
        public static final int f23359c = 1002;

        /* renamed from: d  reason: collision with root package name */
        public static final int f23360d = 1200;

        /* renamed from: e  reason: collision with root package name */
        public static final int f23361e = 1301;

        /* renamed from: f  reason: collision with root package name */
        public static final int f23362f = 1503;

        /* renamed from: g  reason: collision with root package name */
        public static final int f23363g = 1504;

        private c() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements ar {
        public Integer a(int i10) {
            int i11;
            if (i10 == 206) {
                i11 = 1503;
            } else if (i10 == 207) {
                i11 = c.f23363g;
            } else if (i10 != 401) {
                switch (i10) {
                    case 101:
                        i11 = 81500;
                        break;
                    case 102:
                        i11 = 81510;
                        break;
                    case 103:
                        i11 = 81301;
                        break;
                    case 104:
                        i11 = 81300;
                        break;
                    case 105:
                        i11 = 81002;
                        break;
                    default:
                        switch (i10) {
                            case 109:
                                i11 = 88002;
                                break;
                            case 110:
                                i11 = 83003;
                                break;
                            case 111:
                                i11 = 81302;
                                break;
                            case 112:
                                i11 = e.f23373j;
                                break;
                            default:
                                switch (i10) {
                                    case 201:
                                        i11 = 1001;
                                        break;
                                    case 202:
                                        i11 = 1002;
                                        break;
                                    case 203:
                                        i11 = 1200;
                                        break;
                                    case 204:
                                        i11 = 1301;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 403:
                                                i11 = 1202;
                                                break;
                                            case 404:
                                                i11 = 1005;
                                                break;
                                            case 405:
                                                i11 = 1206;
                                                break;
                                            case 406:
                                                i11 = 1006;
                                                break;
                                            case 407:
                                                i11 = 1203;
                                                break;
                                            case 408:
                                                i11 = 1507;
                                                break;
                                            case 409:
                                                i11 = 1010;
                                                break;
                                            case 410:
                                                i11 = 1210;
                                                break;
                                            case 411:
                                                i11 = 1211;
                                                break;
                                            default:
                                                throw new IllegalArgumentException("Unknown event code: " + i10);
                                        }
                                }
                        }
                }
            } else {
                i11 = 1201;
            }
            return Integer.valueOf(i11);
        }

        @Override // com.ironsource.mm
        public /* bridge */ /* synthetic */ Integer a(Integer num) {
            return a(num.intValue());
        }
    }

    /* loaded from: classes4.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public static final e f23364a = new e();

        /* renamed from: b  reason: collision with root package name */
        public static final int f23365b = 81500;

        /* renamed from: c  reason: collision with root package name */
        public static final int f23366c = 81510;

        /* renamed from: d  reason: collision with root package name */
        public static final int f23367d = 81301;

        /* renamed from: e  reason: collision with root package name */
        public static final int f23368e = 81300;

        /* renamed from: f  reason: collision with root package name */
        public static final int f23369f = 81002;

        /* renamed from: g  reason: collision with root package name */
        public static final int f23370g = 88002;

        /* renamed from: h  reason: collision with root package name */
        public static final int f23371h = 83003;

        /* renamed from: i  reason: collision with root package name */
        public static final int f23372i = 81302;

        /* renamed from: j  reason: collision with root package name */
        public static final int f23373j = 81077;

        private e() {
        }
    }
}
