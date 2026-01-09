package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.g;
import com.google.android.gms.internal.play_billing.zzaa;
import com.google.android.gms.internal.play_billing.zzai;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzga;
import com.google.android.gms.internal.play_billing.zzge;
import com.google.android.gms.internal.play_billing.zzgt;
import com.google.android.gms.internal.play_billing.zzgu;
import com.google.android.gms.internal.play_billing.zzs;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public class b extends a {
    private boolean A;
    private ExecutorService B;

    /* renamed from: a  reason: collision with root package name */
    private volatile int f8466a;

    /* renamed from: b  reason: collision with root package name */
    private final String f8467b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f8468c;

    /* renamed from: d  reason: collision with root package name */
    private volatile i0 f8469d;

    /* renamed from: e  reason: collision with root package name */
    private Context f8470e;

    /* renamed from: f  reason: collision with root package name */
    private t f8471f;

    /* renamed from: g  reason: collision with root package name */
    private volatile zzs f8472g;

    /* renamed from: h  reason: collision with root package name */
    private volatile r f8473h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f8474i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f8475j;

    /* renamed from: k  reason: collision with root package name */
    private int f8476k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f8477l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f8478m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f8479n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f8480o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f8481p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f8482q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f8483r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f8484s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f8485t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f8486u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f8487v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f8488w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f8489x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f8490y;

    /* renamed from: z  reason: collision with root package name */
    private e f8491z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, Context context, t tVar, ExecutorService executorService) {
        this.f8466a = 0;
        this.f8468c = new Handler(Looper.getMainLooper());
        this.f8476k = 0;
        String P = P();
        this.f8467b = P;
        this.f8470e = context.getApplicationContext();
        zzgt zzy = zzgu.zzy();
        zzy.zzn(P);
        zzy.zzm(this.f8470e.getPackageName());
        this.f8471f = new v(this.f8470e, (zzgu) zzy.zzf());
        this.f8470e.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ s2.c0 I(b bVar, String str, int i10) {
        Bundle zzi;
        s2.c0 c0Var;
        int i11;
        zzb.zzj("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        Bundle zzc = zzb.zzc(bVar.f8479n, bVar.f8487v, bVar.f8491z.a(), bVar.f8491z.b(), bVar.f8467b);
        List list = null;
        String str2 = null;
        while (true) {
            try {
                if (bVar.f8479n) {
                    zzs zzsVar = bVar.f8472g;
                    if (true != bVar.f8487v) {
                        i11 = 9;
                    } else {
                        i11 = 19;
                    }
                    zzi = zzsVar.zzj(i11, bVar.f8470e.getPackageName(), str, str2, zzc);
                } else {
                    zzi = bVar.f8472g.zzi(3, bVar.f8470e.getPackageName(), str, str2);
                }
                f0 a10 = g0.a(zzi, "BillingClient", "getPurchase()");
                d a11 = a10.a();
                if (a11 != u.f8643l) {
                    bVar.R(s.a(a10.b(), 9, a11));
                    return new s2.c0(a11, list);
                }
                ArrayList<String> stringArrayList = zzi.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = zzi.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = zzi.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                boolean z10 = false;
                for (int i12 = 0; i12 < stringArrayList2.size(); i12++) {
                    String str3 = stringArrayList2.get(i12);
                    String str4 = stringArrayList3.get(i12);
                    zzb.zzj("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i12))));
                    try {
                        Purchase purchase = new Purchase(str3, str4);
                        if (TextUtils.isEmpty(purchase.d())) {
                            zzb.zzk("BillingClient", "BUG: empty/null token!");
                            z10 = true;
                        }
                        arrayList.add(purchase);
                    } catch (JSONException e10) {
                        zzb.zzl("BillingClient", "Got an exception trying to decode the purchase!", e10);
                        d dVar = u.f8641j;
                        bVar.R(s.a(51, 9, dVar));
                        c0Var = new s2.c0(dVar, null);
                        return c0Var;
                    }
                }
                if (z10) {
                    bVar.R(s.a(26, 9, u.f8641j));
                }
                str2 = zzi.getString("INAPP_CONTINUATION_TOKEN");
                zzb.zzj("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    c0Var = new s2.c0(u.f8643l, arrayList);
                    break;
                }
                list = null;
            } catch (Exception e11) {
                d dVar2 = u.f8644m;
                bVar.R(s.a(52, 9, dVar2));
                zzb.zzl("BillingClient", "Got exception trying to get purchasesm try to reconnect", e11);
                return new s2.c0(dVar2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler L() {
        if (Looper.myLooper() == null) {
            return this.f8468c;
        }
        return new Handler(Looper.myLooper());
    }

    private final d M(final d dVar) {
        if (Thread.interrupted()) {
            return dVar;
        }
        this.f8468c.post(new Runnable() { // from class: com.android.billingclient.api.j0
            @Override // java.lang.Runnable
            public final void run() {
                b.this.C(dVar);
            }
        });
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d N() {
        if (this.f8466a != 0 && this.f8466a != 3) {
            return u.f8641j;
        }
        return u.f8644m;
    }

    private final String O(g gVar) {
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return this.f8470e.getPackageName();
    }

    private static String P() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return "7.0.0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Future Q(Callable callable, long j10, Runnable runnable, Handler handler) {
        if (this.B == null) {
            this.B = Executors.newFixedThreadPool(zzb.zza, new n(this));
        }
        try {
            Future submit = this.B.submit(callable);
            handler.postDelayed(new s2.l0(submit, runnable), (long) (j10 * 0.95d));
            return submit;
        } catch (Exception e10) {
            zzb.zzl("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(zzga zzgaVar) {
        this.f8471f.d(zzgaVar, this.f8476k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(zzge zzgeVar) {
        this.f8471f.a(zzgeVar, this.f8476k);
    }

    private final void T(String str, final s2.h hVar) {
        if (!d()) {
            d dVar = u.f8644m;
            R(s.a(2, 9, dVar));
            hVar.a(dVar, zzai.zzk());
        } else if (TextUtils.isEmpty(str)) {
            zzb.zzk("BillingClient", "Please provide a valid product type.");
            d dVar2 = u.f8638g;
            R(s.a(50, 9, dVar2));
            hVar.a(dVar2, zzai.zzk());
        } else if (Q(new o(this, str, hVar), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.android.billingclient.api.h
            @Override // java.lang.Runnable
            public final void run() {
                b.this.G(hVar);
            }
        }, L()) == null) {
            d N = N();
            R(s.a(25, 9, N));
            hVar.a(N, zzai.zzk());
        }
    }

    private final boolean U() {
        if (this.f8487v && this.f8491z.b()) {
            return true;
        }
        return false;
    }

    private void j(Context context, s2.i iVar, e eVar, s2.t tVar, String str, t tVar2) {
        boolean z10;
        this.f8470e = context.getApplicationContext();
        zzgt zzy = zzgu.zzy();
        zzy.zzn(str);
        zzy.zzm(this.f8470e.getPackageName());
        if (tVar2 != null) {
            this.f8471f = tVar2;
        } else {
            this.f8471f = new v(this.f8470e, (zzgu) zzy.zzf());
        }
        if (iVar == null) {
            zzb.zzk("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f8469d = new i0(this.f8470e, iVar, null, tVar, null, this.f8471f);
        this.f8491z = eVar;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.A = z10;
        this.f8470e.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(s2.b bVar) {
        d dVar = u.f8645n;
        R(s.a(24, 3, dVar));
        bVar.a(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(d dVar) {
        if (this.f8469d.d() != null) {
            this.f8469d.d().a(dVar, null);
        } else {
            zzb.zzk("BillingClient", "No valid listener is set in BroadcastManager");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(s2.e eVar, s2.d dVar) {
        d dVar2 = u.f8645n;
        R(s.a(24, 4, dVar2));
        eVar.a(dVar2, dVar.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(s2.g gVar) {
        d dVar = u.f8645n;
        R(s.a(24, 7, dVar));
        gVar.a(dVar, new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(s2.h hVar) {
        d dVar = u.f8645n;
        R(s.a(24, 9, dVar));
        hVar.a(dVar, zzai.zzk());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Bundle W(int i10, String str, String str2, c cVar, Bundle bundle) {
        return this.f8472g.zzg(i10, this.f8470e.getPackageName(), str, str2, null, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Bundle X(String str, String str2) {
        return this.f8472g.zzf(3, this.f8470e.getPackageName(), str, str2, null);
    }

    @Override // com.android.billingclient.api.a
    public final void a(final s2.a aVar, final s2.b bVar) {
        if (!d()) {
            d dVar = u.f8644m;
            R(s.a(2, 3, dVar));
            bVar.a(dVar);
        } else if (TextUtils.isEmpty(aVar.a())) {
            zzb.zzk("BillingClient", "Please provide a valid purchase token.");
            d dVar2 = u.f8640i;
            R(s.a(26, 3, dVar2));
            bVar.a(dVar2);
        } else if (!this.f8479n) {
            d dVar3 = u.f8633b;
            R(s.a(27, 3, dVar3));
            bVar.a(dVar3);
        } else if (Q(new Callable() { // from class: com.android.billingclient.api.l0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                b.this.d0(aVar, bVar);
                return null;
            }
        }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.android.billingclient.api.m0
            @Override // java.lang.Runnable
            public final void run() {
                b.this.B(bVar);
            }
        }, L()) == null) {
            d N = N();
            R(s.a(25, 3, N));
            bVar.a(N);
        }
    }

    @Override // com.android.billingclient.api.a
    public final void b(final s2.d dVar, final s2.e eVar) {
        if (!d()) {
            d dVar2 = u.f8644m;
            R(s.a(2, 4, dVar2));
            eVar.a(dVar2, dVar.a());
        } else if (Q(new Callable() { // from class: com.android.billingclient.api.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                b.this.e0(dVar, eVar);
                return null;
            }
        }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.android.billingclient.api.j
            @Override // java.lang.Runnable
            public final void run() {
                b.this.D(eVar, dVar);
            }
        }, L()) == null) {
            d N = N();
            R(s.a(25, 4, N));
            eVar.a(N, dVar.a());
        }
    }

    @Override // com.android.billingclient.api.a
    public final void c() {
        S(s.c(12));
        try {
            try {
                if (this.f8469d != null) {
                    this.f8469d.f();
                }
                if (this.f8473h != null) {
                    this.f8473h.c();
                }
                if (this.f8473h != null && this.f8472g != null) {
                    zzb.zzj("BillingClient", "Unbinding from service.");
                    this.f8470e.unbindService(this.f8473h);
                    this.f8473h = null;
                }
                this.f8472g = null;
                ExecutorService executorService = this.B;
                if (executorService != null) {
                    executorService.shutdownNow();
                    this.B = null;
                }
            } catch (Exception e10) {
                zzb.zzl("BillingClient", "There was an exception while ending connection!", e10);
            }
        } finally {
            this.f8466a = 3;
        }
    }

    @Override // com.android.billingclient.api.a
    public final boolean d() {
        if (this.f8466a == 2 && this.f8472g != null && this.f8473h != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object d0(s2.a aVar, s2.b bVar) {
        try {
            zzs zzsVar = this.f8472g;
            String packageName = this.f8470e.getPackageName();
            String a10 = aVar.a();
            String str = this.f8467b;
            Bundle bundle = new Bundle();
            bundle.putString("playBillingLibraryVersion", str);
            Bundle zzd = zzsVar.zzd(9, packageName, a10, bundle);
            bVar.a(u.a(zzb.zzb(zzd, "BillingClient"), zzb.zzg(zzd, "BillingClient")));
            return null;
        } catch (Exception e10) {
            zzb.zzl("BillingClient", "Error acknowledge purchase!", e10);
            d dVar = u.f8644m;
            R(s.a(28, 3, dVar));
            bVar.a(dVar);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x042b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0437  */
    @Override // com.android.billingclient.api.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.billingclient.api.d e(android.app.Activity r33, final com.android.billingclient.api.c r34) {
        /*
            Method dump skipped, instructions count: 1297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.b.e(android.app.Activity, com.android.billingclient.api.c):com.android.billingclient.api.d");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object e0(s2.d dVar, s2.e eVar) {
        int zza;
        String str;
        String a10 = dVar.a();
        try {
            zzb.zzj("BillingClient", "Consuming purchase with token: " + a10);
            if (this.f8479n) {
                zzs zzsVar = this.f8472g;
                String packageName = this.f8470e.getPackageName();
                boolean z10 = this.f8479n;
                String str2 = this.f8467b;
                Bundle bundle = new Bundle();
                if (z10) {
                    bundle.putString("playBillingLibraryVersion", str2);
                }
                Bundle zze = zzsVar.zze(9, packageName, a10, bundle);
                zza = zze.getInt("RESPONSE_CODE");
                str = zzb.zzg(zze, "BillingClient");
            } else {
                zza = this.f8472g.zza(3, this.f8470e.getPackageName(), a10);
                str = "";
            }
            d a11 = u.a(zza, str);
            if (zza == 0) {
                zzb.zzj("BillingClient", "Successfully consumed purchase.");
                eVar.a(a11, a10);
                return null;
            }
            zzb.zzk("BillingClient", "Error consuming purchase with token. Response code: " + zza);
            R(s.a(23, 4, a11));
            eVar.a(a11, a10);
            return null;
        } catch (Exception e10) {
            zzb.zzl("BillingClient", "Error consuming purchase!", e10);
            d dVar2 = u.f8644m;
            R(s.a(29, 4, dVar2));
            eVar.a(dVar2, a10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object f0(g gVar, s2.g gVar2) {
        String str;
        int i10;
        int i11;
        int i12;
        int i13;
        zzs zzsVar;
        int i14;
        String packageName;
        Bundle bundle;
        zzai zzaiVar;
        ArrayList arrayList = new ArrayList();
        String c10 = gVar.c();
        zzai b10 = gVar.b();
        int size = b10.size();
        int i15 = 0;
        while (true) {
            if (i15 < size) {
                int i16 = i15 + 20;
                if (i16 > size) {
                    i11 = size;
                } else {
                    i11 = i16;
                }
                ArrayList arrayList2 = new ArrayList(b10.subList(i15, i11));
                ArrayList<String> arrayList3 = new ArrayList<>();
                int size2 = arrayList2.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    arrayList3.add(((g.b) arrayList2.get(i17)).b());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("ITEM_ID_LIST", arrayList3);
                bundle2.putString("playBillingLibraryVersion", this.f8467b);
                try {
                    zzsVar = this.f8472g;
                    if (true != this.f8488w) {
                        i14 = 17;
                    } else {
                        i14 = 20;
                    }
                    packageName = this.f8470e.getPackageName();
                    boolean U = U();
                    String str2 = this.f8467b;
                    O(gVar);
                    O(gVar);
                    O(gVar);
                    bundle = new Bundle();
                    bundle.putString("playBillingLibraryVersion", str2);
                    bundle.putBoolean("enablePendingPurchases", true);
                    bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
                    if (U) {
                        bundle.putBoolean("enablePendingPurchaseForSubscriptions", true);
                    }
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    ArrayList<String> arrayList5 = new ArrayList<>();
                    int size3 = arrayList2.size();
                    zzaiVar = b10;
                    int i18 = 0;
                    boolean z10 = false;
                    boolean z11 = false;
                    while (i18 < size3) {
                        ArrayList arrayList6 = arrayList2;
                        arrayList4.add(null);
                        z10 |= !TextUtils.isEmpty(null);
                        int i19 = size3;
                        if (((g.b) arrayList2.get(i18)).c().equals("first_party")) {
                            zzaa.zzc(null, "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products.");
                            arrayList5.add(null);
                            z11 = true;
                        }
                        i18++;
                        size3 = i19;
                        arrayList2 = arrayList6;
                    }
                    if (z10) {
                        bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList4);
                    }
                    if (!arrayList5.isEmpty()) {
                        bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList5);
                    }
                    if (z11 && !TextUtils.isEmpty(null)) {
                        bundle.putString("accountName", null);
                    }
                    i13 = 7;
                } catch (Exception e10) {
                    e = e10;
                    i12 = 6;
                    i13 = 7;
                }
                try {
                    Bundle zzl = zzsVar.zzl(i14, packageName, c10, bundle2, bundle);
                    str = "Item is unavailable for purchase.";
                    if (zzl == null) {
                        zzb.zzk("BillingClient", "queryProductDetailsAsync got empty product details response.");
                        R(s.a(44, 7, u.C));
                        break;
                    } else if (!zzl.containsKey("DETAILS_LIST")) {
                        i10 = zzb.zzb(zzl, "BillingClient");
                        str = zzb.zzg(zzl, "BillingClient");
                        if (i10 != 0) {
                            zzb.zzk("BillingClient", "getSkuDetails() failed for queryProductDetailsAsync. Response code: " + i10);
                            R(s.a(23, 7, u.a(i10, str)));
                        } else {
                            zzb.zzk("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.");
                            R(s.a(45, 7, u.a(6, str)));
                            i10 = 6;
                        }
                    } else {
                        ArrayList<String> stringArrayList = zzl.getStringArrayList("DETAILS_LIST");
                        if (stringArrayList == null) {
                            zzb.zzk("BillingClient", "queryProductDetailsAsync got null response list");
                            R(s.a(46, 7, u.C));
                            break;
                        }
                        for (int i20 = 0; i20 < stringArrayList.size(); i20++) {
                            try {
                                f fVar = new f(stringArrayList.get(i20));
                                zzb.zzj("BillingClient", "Got product details: ".concat(fVar.toString()));
                                arrayList.add(fVar);
                            } catch (JSONException e11) {
                                zzb.zzl("BillingClient", "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e11);
                                str = "Error trying to decode SkuDetails.";
                                i12 = 6;
                                R(s.a(47, 7, u.a(6, "Error trying to decode SkuDetails.")));
                                i10 = i12;
                                gVar2.a(u.a(i10, str), arrayList);
                                return null;
                            }
                        }
                        i15 = i16;
                        b10 = zzaiVar;
                    }
                } catch (Exception e12) {
                    e = e12;
                    i12 = 6;
                    zzb.zzl("BillingClient", "queryProductDetailsAsync got a remote exception (try to reconnect).", e);
                    R(s.a(43, i13, u.f8641j));
                    str = "An internal error occurred.";
                    i10 = i12;
                    gVar2.a(u.a(i10, str), arrayList);
                    return null;
                }
            } else {
                str = "";
                i10 = 0;
                break;
            }
        }
        i10 = 4;
        gVar2.a(u.a(i10, str), arrayList);
        return null;
    }

    @Override // com.android.billingclient.api.a
    public final void g(final g gVar, final s2.g gVar2) {
        if (!d()) {
            d dVar = u.f8644m;
            R(s.a(2, 7, dVar));
            gVar2.a(dVar, new ArrayList());
        } else if (!this.f8485t) {
            zzb.zzk("BillingClient", "Querying product details is not supported.");
            d dVar2 = u.f8653v;
            R(s.a(20, 7, dVar2));
            gVar2.a(dVar2, new ArrayList());
        } else if (Q(new Callable() { // from class: com.android.billingclient.api.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                b.this.f0(gVar, gVar2);
                return null;
            }
        }, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, new Runnable() { // from class: com.android.billingclient.api.l
            @Override // java.lang.Runnable
            public final void run() {
                b.this.E(gVar2);
            }
        }, L()) == null) {
            d N = N();
            R(s.a(25, 7, N));
            gVar2.a(N, new ArrayList());
        }
    }

    @Override // com.android.billingclient.api.a
    public final void h(s2.j jVar, s2.h hVar) {
        T(jVar.b(), hVar);
    }

    @Override // com.android.billingclient.api.a
    public final void i(s2.c cVar) {
        if (d()) {
            zzb.zzj("BillingClient", "Service connection is valid. No need to re-initialize.");
            S(s.c(6));
            cVar.onBillingSetupFinished(u.f8643l);
            return;
        }
        int i10 = 1;
        if (this.f8466a == 1) {
            zzb.zzk("BillingClient", "Client is already in the process of connecting to billing service.");
            d dVar = u.f8635d;
            R(s.a(37, 6, dVar));
            cVar.onBillingSetupFinished(dVar);
        } else if (this.f8466a == 3) {
            zzb.zzk("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            d dVar2 = u.f8644m;
            R(s.a(38, 6, dVar2));
            cVar.onBillingSetupFinished(dVar2);
        } else {
            this.f8466a = 1;
            zzb.zzj("BillingClient", "Starting in-app billing setup.");
            this.f8473h = new r(this, cVar, null);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            List<ResolveInfo> queryIntentServices = this.f8470e.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    if ("com.android.vending".equals(str) && str2 != null) {
                        ComponentName componentName = new ComponentName(str, str2);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        intent2.putExtra("playBillingLibraryVersion", this.f8467b);
                        if (this.f8470e.bindService(intent2, this.f8473h, 1)) {
                            zzb.zzj("BillingClient", "Service was bonded successfully.");
                            return;
                        } else {
                            zzb.zzk("BillingClient", "Connection to Billing service is blocked.");
                            i10 = 39;
                        }
                    } else {
                        zzb.zzk("BillingClient", "The device doesn't have valid Play Store.");
                        i10 = 40;
                    }
                }
            } else {
                i10 = 41;
            }
            this.f8466a = 0;
            zzb.zzj("BillingClient", "Billing service unavailable on device.");
            d dVar3 = u.f8634c;
            R(s.a(i10, 6, dVar3));
            cVar.onBillingSetupFinished(dVar3);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, e eVar, Context context, s2.z zVar, t tVar, ExecutorService executorService) {
        this.f8466a = 0;
        this.f8468c = new Handler(Looper.getMainLooper());
        this.f8476k = 0;
        this.f8467b = P();
        this.f8470e = context.getApplicationContext();
        zzgt zzy = zzgu.zzy();
        zzy.zzn(P());
        zzy.zzm(this.f8470e.getPackageName());
        this.f8471f = new v(this.f8470e, (zzgu) zzy.zzf());
        zzb.zzk("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f8469d = new i0(this.f8470e, null, null, null, null, this.f8471f);
        this.f8491z = eVar;
        this.f8470e.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, e eVar, Context context, s2.i iVar, s2.t tVar, t tVar2, ExecutorService executorService) {
        String P = P();
        this.f8466a = 0;
        this.f8468c = new Handler(Looper.getMainLooper());
        this.f8476k = 0;
        this.f8467b = P;
        j(context, iVar, eVar, null, P, null);
    }
}
