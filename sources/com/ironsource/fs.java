package com.ironsource;

import android.content.Context;
/* loaded from: classes4.dex */
public final class fs implements es {

    /* renamed from: a  reason: collision with root package name */
    private final zh f24409a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f24410a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final String f24411b = "sessionNumber";

        /* renamed from: c  reason: collision with root package name */
        public static final String f24412c = "firstSessionTimestamp";

        private a() {
        }
    }

    public fs() {
        this(null, 1, null);
    }

    @Override // com.ironsource.or
    public long a(Context context, long j10) {
        kotlin.jvm.internal.r.g(context, "context");
        return this.f24409a.b(context, "firstSessionTimestamp", j10);
    }

    @Override // com.ironsource.gs
    public int b(Context context, int i10) {
        kotlin.jvm.internal.r.g(context, "context");
        return this.f24409a.b(context, a.f24411b, i10);
    }

    public fs(zh sdkSharedPref) {
        kotlin.jvm.internal.r.g(sdkSharedPref, "sdkSharedPref");
        this.f24409a = sdkSharedPref;
    }

    @Override // com.ironsource.gs
    public void a(Context context, int i10) {
        kotlin.jvm.internal.r.g(context, "context");
        this.f24409a.a(context, a.f24411b, i10);
    }

    @Override // com.ironsource.or
    public void b(Context context, long j10) {
        kotlin.jvm.internal.r.g(context, "context");
        this.f24409a.a(context, "firstSessionTimestamp", j10);
    }

    public /* synthetic */ fs(zh zhVar, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? new hs() : zhVar);
    }
}
