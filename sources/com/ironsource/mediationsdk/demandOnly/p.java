package com.ironsource.mediationsdk.demandOnly;

import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public interface p {

    /* loaded from: classes4.dex */
    public static class a implements p {

        /* renamed from: a  reason: collision with root package name */
        private final String f25652a;

        public a(String plumbus) {
            r.g(plumbus, "plumbus");
            this.f25652a = plumbus;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.p
        public String value() {
            return this.f25652a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends a {
        public b() {
            super("");
        }
    }

    String value();
}
