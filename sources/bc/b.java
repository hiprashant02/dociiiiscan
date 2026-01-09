package bc;

import android.content.Context;
import android.os.Bundle;
import bc.a;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.internal.f;
import com.google.firebase.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-measurement-api@@21.1.1 */
/* loaded from: classes2.dex */
public class b implements bc.a {

    /* renamed from: c  reason: collision with root package name */
    private static volatile bc.a f7643c;
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final AppMeasurementSdk f7644a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final Map f7645b;

    /* compiled from: com.google.android.gms:play-services-measurement-api@@21.1.1 */
    /* loaded from: classes2.dex */
    class a implements a.InterfaceC0115a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f7646a;

        a(String str) {
            this.f7646a = str;
        }
    }

    b(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f7644a = appMeasurementSdk;
        this.f7645b = new ConcurrentHashMap();
    }

    @KeepForSdk
    public static bc.a h(e eVar, Context context, pc.d dVar) {
        Preconditions.checkNotNull(eVar);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(dVar);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (f7643c == null) {
            synchronized (b.class) {
                if (f7643c == null) {
                    Bundle bundle = new Bundle(1);
                    if (eVar.u()) {
                        dVar.a(com.google.firebase.b.class, new Executor() { // from class: bc.c
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, new pc.b() { // from class: bc.d
                            @Override // pc.b
                            public final void a(pc.a aVar) {
                                b.i(aVar);
                            }
                        });
                        bundle.putBoolean("dataCollectionDefaultEnabled", eVar.t());
                    }
                    f7643c = new b(zzee.zzg(context, null, null, null, bundle).zzd());
                }
            }
        }
        return f7643c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void i(pc.a aVar) {
        boolean z10 = ((com.google.firebase.b) aVar.a()).f18466a;
        synchronized (b.class) {
            ((b) Preconditions.checkNotNull(f7643c)).f7644a.zza(z10);
        }
    }

    private final boolean j(String str) {
        if (!str.isEmpty() && this.f7645b.containsKey(str) && this.f7645b.get(str) != null) {
            return true;
        }
        return false;
    }

    @Override // bc.a
    @KeepForSdk
    public a.InterfaceC0115a a(String str, a.b bVar) {
        Object fVar;
        Preconditions.checkNotNull(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.i(str) || j(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f7644a;
        if (AppMeasurement.FIAM_ORIGIN.equals(str)) {
            fVar = new com.google.firebase.analytics.connector.internal.d(appMeasurementSdk, bVar);
        } else if (!AppMeasurement.CRASH_ORIGIN.equals(str) && !"clx".equals(str)) {
            fVar = null;
        } else {
            fVar = new f(appMeasurementSdk, bVar);
        }
        if (fVar == null) {
            return null;
        }
        this.f7645b.put(str, fVar);
        return new a(str);
    }

    @Override // bc.a
    @KeepForSdk
    public void b(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!com.google.firebase.analytics.connector.internal.b.i(str) || !com.google.firebase.analytics.connector.internal.b.g(str2, bundle) || !com.google.firebase.analytics.connector.internal.b.e(str, str2, bundle)) {
            return;
        }
        com.google.firebase.analytics.connector.internal.b.d(str, str2, bundle);
        this.f7644a.logEvent(str, str2, bundle);
    }

    @Override // bc.a
    @KeepForSdk
    public void c(String str, String str2, Object obj) {
        if (!com.google.firebase.analytics.connector.internal.b.i(str) || !com.google.firebase.analytics.connector.internal.b.j(str, str2)) {
            return;
        }
        this.f7644a.setUserProperty(str, str2, obj);
    }

    @Override // bc.a
    @KeepForSdk
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 != null && !com.google.firebase.analytics.connector.internal.b.g(str2, bundle)) {
            return;
        }
        this.f7644a.clearConditionalUserProperty(str, str2, bundle);
    }

    @Override // bc.a
    @KeepForSdk
    public Map<String, Object> d(boolean z10) {
        return this.f7644a.getUserProperties(null, null, z10);
    }

    @Override // bc.a
    @KeepForSdk
    public void e(a.c cVar) {
        if (!com.google.firebase.analytics.connector.internal.b.f(cVar)) {
            return;
        }
        this.f7644a.setConditionalUserProperty(com.google.firebase.analytics.connector.internal.b.a(cVar));
    }

    @Override // bc.a
    @KeepForSdk
    public int f(String str) {
        return this.f7644a.getMaxUserProperties(str);
    }

    @Override // bc.a
    @KeepForSdk
    public List<a.c> g(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f7644a.getConditionalUserProperties(str, str2)) {
            arrayList.add(com.google.firebase.analytics.connector.internal.b.b(bundle));
        }
        return arrayList;
    }
}
