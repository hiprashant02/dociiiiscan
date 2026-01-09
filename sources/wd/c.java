package wd;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_barcode.zze;
import com.google.android.gms.internal.mlkit_vision_barcode.zzf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzm;
import com.google.android.gms.internal.mlkit_vision_barcode.zzn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzq;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ud.a;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class c implements vd.a {

    /* renamed from: a  reason: collision with root package name */
    private final zzq f54231a;

    public c(zzq zzqVar) {
        this.f54231a = zzqVar;
    }

    private static a.b m(zzf zzfVar) {
        if (zzfVar == null) {
            return null;
        }
        return new a.b(zzfVar.zza, zzfVar.zzb, zzfVar.zzc, zzfVar.zzd, zzfVar.zze, zzfVar.zzf, zzfVar.zzg, zzfVar.zzh);
    }

    @Override // vd.a
    public final a.c a() {
        zzg zzgVar = this.f54231a.zzl;
        if (zzgVar == null) {
            return null;
        }
        return new a.c(zzgVar.zza, zzgVar.zzb, zzgVar.zzc, zzgVar.zzd, zzgVar.zze, m(zzgVar.zzf), m(zzgVar.zzg));
    }

    @Override // vd.a
    public final String b() {
        return this.f54231a.zzc;
    }

    @Override // vd.a
    public final a.i c() {
        zzm zzmVar = this.f54231a.zzg;
        if (zzmVar != null) {
            return new a.i(zzmVar.zzb, zzmVar.zza);
        }
        return null;
    }

    @Override // vd.a
    public final a.e d() {
        zzi zziVar = this.f54231a.zzn;
        if (zziVar == null) {
            return null;
        }
        return new a.e(zziVar.zza, zziVar.zzb, zziVar.zzc, zziVar.zzd, zziVar.zze, zziVar.zzf, zziVar.zzg, zziVar.zzh, zziVar.zzi, zziVar.zzj, zziVar.zzk, zziVar.zzl, zziVar.zzm, zziVar.zzn);
    }

    @Override // vd.a
    public final Rect e() {
        zzq zzqVar = this.f54231a;
        if (zzqVar.zze != null) {
            int i10 = 0;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            while (true) {
                Point[] pointArr = zzqVar.zze;
                if (i10 < pointArr.length) {
                    Point point = pointArr[i10];
                    i12 = Math.min(i12, point.x);
                    i11 = Math.max(i11, point.x);
                    i13 = Math.min(i13, point.y);
                    i14 = Math.max(i14, point.y);
                    i10++;
                } else {
                    return new Rect(i12, i13, i11, i14);
                }
            }
        } else {
            return null;
        }
    }

    @Override // vd.a
    public final int f() {
        return this.f54231a.zzd;
    }

    @Override // vd.a
    public final a.j g() {
        zzn zznVar = this.f54231a.zzh;
        if (zznVar != null) {
            return new a.j(zznVar.zza, zznVar.zzb);
        }
        return null;
    }

    @Override // vd.a
    public final int getFormat() {
        return this.f54231a.zza;
    }

    @Override // vd.a
    public final a.k getUrl() {
        zzo zzoVar = this.f54231a.zzj;
        if (zzoVar != null) {
            return new a.k(zzoVar.zza, zzoVar.zzb);
        }
        return null;
    }

    @Override // vd.a
    public final a.d h() {
        List arrayList;
        zzh zzhVar = this.f54231a.zzm;
        a.h hVar = null;
        if (zzhVar == null) {
            return null;
        }
        zzl zzlVar = zzhVar.zza;
        if (zzlVar != null) {
            hVar = new a.h(zzlVar.zza, zzlVar.zzb, zzlVar.zzc, zzlVar.zzd, zzlVar.zze, zzlVar.zzf, zzlVar.zzg);
        }
        a.h hVar2 = hVar;
        String str = zzhVar.zzb;
        String str2 = zzhVar.zzc;
        zzm[] zzmVarArr = zzhVar.zzd;
        ArrayList arrayList2 = new ArrayList();
        if (zzmVarArr != null) {
            for (zzm zzmVar : zzmVarArr) {
                if (zzmVar != null) {
                    arrayList2.add(new a.i(zzmVar.zzb, zzmVar.zza));
                }
            }
        }
        zzj[] zzjVarArr = zzhVar.zze;
        ArrayList arrayList3 = new ArrayList();
        if (zzjVarArr != null) {
            for (zzj zzjVar : zzjVarArr) {
                if (zzjVar != null) {
                    arrayList3.add(new a.f(zzjVar.zza, zzjVar.zzb, zzjVar.zzc, zzjVar.zzd));
                }
            }
        }
        String[] strArr = zzhVar.zzf;
        if (strArr != null) {
            arrayList = Arrays.asList(strArr);
        } else {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        zze[] zzeVarArr = zzhVar.zzg;
        ArrayList arrayList4 = new ArrayList();
        if (zzeVarArr != null) {
            for (zze zzeVar : zzeVarArr) {
                if (zzeVar != null) {
                    arrayList4.add(new a.C0722a(zzeVar.zza, zzeVar.zzb));
                }
            }
        }
        return new a.d(hVar2, str, str2, arrayList2, arrayList3, list, arrayList4);
    }

    @Override // vd.a
    public final Point[] i() {
        return this.f54231a.zze;
    }

    @Override // vd.a
    public final a.f j() {
        zzj zzjVar = this.f54231a.zzf;
        if (zzjVar != null) {
            return new a.f(zzjVar.zza, zzjVar.zzb, zzjVar.zzc, zzjVar.zzd);
        }
        return null;
    }

    @Override // vd.a
    public final a.g k() {
        zzk zzkVar = this.f54231a.zzk;
        if (zzkVar != null) {
            return new a.g(zzkVar.zza, zzkVar.zzb);
        }
        return null;
    }

    @Override // vd.a
    public final a.l l() {
        zzp zzpVar = this.f54231a.zzi;
        if (zzpVar != null) {
            return new a.l(zzpVar.zza, zzpVar.zzb, zzpVar.zzc);
        }
        return null;
    }
}
