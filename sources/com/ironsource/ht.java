package com.ironsource;

import android.content.Context;
/* loaded from: classes4.dex */
public final class ht implements g8 {

    /* renamed from: d  reason: collision with root package name */
    public static final a f24710d = new a(null);

    /* renamed from: e  reason: collision with root package name */
    public static final int f24711e = -1;

    /* renamed from: f  reason: collision with root package name */
    public static final long f24712f = -1;

    /* renamed from: a  reason: collision with root package name */
    private final Context f24713a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24714b;

    /* renamed from: c  reason: collision with root package name */
    private final zh f24715c;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public ht(Context context, String baseName, zh sdkSharedPref) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(baseName, "baseName");
        kotlin.jvm.internal.r.g(sdkSharedPref, "sdkSharedPref");
        this.f24713a = context;
        this.f24714b = baseName;
        this.f24715c = sdkSharedPref;
    }

    private final Integer a(Integer num) {
        if (num != null && num.intValue() == -1) {
            return null;
        }
        return num;
    }

    @Override // com.ironsource.g8
    public Long b(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        return a(Long.valueOf(this.f24715c.b(this.f24713a, new jt(identifier, this.f24714b + ".pacing_last_show_time").a(), -1L)));
    }

    @Override // com.ironsource.g8
    public Integer c(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        return a(Integer.valueOf(this.f24715c.b(this.f24713a, new jt(identifier, this.f24714b + ".show_count_show_counter").a(), -1)));
    }

    public /* synthetic */ ht(Context context, String str, zh zhVar, int i10, kotlin.jvm.internal.j jVar) {
        this(context, str, (i10 & 4) != 0 ? new hs() : zhVar);
    }

    private final Long a(Long l10) {
        if (l10 != null && l10.longValue() == -1) {
            return null;
        }
        return l10;
    }

    @Override // com.ironsource.g8
    public void b(String identifier, long j10) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f24715c.a(this.f24713a, new jt(identifier, this.f24714b + ".pacing_last_show_time").a(), j10);
    }

    @Override // com.ironsource.g8
    public Long a(String identifier) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        return a(Long.valueOf(this.f24715c.b(this.f24713a, new jt(identifier, this.f24714b + ".show_count_threshold").a(), -1L)));
    }

    @Override // com.ironsource.g8
    public void a(String identifier, int i10) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f24715c.a(this.f24713a, new jt(identifier, this.f24714b + ".show_count_show_counter").a(), i10);
    }

    @Override // com.ironsource.g8
    public void a(String identifier, long j10) {
        kotlin.jvm.internal.r.g(identifier, "identifier");
        this.f24715c.a(this.f24713a, new jt(identifier, this.f24714b + ".show_count_threshold").a(), j10);
    }
}
