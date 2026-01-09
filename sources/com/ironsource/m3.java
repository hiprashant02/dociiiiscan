package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ironsourceads.AdSize;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class m3 {

    /* renamed from: a  reason: collision with root package name */
    public static final m3 f25253a = new m3();

    /* loaded from: classes4.dex */
    public static final class a implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final IronSource.AD_UNIT f25254a;

        public a(IronSource.AD_UNIT value) {
            kotlin.jvm.internal.r.g(value, "value");
            this.f25254a = value;
        }

        public static /* synthetic */ a a(a aVar, IronSource.AD_UNIT ad_unit, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                ad_unit = aVar.f25254a;
            }
            return aVar.a(ad_unit);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f25254a == ((a) obj).f25254a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25254a.hashCode();
        }

        public String toString() {
            return "AdFormatEntity(value=" + this.f25254a + ')';
        }

        public final a a(IronSource.AD_UNIT value) {
            kotlin.jvm.internal.r.g(value, "value");
            return new a(value);
        }

        private final IronSource.AD_UNIT a() {
            return this.f25254a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("adUnit", Integer.valueOf(wt.b(this.f25254a)));
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25255a;

        public b(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            this.f25255a = value;
        }

        public static /* synthetic */ b a(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f25255a;
            }
            return bVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && kotlin.jvm.internal.r.b(this.f25255a, ((b) obj).f25255a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25255a.hashCode();
        }

        public String toString() {
            return "AdIdentifier(value=" + this.f25255a + ')';
        }

        public final b a(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            return new b(value);
        }

        private final String a() {
            return this.f25255a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_IRONSOURCE_AD_OBJECT_ID, this.f25255a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final AdSize f25256a;

        public c(AdSize size) {
            kotlin.jvm.internal.r.g(size, "size");
            this.f25256a = size;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            int i10;
            kotlin.jvm.internal.r.g(bundle, "bundle");
            String sizeDescription = this.f25256a.getSizeDescription();
            int hashCode = sizeDescription.hashCode();
            if (hashCode != -96588539) {
                if (hashCode != 72205083) {
                    if (hashCode != 446888797) {
                        if (hashCode == 1951953708 && sizeDescription.equals(com.ironsource.mediationsdk.l.f25738a)) {
                            i10 = 1;
                        }
                        i10 = 0;
                    } else {
                        if (sizeDescription.equals(com.ironsource.mediationsdk.l.f25741d)) {
                            i10 = 4;
                        }
                        i10 = 0;
                    }
                } else {
                    if (sizeDescription.equals(com.ironsource.mediationsdk.l.f25739b)) {
                        i10 = 2;
                    }
                    i10 = 0;
                }
            } else {
                if (sizeDescription.equals(com.ironsource.mediationsdk.l.f25744g)) {
                    i10 = 3;
                }
                i10 = 0;
            }
            bundle.put(com.ironsource.mediationsdk.l.f25745h, Integer.valueOf(i10));
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25257a;

        public d(String auctionId) {
            kotlin.jvm.internal.r.g(auctionId, "auctionId");
            this.f25257a = auctionId;
        }

        public static /* synthetic */ d a(d dVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dVar.f25257a;
            }
            return dVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && kotlin.jvm.internal.r.b(this.f25257a, ((d) obj).f25257a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25257a.hashCode();
        }

        public String toString() {
            return "AuctionId(auctionId=" + this.f25257a + ')';
        }

        public final d a(String auctionId) {
            kotlin.jvm.internal.r.g(auctionId, "auctionId");
            return new d(auctionId);
        }

        private final String a() {
            return this.f25257a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("auctionId", this.f25257a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25258a;

        public e(int i10) {
            this.f25258a = i10;
        }

        private final int a() {
            return this.f25258a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && this.f25258a == ((e) obj).f25258a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25258a);
        }

        public String toString() {
            return "DemandOnly(value=" + this.f25258a + ')';
        }

        public final e a(int i10) {
            return new e(i10);
        }

        public static /* synthetic */ e a(e eVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = eVar.f25258a;
            }
            return eVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_DEMAND_ONLY, Integer.valueOf(this.f25258a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class f implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final long f25259a;

        public f(long j10) {
            this.f25259a = j10;
        }

        private final long a() {
            return this.f25259a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof f) && this.f25259a == ((f) obj).f25259a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Long.hashCode(this.f25259a);
        }

        public String toString() {
            return "Duration(duration=" + this.f25259a + ')';
        }

        public final f a(long j10) {
            return new f(j10);
        }

        public static /* synthetic */ f a(f fVar, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = fVar.f25259a;
            }
            return fVar.a(j10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.f25259a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25260a;

        public g(String dynamicSourceId) {
            kotlin.jvm.internal.r.g(dynamicSourceId, "dynamicSourceId");
            this.f25260a = dynamicSourceId;
        }

        public static /* synthetic */ g a(g gVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = gVar.f25260a;
            }
            return gVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && kotlin.jvm.internal.r.b(this.f25260a, ((g) obj).f25260a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25260a.hashCode();
        }

        public String toString() {
            return "DynamicDemandSourceId(dynamicSourceId=" + this.f25260a + ')';
        }

        public final g a(String dynamicSourceId) {
            kotlin.jvm.internal.r.g(dynamicSourceId, "dynamicSourceId");
            return new g(dynamicSourceId);
        }

        private final String a() {
            return this.f25260a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("dynamicDemandSource", this.f25260a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class h implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25261a;

        public h(String sourceId) {
            kotlin.jvm.internal.r.g(sourceId, "sourceId");
            this.f25261a = sourceId;
        }

        public static /* synthetic */ h a(h hVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = hVar.f25261a;
            }
            return hVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof h) && kotlin.jvm.internal.r.b(this.f25261a, ((h) obj).f25261a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25261a.hashCode();
        }

        public String toString() {
            return "DynamicSourceId(sourceId=" + this.f25261a + ')';
        }

        public final h a(String sourceId) {
            kotlin.jvm.internal.r.g(sourceId, "sourceId");
            return new h(sourceId);
        }

        private final String a() {
            return this.f25261a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("dynamicDemandSource", this.f25261a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class i implements n3 {

        /* renamed from: a  reason: collision with root package name */
        public static final i f25262a = new i();

        private i() {
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
        }
    }

    /* loaded from: classes4.dex */
    public static final class j implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25263a;

        public j(int i10) {
            this.f25263a = i10;
        }

        private final int a() {
            return this.f25263a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof j) && this.f25263a == ((j) obj).f25263a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25263a);
        }

        public String toString() {
            return "ErrorCode(code=" + this.f25263a + ')';
        }

        public final j a(int i10) {
            return new j(i10);
        }

        public static /* synthetic */ j a(j jVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = jVar.f25263a;
            }
            return jVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("errorCode", Integer.valueOf(this.f25263a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class k implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25264a;

        public k(String str) {
            this.f25264a = str;
        }

        public static /* synthetic */ k a(k kVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = kVar.f25264a;
            }
            return kVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof k) && kotlin.jvm.internal.r.b(this.f25264a, ((k) obj).f25264a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            String str = this.f25264a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "ErrorReason(reason=" + this.f25264a + ')';
        }

        public final k a(String str) {
            return new k(str);
        }

        private final String a() {
            return this.f25264a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            String str = this.f25264a;
            if (str == null || str.length() == 0) {
                return;
            }
            bundle.put("reason", this.f25264a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class l implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25265a;

        public l(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            this.f25265a = value;
        }

        public static /* synthetic */ l a(l lVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = lVar.f25265a;
            }
            return lVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof l) && kotlin.jvm.internal.r.b(this.f25265a, ((l) obj).f25265a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25265a.hashCode();
        }

        public String toString() {
            return "Ext1(value=" + this.f25265a + ')';
        }

        public final l a(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            return new l(value);
        }

        private final String a() {
            return this.f25265a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_EXT1, this.f25265a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class m implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final JSONObject f25266a;

        public m(JSONObject jSONObject) {
            this.f25266a = jSONObject;
        }

        public static /* synthetic */ m a(m mVar, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jSONObject = mVar.f25266a;
            }
            return mVar.a(jSONObject);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof m) && kotlin.jvm.internal.r.b(this.f25266a, ((m) obj).f25266a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            JSONObject jSONObject = this.f25266a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        public String toString() {
            return "GenericParams(genericParams=" + this.f25266a + ')';
        }

        public final m a(JSONObject jSONObject) {
            return new m(jSONObject);
        }

        private final JSONObject a() {
            return this.f25266a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            JSONObject jSONObject = this.f25266a;
            if (jSONObject == null) {
                return;
            }
            bundle.put("genericParams", jSONObject);
        }
    }

    /* loaded from: classes4.dex */
    public static final class n implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25267a;

        public n(int i10) {
            this.f25267a = i10;
        }

        private final int a() {
            return this.f25267a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof n) && this.f25267a == ((n) obj).f25267a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25267a);
        }

        public String toString() {
            return "InstanceType(instanceType=" + this.f25267a + ')';
        }

        public final n a(int i10) {
            return new n(i10);
        }

        public static /* synthetic */ n a(n nVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = nVar.f25267a;
            }
            return nVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("instanceType", Integer.valueOf(this.f25267a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class o implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25268a;

        public o(int i10) {
            this.f25268a = i10;
        }

        private final int a() {
            return this.f25268a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof o) && this.f25268a == ((o) obj).f25268a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25268a);
        }

        public String toString() {
            return "MultipleAdObjects(value=" + this.f25268a + ')';
        }

        public final o a(int i10) {
            return new o(i10);
        }

        public static /* synthetic */ o a(o oVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = oVar.f25268a;
            }
            return oVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("isMultipleAdObjects", Integer.valueOf(this.f25268a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class p implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25269a;

        public p(int i10) {
            this.f25269a = i10;
        }

        private final int a() {
            return this.f25269a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof p) && this.f25269a == ((p) obj).f25269a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25269a);
        }

        public String toString() {
            return "OneFlow(value=" + this.f25269a + ')';
        }

        public final p a(int i10) {
            return new p(i10);
        }

        public static /* synthetic */ p a(p pVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = pVar.f25269a;
            }
            return pVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("isOneFlow", Integer.valueOf(this.f25269a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class q implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25270a;

        public q(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            this.f25270a = value;
        }

        public static /* synthetic */ q a(q qVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = qVar.f25270a;
            }
            return qVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof q) && kotlin.jvm.internal.r.b(this.f25270a, ((q) obj).f25270a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25270a.hashCode();
        }

        public String toString() {
            return "Placement(value=" + this.f25270a + ')';
        }

        public final q a(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            return new q(value);
        }

        private final String a() {
            return this.f25270a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("placement", this.f25270a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class r implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25271a;

        public r(int i10) {
            this.f25271a = i10;
        }

        private final int a() {
            return this.f25271a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof r) && this.f25271a == ((r) obj).f25271a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25271a);
        }

        public String toString() {
            return "Programmatic(programmatic=" + this.f25271a + ')';
        }

        public final r a(int i10) {
            return new r(i10);
        }

        public static /* synthetic */ r a(r rVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = rVar.f25271a;
            }
            return rVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(this.f25271a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class s implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25272a;

        public s(String sourceName) {
            kotlin.jvm.internal.r.g(sourceName, "sourceName");
            this.f25272a = sourceName;
        }

        public static /* synthetic */ s a(s sVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = sVar.f25272a;
            }
            return sVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof s) && kotlin.jvm.internal.r.b(this.f25272a, ((s) obj).f25272a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25272a.hashCode();
        }

        public String toString() {
            return "Provider(sourceName=" + this.f25272a + ')';
        }

        public final s a(String sourceName) {
            kotlin.jvm.internal.r.g(sourceName, "sourceName");
            return new s(sourceName);
        }

        private final String a() {
            return this.f25272a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROVIDER, this.f25272a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class t implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25273a;

        public t(int i10) {
            this.f25273a = i10;
        }

        private final int a() {
            return this.f25273a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof t) && this.f25273a == ((t) obj).f25273a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25273a);
        }

        public String toString() {
            return "RewardAmount(value=" + this.f25273a + ')';
        }

        public final t a(int i10) {
            return new t(i10);
        }

        public static /* synthetic */ t a(t tVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = tVar.f25273a;
            }
            return tVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f25273a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class u implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25274a;

        public u(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            this.f25274a = value;
        }

        public static /* synthetic */ u a(u uVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = uVar.f25274a;
            }
            return uVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof u) && kotlin.jvm.internal.r.b(this.f25274a, ((u) obj).f25274a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25274a.hashCode();
        }

        public String toString() {
            return "RewardName(value=" + this.f25274a + ')';
        }

        public final u a(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            return new u(value);
        }

        private final String a() {
            return this.f25274a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f25274a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class v implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25275a;

        public v(String version) {
            kotlin.jvm.internal.r.g(version, "version");
            this.f25275a = version;
        }

        public static /* synthetic */ v a(v vVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = vVar.f25275a;
            }
            return vVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof v) && kotlin.jvm.internal.r.b(this.f25275a, ((v) obj).f25275a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25275a.hashCode();
        }

        public String toString() {
            return "SdkVersion(version=" + this.f25275a + ')';
        }

        public final v a(String version) {
            kotlin.jvm.internal.r.g(version, "version");
            return new v(version);
        }

        private final String a() {
            return this.f25275a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, this.f25275a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class w implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final int f25276a;

        public w(int i10) {
            this.f25276a = i10;
        }

        private final int a() {
            return this.f25276a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof w) && this.f25276a == ((w) obj).f25276a) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return Integer.hashCode(this.f25276a);
        }

        public String toString() {
            return "SessionDepth(sessionDepth=" + this.f25276a + ')';
        }

        public final w a(int i10) {
            return new w(i10);
        }

        public static /* synthetic */ w a(w wVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = wVar.f25276a;
            }
            return wVar.a(i10);
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("sessionDepth", Integer.valueOf(this.f25276a));
        }
    }

    /* loaded from: classes4.dex */
    public static final class x implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25277a;

        public x(String subProviderId) {
            kotlin.jvm.internal.r.g(subProviderId, "subProviderId");
            this.f25277a = subProviderId;
        }

        public static /* synthetic */ x a(x xVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = xVar.f25277a;
            }
            return xVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof x) && kotlin.jvm.internal.r.b(this.f25277a, ((x) obj).f25277a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25277a.hashCode();
        }

        public String toString() {
            return "SubProviderId(subProviderId=" + this.f25277a + ')';
        }

        public final x a(String subProviderId) {
            kotlin.jvm.internal.r.g(subProviderId, "subProviderId");
            return new x(subProviderId);
        }

        private final String a() {
            return this.f25277a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put("spId", this.f25277a);
        }
    }

    /* loaded from: classes4.dex */
    public static final class y implements n3 {

        /* renamed from: a  reason: collision with root package name */
        private final String f25278a;

        public y(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            this.f25278a = value;
        }

        public static /* synthetic */ y a(y yVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = yVar.f25278a;
            }
            return yVar.a(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof y) && kotlin.jvm.internal.r.b(this.f25278a, ((y) obj).f25278a)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f25278a.hashCode();
        }

        public String toString() {
            return "TransId(value=" + this.f25278a + ')';
        }

        public final y a(String value) {
            kotlin.jvm.internal.r.g(value, "value");
            return new y(value);
        }

        private final String a() {
            return this.f25278a;
        }

        @Override // com.ironsource.n3
        public void a(Map<String, Object> bundle) {
            kotlin.jvm.internal.r.g(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_TRANS_ID, this.f25278a);
        }
    }

    private m3() {
    }
}
