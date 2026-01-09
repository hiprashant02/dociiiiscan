package com.android.billingclient.api;

import android.text.TextUtils;
import com.android.billingclient.api.f;
import com.google.android.gms.internal.play_billing.zzaa;
import com.google.android.gms.internal.play_billing.zzai;
import java.util.ArrayList;
import java.util.List;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8492a;

    /* renamed from: b  reason: collision with root package name */
    private String f8493b;

    /* renamed from: c  reason: collision with root package name */
    private String f8494c;

    /* renamed from: d  reason: collision with root package name */
    private C0145c f8495d;

    /* renamed from: e  reason: collision with root package name */
    private zzai f8496e;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList f8497f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8498g;

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f8499a;

        /* renamed from: b  reason: collision with root package name */
        private String f8500b;

        /* renamed from: c  reason: collision with root package name */
        private List f8501c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList f8502d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f8503e;

        /* renamed from: f  reason: collision with root package name */
        private C0145c.a f8504f;

        /* synthetic */ a(s2.o oVar) {
            C0145c.a a10 = C0145c.a();
            C0145c.a.e(a10);
            this.f8504f = a10;
        }

        public c a() {
            boolean z10;
            boolean z11;
            ArrayList arrayList;
            zzai zzk;
            ArrayList arrayList2 = this.f8502d;
            boolean z12 = true;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
            List list = this.f8501c;
            if (list != null && !list.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z10 && !z11) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z10 && z11) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            if (z10) {
                if (!this.f8502d.contains(null)) {
                    if (this.f8502d.size() > 1) {
                        SkuDetails skuDetails = (SkuDetails) this.f8502d.get(0);
                        String b10 = skuDetails.b();
                        ArrayList arrayList3 = this.f8502d;
                        int size = arrayList3.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            SkuDetails skuDetails2 = (SkuDetails) arrayList3.get(i10);
                            if (!b10.equals("play_pass_subs") && !skuDetails2.b().equals("play_pass_subs") && !b10.equals(skuDetails2.b())) {
                                throw new IllegalArgumentException("SKUs should have the same type.");
                            }
                        }
                        String f10 = skuDetails.f();
                        ArrayList arrayList4 = this.f8502d;
                        int size2 = arrayList4.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            SkuDetails skuDetails3 = (SkuDetails) arrayList4.get(i11);
                            if (!b10.equals("play_pass_subs") && !skuDetails3.b().equals("play_pass_subs") && !f10.equals(skuDetails3.f())) {
                                throw new IllegalArgumentException("All SKUs must have the same package name.");
                            }
                        }
                    }
                } else {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
            } else {
                b bVar = (b) this.f8501c.get(0);
                for (int i12 = 0; i12 < this.f8501c.size(); i12++) {
                    b bVar2 = (b) this.f8501c.get(i12);
                    if (bVar2 != null) {
                        if (i12 != 0 && !bVar2.b().c().equals(bVar.b().c()) && !bVar2.b().c().equals("play_pass_subs")) {
                            throw new IllegalArgumentException("All products should have same ProductType.");
                        }
                    } else {
                        throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                    }
                }
                String e10 = bVar.b().e();
                for (b bVar3 : this.f8501c) {
                    if (!bVar.b().c().equals("play_pass_subs") && !bVar3.b().c().equals("play_pass_subs") && !e10.equals(bVar3.b().e())) {
                        throw new IllegalArgumentException("All products must have the same package name.");
                    }
                }
            }
            c cVar = new c(null);
            if ((!z10 || ((SkuDetails) this.f8502d.get(0)).f().isEmpty()) && (!z11 || ((b) this.f8501c.get(0)).b().e().isEmpty())) {
                z12 = false;
            }
            cVar.f8492a = z12;
            cVar.f8493b = this.f8499a;
            cVar.f8494c = this.f8500b;
            cVar.f8495d = this.f8504f.a();
            ArrayList arrayList5 = this.f8502d;
            if (arrayList5 != null) {
                arrayList = new ArrayList(arrayList5);
            } else {
                arrayList = new ArrayList();
            }
            cVar.f8497f = arrayList;
            cVar.f8498g = this.f8503e;
            List list2 = this.f8501c;
            if (list2 != null) {
                zzk = zzai.zzj(list2);
            } else {
                zzk = zzai.zzk();
            }
            cVar.f8496e = zzk;
            return cVar;
        }

        public a b(List<b> list) {
            this.f8501c = new ArrayList(list);
            return this;
        }

        public a c(C0145c c0145c) {
            this.f8504f = C0145c.c(c0145c);
            return this;
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final f f8505a;

        /* renamed from: b  reason: collision with root package name */
        private final String f8506b;

        /* compiled from: com.android.billingclient:billing@@7.0.0 */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private f f8507a;

            /* renamed from: b  reason: collision with root package name */
            private String f8508b;

            /* synthetic */ a(s2.p pVar) {
            }

            public b a() {
                zzaa.zzc(this.f8507a, "ProductDetails is required for constructing ProductDetailsParams.");
                if (this.f8507a.d() != null) {
                    zzaa.zzc(this.f8508b, "offerToken is required for constructing ProductDetailsParams for subscriptions.");
                }
                return new b(this, null);
            }

            public a b(String str) {
                if (!TextUtils.isEmpty(str)) {
                    this.f8508b = str;
                    return this;
                }
                throw new IllegalArgumentException("offerToken can not be empty");
            }

            public a c(f fVar) {
                this.f8507a = fVar;
                if (fVar.a() != null) {
                    fVar.a().getClass();
                    f.b a10 = fVar.a();
                    if (a10.c() != null) {
                        this.f8508b = a10.c();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, s2.q qVar) {
            this.f8505a = aVar.f8507a;
            this.f8506b = aVar.f8508b;
        }

        public static a a() {
            return new a(null);
        }

        public final f b() {
            return this.f8505a;
        }

        public final String c() {
            return this.f8506b;
        }
    }

    /* compiled from: com.android.billingclient:billing@@7.0.0 */
    /* renamed from: com.android.billingclient.api.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0145c {

        /* renamed from: a  reason: collision with root package name */
        private String f8509a;

        /* renamed from: b  reason: collision with root package name */
        private String f8510b;

        /* renamed from: c  reason: collision with root package name */
        private int f8511c = 0;

        /* compiled from: com.android.billingclient:billing@@7.0.0 */
        /* renamed from: com.android.billingclient.api.c$c$a */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f8512a;

            /* renamed from: b  reason: collision with root package name */
            private String f8513b;

            /* renamed from: c  reason: collision with root package name */
            private boolean f8514c;

            /* renamed from: d  reason: collision with root package name */
            private int f8515d = 0;

            /* synthetic */ a(s2.r rVar) {
            }

            static /* synthetic */ a e(a aVar) {
                aVar.f8514c = true;
                return aVar;
            }

            public C0145c a() {
                boolean z10;
                if (TextUtils.isEmpty(this.f8512a) && TextUtils.isEmpty(null)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                boolean isEmpty = true ^ TextUtils.isEmpty(this.f8513b);
                if (z10 && isEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f8514c && !z10 && !isEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                C0145c c0145c = new C0145c(null);
                c0145c.f8509a = this.f8512a;
                c0145c.f8511c = this.f8515d;
                c0145c.f8510b = this.f8513b;
                return c0145c;
            }

            public a b(String str) {
                this.f8512a = str;
                return this;
            }

            public a c(String str) {
                this.f8513b = str;
                return this;
            }

            public a d(int i10) {
                this.f8515d = i10;
                return this;
            }

            @Deprecated
            public final a f(String str) {
                this.f8512a = str;
                return this;
            }
        }

        /* synthetic */ C0145c(s2.s sVar) {
        }

        public static a a() {
            return new a(null);
        }

        static /* bridge */ /* synthetic */ a c(C0145c c0145c) {
            a a10 = a();
            a10.f(c0145c.f8509a);
            a10.d(c0145c.f8511c);
            a10.c(c0145c.f8510b);
            return a10;
        }

        final int b() {
            return this.f8511c;
        }

        final String d() {
            return this.f8509a;
        }

        final String e() {
            return this.f8510b;
        }
    }

    /* synthetic */ c(s2.u uVar) {
    }

    public static a a() {
        return new a(null);
    }

    public final int b() {
        return this.f8495d.b();
    }

    public final String c() {
        return this.f8493b;
    }

    public final String d() {
        return this.f8494c;
    }

    public final String e() {
        return this.f8495d.d();
    }

    public final String f() {
        return this.f8495d.e();
    }

    public final ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f8497f);
        return arrayList;
    }

    public final List h() {
        return this.f8496e;
    }

    public final boolean p() {
        return this.f8498g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean q() {
        if (this.f8493b == null && this.f8494c == null && this.f8495d.e() == null && this.f8495d.b() == 0 && !this.f8492a && !this.f8498g) {
            return false;
        }
        return true;
    }
}
