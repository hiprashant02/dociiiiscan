package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.ironsource.b9;
import com.ironsource.zk;
import com.microsoft.identity.common.java.jwt.AbstractJwtRequest;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfoc implements zzfmu {
    private final Object zza;
    private final zzfod zzb;
    private final zzfoo zzc;
    private final zzfmr zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfoc(Object obj, zzfod zzfodVar, zzfoo zzfooVar, zzfmr zzfmrVar) {
        this.zza = obj;
        this.zzb = zzfodVar;
        this.zzc = zzfooVar;
        this.zzd = zzfmrVar;
    }

    private static String zzi(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        zzatk zza = zzatl.zza();
        zza.zzc(5);
        zza.zza(zzgwn.zzv(bArr, 0, bArr.length));
        return Base64.encodeToString(((zzatl) zza.zzbr()).zzaV(), 11);
    }

    private final synchronized byte[] zzj(Map map, Map map2) {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.zza;
        } catch (Exception e10) {
            this.zzd.zzc(2007, System.currentTimeMillis() - currentTimeMillis, e10);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map2);
    }

    @Override // com.google.android.gms.internal.ads.zzfmu
    public final synchronized String zza(Context context, String str, String str2, View view, Activity activity) {
        Map zza;
        zza = this.zzc.zza();
        zza.put("f", "c");
        zza.put(AbstractJwtRequest.ClaimNames.CTX, context);
        zza.put("cs", str2);
        zza.put(zk.f28659b, null);
        zza.put("view", view);
        zza.put("act", activity);
        return zzi(zzj(null, zza));
    }

    @Override // com.google.android.gms.internal.ads.zzfmu
    public final synchronized String zzb(Context context, String str, View view, Activity activity) {
        Map zzc;
        zzc = this.zzc.zzc();
        zzc.put("f", "v");
        zzc.put(AbstractJwtRequest.ClaimNames.CTX, context);
        zzc.put(zk.f28659b, null);
        zzc.put("view", view);
        zzc.put("act", activity);
        return zzi(zzj(null, zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzfmu
    public final synchronized String zzc(Context context, String str) {
        Map zzb;
        zzb = this.zzc.zzb();
        zzb.put("f", "q");
        zzb.put(AbstractJwtRequest.ClaimNames.CTX, context);
        zzb.put(zk.f28659b, null);
        return zzi(zzj(null, zzb));
    }

    @Override // com.google.android.gms.internal.ads.zzfmu
    public final synchronized void zzd(String str, MotionEvent motionEvent) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put("t", new Throwable());
            hashMap.put(zk.f28659b, null);
            hashMap.put("evt", motionEvent);
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, hashMap);
            this.zzd.zzd(AuthApiStatusCodes.AUTH_API_SERVER_ERROR, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e10) {
            throw new zzfom(2005, e10);
        }
    }

    public final synchronized int zze() {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e10) {
            throw new zzfom(2006, e10);
        }
        return ((Integer) obj.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(obj, new Object[0])).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzfod zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Object obj = this.zza;
            obj.getClass().getDeclaredMethod(com.vungle.ads.internal.presenter.i.CLOSE, new Class[0]).invoke(obj, new Object[0]);
            this.zzd.zzd(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e10) {
            throw new zzfom(2003, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized boolean zzh() {
        Object obj;
        try {
            obj = this.zza;
        } catch (Exception e10) {
            throw new zzfom(2001, e10);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod(b9.a.f23505f, new Class[0]).invoke(obj, new Object[0])).booleanValue();
    }
}
