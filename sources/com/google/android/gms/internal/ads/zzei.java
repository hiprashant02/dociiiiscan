package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.models.BoxUser;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzei {
    private static zzei zza;
    private final Executor zzb;
    private final CopyOnWriteArrayList zzc;
    private final Object zzd;
    private int zze;
    private boolean zzf;

    private zzei(Context context) {
        Executor zza2 = zzdd.zza();
        this.zzb = zza2;
        this.zzc = new CopyOnWriteArrayList();
        this.zzd = new Object();
        this.zze = 0;
        zza2.execute(new zzeb(this, context));
    }

    public static synchronized zzei zzb(Context context) {
        zzei zzeiVar;
        synchronized (zzei.class) {
            if (zza == null) {
                zza = new zzei(context);
            }
            zzeiVar = zza;
        }
        return zzeiVar;
    }

    public static /* synthetic */ void zzd(zzei zzeiVar, Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type != 1) {
                            if (type != 4 && type != 5) {
                                if (type != 6) {
                                    i10 = type != 9 ? 8 : 7;
                                }
                                i10 = 5;
                            }
                        }
                        i10 = 2;
                    }
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                            i10 = 3;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            i10 = 4;
                            break;
                        case 13:
                            i10 = 5;
                            break;
                        case 16:
                        case 19:
                        default:
                            i10 = 6;
                            break;
                        case 18:
                            i10 = 2;
                            break;
                        case 20:
                            if (zzeu.zza >= 29) {
                                i10 = 9;
                                break;
                            }
                            break;
                    }
                } else {
                    i10 = 1;
                }
            } catch (SecurityException unused) {
            }
        }
        if (zzeu.zza >= 31 && i10 == 5) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE);
                telephonyManager.getClass();
                zzec zzecVar = new zzec(zzeiVar);
                telephonyManager.registerTelephonyCallback(zzeiVar.zzb, zzecVar);
                telephonyManager.unregisterTelephonyCallback(zzecVar);
                return;
            } catch (RuntimeException unused2) {
                zzeiVar.zzh(5);
                return;
            }
        }
        zzeiVar.zzh(i10);
    }

    private final void zzg() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.zzc;
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            zzee zzeeVar = (zzee) it2.next();
            if (zzeeVar.zzc()) {
                copyOnWriteArrayList.remove(zzeeVar);
            }
        }
    }

    public final void zzh(int i10) {
        zzg();
        synchronized (this.zzd) {
            if (this.zzf && this.zze == i10) {
                return;
            }
            this.zzf = true;
            this.zze = i10;
            Iterator it2 = this.zzc.iterator();
            while (it2.hasNext()) {
                ((zzee) it2.next()).zzb();
            }
        }
    }

    public final int zza() {
        int i10;
        synchronized (this.zzd) {
            i10 = this.zze;
        }
        return i10;
    }

    public final void zzf(zzzf zzzfVar, Executor executor) {
        boolean z10;
        zzg();
        zzee zzeeVar = new zzee(this, zzzfVar, executor);
        synchronized (this.zzd) {
            this.zzc.add(zzeeVar);
            z10 = this.zzf;
        }
        if (z10) {
            zzeeVar.zzb();
        }
    }
}
