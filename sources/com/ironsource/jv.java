package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
/* loaded from: classes4.dex */
public final class jv implements hv {

    /* renamed from: a  reason: collision with root package name */
    public static final jv f24973a = new jv();

    /* renamed from: b  reason: collision with root package name */
    private static final xj.j f24974b;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<String> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24975a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final String invoke() {
            try {
                Object invoke = Class.forName(iv.f24856a).getMethod(iv.f24857b, new Class[0]).invoke(null, new Object[0]);
                if (!(invoke instanceof String)) {
                    return null;
                }
                return (String) invoke;
            } catch (Throwable th2) {
                o9.d().a(th2);
                IronLog.INTERNAL.warning(th2.getMessage());
                return null;
            }
        }
    }

    static {
        xj.j a10;
        a10 = xj.l.a(a.f24975a);
        f24974b = a10;
    }

    private jv() {
    }

    @Override // com.ironsource.hv
    public String a() {
        return (String) f24974b.getValue();
    }
}
