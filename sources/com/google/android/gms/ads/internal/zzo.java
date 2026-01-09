package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.client.zzbk;
import com.google.android.gms.internal.ads.zzfcq;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final class zzo extends WebViewClient {
    final /* synthetic */ zzu zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzo(zzu zzuVar) {
        this.zza = zzuVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        zzbk zzbkVar;
        zzbk zzbkVar2;
        zzbk zzbkVar3;
        zzbk zzbkVar4;
        zzu zzuVar = this.zza;
        zzbkVar = zzuVar.zzg;
        if (zzbkVar != null) {
            try {
                zzbkVar2 = zzuVar.zzg;
                zzbkVar2.zzf(zzfcq.zzd(1, null, null));
            } catch (RemoteException e10) {
                int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
            }
        }
        zzu zzuVar2 = this.zza;
        zzbkVar3 = zzuVar2.zzg;
        if (zzbkVar3 != null) {
            try {
                zzbkVar4 = zzuVar2.zzg;
                zzbkVar4.zze(0);
            } catch (RemoteException e11) {
                int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e11);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        zzbk zzbkVar;
        zzbk zzbkVar2;
        zzbk zzbkVar3;
        zzbk zzbkVar4;
        zzbk zzbkVar5;
        zzbk zzbkVar6;
        zzbk zzbkVar7;
        zzbk zzbkVar8;
        zzbk zzbkVar9;
        zzbk zzbkVar10;
        zzbk zzbkVar11;
        zzbk zzbkVar12;
        zzbk zzbkVar13;
        zzu zzuVar = this.zza;
        if (str.startsWith(zzuVar.zzq())) {
            return false;
        }
        if (str.startsWith("gmsg://noAdLoaded")) {
            zzbkVar10 = zzuVar.zzg;
            if (zzbkVar10 != null) {
                try {
                    zzbkVar11 = zzuVar.zzg;
                    zzbkVar11.zzf(zzfcq.zzd(3, null, null));
                } catch (RemoteException e10) {
                    int i10 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
                }
            }
            zzu zzuVar2 = this.zza;
            zzbkVar12 = zzuVar2.zzg;
            if (zzbkVar12 != null) {
                try {
                    zzbkVar13 = zzuVar2.zzg;
                    zzbkVar13.zze(3);
                } catch (RemoteException e11) {
                    int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e11);
                }
            }
            this.zza.zzV(0);
            return true;
        } else if (str.startsWith("gmsg://scriptLoadFailed")) {
            zzu zzuVar3 = this.zza;
            zzbkVar6 = zzuVar3.zzg;
            if (zzbkVar6 != null) {
                try {
                    zzbkVar7 = zzuVar3.zzg;
                    zzbkVar7.zzf(zzfcq.zzd(1, null, null));
                } catch (RemoteException e12) {
                    int i12 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e12);
                }
            }
            zzu zzuVar4 = this.zza;
            zzbkVar8 = zzuVar4.zzg;
            if (zzbkVar8 != null) {
                try {
                    zzbkVar9 = zzuVar4.zzg;
                    zzbkVar9.zze(0);
                } catch (RemoteException e13) {
                    int i13 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e13);
                }
            }
            this.zza.zzV(0);
            return true;
        } else if (str.startsWith("gmsg://adResized")) {
            zzu zzuVar5 = this.zza;
            zzbkVar4 = zzuVar5.zzg;
            if (zzbkVar4 != null) {
                try {
                    zzbkVar5 = zzuVar5.zzg;
                    zzbkVar5.zzi();
                } catch (RemoteException e14) {
                    int i14 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e14);
                }
            }
            zzu zzuVar6 = this.zza;
            zzuVar6.zzV(zzuVar6.zzb(str));
            return true;
        } else if (str.startsWith("gmsg://")) {
            return true;
        } else {
            zzu zzuVar7 = this.zza;
            zzbkVar = zzuVar7.zzg;
            if (zzbkVar != null) {
                try {
                    zzbkVar2 = zzuVar7.zzg;
                    zzbkVar2.zzc();
                    zzbkVar3 = zzuVar7.zzg;
                    zzbkVar3.zzh();
                } catch (RemoteException e15) {
                    int i15 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e15);
                }
            }
            zzu zzuVar8 = this.zza;
            zzu.zzw(zzuVar8, zzu.zzo(zzuVar8, str));
            return true;
        }
    }
}
