package com.ironsource;
/* loaded from: classes4.dex */
public enum m8 {
    Day("d", com.vungle.ads.internal.signals.b.TWENTY_FOUR_HOURS_MILLIS),
    Hour("h", 3600000),
    Second("s", 1000);
    

    /* renamed from: c  reason: collision with root package name */
    public static final a f25322c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f25327a;

    /* renamed from: b  reason: collision with root package name */
    private final long f25328b;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final m8 a(String str) {
            m8[] values;
            for (m8 m8Var : m8.values()) {
                if (kotlin.jvm.internal.r.b(m8Var.f25327a, str)) {
                    return m8Var;
                }
            }
            return null;
        }
    }

    m8(String str, long j10) {
        this.f25327a = str;
        this.f25328b = j10;
    }

    public static /* synthetic */ long a(m8 m8Var, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                num = 1;
            }
            return m8Var.a(num);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: inMilliseconds");
    }

    public final long a(Integer num) {
        return (num != null ? num.intValue() : 1) * this.f25328b;
    }
}
