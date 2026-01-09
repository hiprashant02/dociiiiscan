package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class lt implements fi {

    /* renamed from: a  reason: collision with root package name */
    private final g8 f25216a;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, Integer> f25217b;

    /* renamed from: c  reason: collision with root package name */
    private ConcurrentHashMap<String, Long> f25218c;

    public lt(g8 storage) {
        kotlin.jvm.internal.r.g(storage, "storage");
        this.f25216a = storage;
        this.f25217b = new ConcurrentHashMap<>();
        this.f25218c = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.fi
    public int a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        Integer num = this.f25217b.get(identifier);
        if (num != null) {
            return num.intValue();
        }
        Integer c10 = this.f25216a.c(identifier);
        if (c10 == null) {
            this.f25217b.put(identifier, 0);
            return 0;
        }
        int intValue = c10.intValue();
        this.f25217b.put(identifier, Integer.valueOf(intValue));
        return intValue;
    }

    @Override // com.ironsource.fi
    public Long b(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        Long l10 = this.f25218c.get(identifier);
        if (l10 != null) {
            return l10;
        }
        Long a10 = this.f25216a.a(identifier);
        if (a10 != null) {
            long longValue = a10.longValue();
            this.f25218c.put(identifier, Long.valueOf(longValue));
            return Long.valueOf(longValue);
        }
        return null;
    }

    @Override // com.ironsource.fi
    public void a(int i10, String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f25217b.put(identifier, Integer.valueOf(i10));
        this.f25216a.a(identifier, i10);
    }

    @Override // com.ironsource.fi
    public void a(long j10, String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f25218c.put(identifier, Long.valueOf(j10));
        this.f25216a.a(identifier, j10);
    }
}
