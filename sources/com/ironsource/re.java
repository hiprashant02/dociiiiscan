package com.ironsource;
/* loaded from: classes4.dex */
public interface re {

    /* loaded from: classes4.dex */
    public static final class a implements re {

        /* renamed from: a  reason: collision with root package name */
        private final te f26937a;

        public a(te strategy) {
            kotlin.jvm.internal.r.g(strategy, "strategy");
            this.f26937a = strategy;
        }

        @Override // com.ironsource.re
        public String a() {
            return "WebView is unavailable";
        }

        @Override // com.ironsource.re
        public te b() {
            return this.f26937a;
        }

        public final te c() {
            return this.f26937a;
        }
    }

    String a();

    te b();
}
