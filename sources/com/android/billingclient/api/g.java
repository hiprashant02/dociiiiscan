package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzai;
import java.util.HashSet;
import java.util.List;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final zzai f8576a;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private zzai f8577a;

        /* synthetic */ a(s2.d0 d0Var) {
        }

        public g a() {
            return new g(this, null);
        }

        public a b(List<b> list) {
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                for (b bVar : list) {
                    if (!"play_pass_subs".equals(bVar.c())) {
                        hashSet.add(bVar.c());
                    }
                }
                if (hashSet.size() <= 1) {
                    this.f8577a = zzai.zzj(list);
                    return this;
                }
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            throw new IllegalArgumentException("Product list cannot be empty.");
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f8578a;

        /* renamed from: b  reason: collision with root package name */
        private final String f8579b;

        /* compiled from: com.android.billingclient:billing@@7.0.0 */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f8580a;

            /* renamed from: b  reason: collision with root package name */
            private String f8581b;

            /* synthetic */ a(s2.e0 e0Var) {
            }

            public b a() {
                if (!"first_party".equals(this.f8581b)) {
                    if (this.f8580a != null) {
                        if (this.f8581b != null) {
                            return new b(this, null);
                        }
                        throw new IllegalArgumentException("Product type must be provided.");
                    }
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
            }

            public a b(String str) {
                this.f8580a = str;
                return this;
            }

            public a c(String str) {
                this.f8581b = str;
                return this;
            }
        }

        /* synthetic */ b(a aVar, s2.f0 f0Var) {
            this.f8578a = aVar.f8580a;
            this.f8579b = aVar.f8581b;
        }

        public static a a() {
            return new a(null);
        }

        public final String b() {
            return this.f8578a;
        }

        public final String c() {
            return this.f8579b;
        }
    }

    /* synthetic */ g(a aVar, s2.g0 g0Var) {
        this.f8576a = aVar.f8577a;
    }

    public static a a() {
        return new a(null);
    }

    public final zzai b() {
        return this.f8576a;
    }

    public final String c() {
        return ((b) this.f8576a.get(0)).c();
    }
}
