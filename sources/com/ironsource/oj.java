package com.ironsource;
/* loaded from: classes4.dex */
public interface oj extends mm<Integer, Integer> {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f26518a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f26519b = 2201;

        /* renamed from: c  reason: collision with root package name */
        public static final int f26520c = 2203;

        /* renamed from: d  reason: collision with root package name */
        public static final int f26521d = 2005;

        /* renamed from: e  reason: collision with root package name */
        public static final int f26522e = 2210;

        /* renamed from: f  reason: collision with root package name */
        public static final int f26523f = 2006;

        /* renamed from: g  reason: collision with root package name */
        public static final int f26524g = 2204;

        /* renamed from: h  reason: collision with root package name */
        public static final int f26525h = 2507;

        /* renamed from: i  reason: collision with root package name */
        public static final int f26526i = 2211;

        /* renamed from: j  reason: collision with root package name */
        public static final int f26527j = 2212;

        private a() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f26528a = new b();

        /* renamed from: b  reason: collision with root package name */
        public static final int f26529b = 2002;

        /* renamed from: c  reason: collision with root package name */
        public static final int f26530c = 2003;

        /* renamed from: d  reason: collision with root package name */
        public static final int f26531d = 2200;

        /* renamed from: e  reason: collision with root package name */
        public static final int f26532e = 2503;

        /* renamed from: f  reason: collision with root package name */
        public static final int f26533f = 2504;

        /* renamed from: g  reason: collision with root package name */
        public static final int f26534g = 2300;

        private b() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements oj {
        public Integer a(int i10) {
            int i11;
            if (i10 == 206) {
                i11 = 2503;
            } else if (i10 == 207) {
                i11 = b.f26533f;
            } else if (i10 == 401) {
                i11 = 2201;
            } else if (i10 == 410) {
                i11 = 2211;
            } else if (i10 != 411) {
                switch (i10) {
                    case 101:
                        i11 = 82500;
                        break;
                    case 102:
                        i11 = 82510;
                        break;
                    case 103:
                        i11 = 82301;
                        break;
                    case 104:
                        i11 = 82300;
                        break;
                    case 105:
                        i11 = 82002;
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
                                i11 = 82302;
                                break;
                            case 112:
                                i11 = d.f26544j;
                                break;
                            default:
                                switch (i10) {
                                    case 201:
                                        i11 = 2002;
                                        break;
                                    case 202:
                                        i11 = 2003;
                                        break;
                                    case 203:
                                        i11 = 2200;
                                        break;
                                    case 204:
                                        i11 = 2300;
                                        break;
                                    default:
                                        switch (i10) {
                                            case 403:
                                                i11 = 2203;
                                                break;
                                            case 404:
                                                i11 = 2005;
                                                break;
                                            case 405:
                                                i11 = 2210;
                                                break;
                                            case 406:
                                                i11 = 2006;
                                                break;
                                            case 407:
                                                i11 = 2204;
                                                break;
                                            case 408:
                                                i11 = 2507;
                                                break;
                                            default:
                                                throw new IllegalArgumentException("Unknown event code: " + i10);
                                        }
                                }
                        }
                }
            } else {
                i11 = 2212;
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
        public static final d f26535a = new d();

        /* renamed from: b  reason: collision with root package name */
        public static final int f26536b = 82500;

        /* renamed from: c  reason: collision with root package name */
        public static final int f26537c = 82510;

        /* renamed from: d  reason: collision with root package name */
        public static final int f26538d = 82300;

        /* renamed from: e  reason: collision with root package name */
        public static final int f26539e = 82002;

        /* renamed from: f  reason: collision with root package name */
        public static final int f26540f = 83004;

        /* renamed from: g  reason: collision with root package name */
        public static final int f26541g = 88002;

        /* renamed from: h  reason: collision with root package name */
        public static final int f26542h = 82301;

        /* renamed from: i  reason: collision with root package name */
        public static final int f26543i = 82302;

        /* renamed from: j  reason: collision with root package name */
        public static final int f26544j = 82076;

        private d() {
        }
    }
}
