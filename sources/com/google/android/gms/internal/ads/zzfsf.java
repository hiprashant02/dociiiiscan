package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfsf {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfsx zzc = new zzfsx("OverlayDisplayService");
    private static final Intent zzd = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");
    final zzfsw zza;
    private final String zze;

    public zzfsf(Context context) {
        if (zzfsz.zza(context)) {
            this.zza = new zzfsw(context.getApplicationContext(), zzc, "OverlayDisplayService", zzd, new zzfsb());
        } else {
            this.zza = null;
        }
        this.zze = context.getPackageName();
    }

    public static /* synthetic */ void zza(zzfsf zzfsfVar, zzfsm zzfsmVar, int i10, zzfsk zzfskVar) {
        try {
            zzfsw zzfswVar = zzfsfVar.zza;
            zzfswVar.getClass();
            zzfqw zzfqwVar = (zzfqw) zzfswVar.zzc();
            if (zzfqwVar == null) {
                return;
            }
            String str = zzfsfVar.zze;
            Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putInt("displayMode", i10);
            zzi(zzfsmVar.zzb(), new zzfrq(bundle));
            zzi(zzfsmVar.zza(), new zzfrw(bundle));
            zzfqwVar.zzg(bundle, new zzfse(zzfsfVar, zzfskVar));
        } catch (RemoteException e10) {
            zzc.zzb(e10, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i10), zzfsfVar.zze);
        }
    }

    public static /* synthetic */ void zzb(zzfsf zzfsfVar, zzfrm zzfrmVar, zzfsk zzfskVar) {
        try {
            zzfsw zzfswVar = zzfsfVar.zza;
            zzfswVar.getClass();
            zzfqw zzfqwVar = (zzfqw) zzfswVar.zzc();
            if (zzfqwVar == null) {
                return;
            }
            String str = zzfsfVar.zze;
            Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            zzi(zzfrmVar.zzb(), new zzfry(bundle));
            zzi(zzfrmVar.zza(), new zzfrz(bundle));
            zzfqwVar.zze(bundle, new zzfse(zzfsfVar, zzfskVar));
        } catch (RemoteException e10) {
            zzc.zzb(e10, "dismiss overlay display from: %s", zzfsfVar.zze);
        }
    }

    public static /* synthetic */ void zzc(zzfsf zzfsfVar, zzfsh zzfshVar, zzfsk zzfskVar) {
        try {
            zzfsw zzfswVar = zzfsfVar.zza;
            zzfswVar.getClass();
            zzfqw zzfqwVar = (zzfqw) zzfswVar.zzc();
            if (zzfqwVar == null) {
                return;
            }
            String str = zzfsfVar.zze;
            Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putBinder("windowToken", zzfshVar.zzf());
            zzi(zzfshVar.zzg(), new zzfsd(bundle));
            bundle.putInt("layoutGravity", zzfshVar.zzc());
            bundle.putFloat("layoutVerticalMargin", zzfshVar.zza());
            bundle.putInt("displayMode", 0);
            bundle.putInt("triggerMode", 0);
            bundle.putInt("windowWidthPx", zzfshVar.zze());
            zzi(null, new zzfrr(bundle));
            zzi(null, new zzfrs(bundle));
            zzi(zzfshVar.zzh(), new zzfrt(bundle));
            zzi(null, new zzfru(bundle));
            bundle.putBoolean("stableSessionToken", true);
            zzfqwVar.zzf(str, bundle, new zzfse(zzfsfVar, zzfskVar));
        } catch (RemoteException e10) {
            zzc.zzb(e10, "show overlay display from: %s", zzfsfVar.zze);
        }
    }

    public static /* synthetic */ boolean zzh(String str) {
        if (!zzk(str)) {
            return true;
        }
        return false;
    }

    private static void zzi(String str, Consumer consumer) {
        if (!zzk(str)) {
            str.getClass();
            consumer.accept(str.trim());
        }
    }

    private static boolean zzj(zzfsk zzfskVar, String str, List list) {
        if (list.stream().anyMatch(new zzfsc())) {
            return true;
        }
        zzc.zza(str, new Object[0]);
        zzfsi zzc2 = zzfsj.zzc();
        zzc2.zzb(8160);
        zzfskVar.zza(zzc2.zzc());
        return false;
    }

    private static boolean zzk(String str) {
        return zzfun.zzc(str).trim().isEmpty();
    }

    public final void zzd() {
        zzfsw zzfswVar = this.zza;
        if (zzfswVar == null) {
            return;
        }
        zzc.zzc("unbind LMD display overlay service", new Object[0]);
        zzfswVar.zzn();
    }

    public final void zze(zzfrm zzfrmVar, zzfsk zzfskVar) {
        zzfsw zzfswVar = this.zza;
        if (zzfswVar == null) {
            zzc.zza("error: %s", "Play Store not found.");
        } else if (!zzj(zzfskVar, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(zzfrmVar.zzb(), zzfrmVar.zza()))) {
        } else {
            zzfswVar.zzm(new zzfrv(this, zzfrmVar, zzfskVar));
        }
    }

    public final void zzf(zzfsh zzfshVar, zzfsk zzfskVar) {
        zzfsw zzfswVar = this.zza;
        if (zzfswVar == null) {
            zzc.zza("error: %s", "Play Store not found.");
        } else if (!zzj(zzfskVar, "Failed to apply OverlayDisplayShowRequest: missing appId and sessionToken.", Arrays.asList(null, zzfshVar.zzh()))) {
        } else {
            zzfswVar.zzm(new zzfsa(this, zzfshVar, zzfskVar));
        }
    }

    public final void zzg(zzfsm zzfsmVar, zzfsk zzfskVar, int i10) {
        zzfsw zzfswVar = this.zza;
        if (zzfswVar == null) {
            zzc.zza("error: %s", "Play Store not found.");
        } else if (!zzj(zzfskVar, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(zzfsmVar.zzb(), zzfsmVar.zza()))) {
        } else {
            zzfswVar.zzm(new zzfrx(this, zzfsmVar, i10, zzfskVar));
        }
    }
}
