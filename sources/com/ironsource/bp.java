package com.ironsource;

import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes4.dex */
public final class bp implements zf {

    /* renamed from: a  reason: collision with root package name */
    private final g8 f23755a;

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, Long> f23756b;

    public bp(g8 storage) {
        kotlin.jvm.internal.r.g(storage, "storage");
        this.f23755a = storage;
        this.f23756b = new ConcurrentHashMap<>();
    }

    @Override // com.ironsource.zf
    public Long a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        Long l10 = this.f23756b.get(identifier);
        if (l10 != null) {
            return l10;
        }
        Long b10 = this.f23755a.b(identifier);
        if (b10 != null) {
            long longValue = b10.longValue();
            this.f23756b.put(identifier, Long.valueOf(longValue));
            return Long.valueOf(longValue);
        }
        return null;
    }

    @Override // com.ironsource.zf
    public void a(long j10, String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f23756b.put(identifier, Long.valueOf(j10));
        this.f23755a.b(identifier, j10);
    }
}
