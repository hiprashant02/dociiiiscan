package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mm;
import com.ironsource.ob;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public interface o extends ob<String> {

    /* loaded from: classes4.dex */
    public static final class a implements o {

        /* renamed from: a  reason: collision with root package name */
        private final String f25651a;

        public a(String rowAdm) {
            r.g(rowAdm, "rowAdm");
            this.f25651a = rowAdm;
        }

        @Override // com.ironsource.ob
        /* renamed from: b */
        public String a() {
            return this.f25651a;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.o
        public <T> T a(mm<String, T> mapper) {
            r.g(mapper, "mapper");
            return mapper.a(this.f25651a);
        }
    }

    <T> T a(mm<String, T> mmVar);
}
