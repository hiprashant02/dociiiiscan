package wd;

import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsa;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsc;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzse;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsf;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsg;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsk;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzsm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import ud.a;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class b implements vd.a {

    /* renamed from: a  reason: collision with root package name */
    private final zzsm f54230a;

    public b(zzsm zzsmVar) {
        this.f54230a = zzsmVar;
    }

    private static a.b m(zzsb zzsbVar) {
        if (zzsbVar == null) {
            return null;
        }
        return new a.b(zzsbVar.zzf(), zzsbVar.zzd(), zzsbVar.zza(), zzsbVar.zzb(), zzsbVar.zzc(), zzsbVar.zze(), zzsbVar.zzh(), zzsbVar.zzg());
    }

    @Override // vd.a
    public final a.c a() {
        zzsc zzc = this.f54230a.zzc();
        if (zzc != null) {
            return new a.c(zzc.zzg(), zzc.zzc(), zzc.zzd(), zzc.zze(), zzc.zzf(), m(zzc.zzb()), m(zzc.zza()));
        }
        return null;
    }

    @Override // vd.a
    public final String b() {
        return this.f54230a.zzl();
    }

    @Override // vd.a
    public final a.i c() {
        zzsi zzh = this.f54230a.zzh();
        if (zzh != null) {
            return new a.i(zzh.zzb(), zzh.zza());
        }
        return null;
    }

    @Override // vd.a
    public final a.e d() {
        zzse zze = this.f54230a.zze();
        if (zze != null) {
            return new a.e(zze.zzf(), zze.zzh(), zze.zzn(), zze.zzl(), zze.zzi(), zze.zzc(), zze.zza(), zze.zzb(), zze.zzd(), zze.zzm(), zze.zzj(), zze.zzg(), zze.zze(), zze.zzk());
        }
        return null;
    }

    @Override // vd.a
    public final Rect e() {
        Point[] zzo = this.f54230a.zzo();
        if (zzo != null) {
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MAX_VALUE;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MIN_VALUE;
            for (Point point : zzo) {
                i11 = Math.min(i11, point.x);
                i10 = Math.max(i10, point.x);
                i12 = Math.min(i12, point.y);
                i13 = Math.max(i13, point.y);
            }
            return new Rect(i11, i12, i10, i13);
        }
        return null;
    }

    @Override // vd.a
    public final int f() {
        return this.f54230a.zzb();
    }

    @Override // vd.a
    public final a.j g() {
        zzsj zzi = this.f54230a.zzi();
        if (zzi != null) {
            return new a.j(zzi.zza(), zzi.zzb());
        }
        return null;
    }

    @Override // vd.a
    public final int getFormat() {
        return this.f54230a.zza();
    }

    @Override // vd.a
    public final a.k getUrl() {
        zzsk zzj = this.f54230a.zzj();
        if (zzj != null) {
            return new a.k(zzj.zza(), zzj.zzb());
        }
        return null;
    }

    @Override // vd.a
    public final a.d h() {
        List arrayList;
        zzsd zzd = this.f54230a.zzd();
        a.h hVar = null;
        if (zzd == null) {
            return null;
        }
        zzsh zza = zzd.zza();
        if (zza != null) {
            hVar = new a.h(zza.zzb(), zza.zzf(), zza.zze(), zza.zza(), zza.zzd(), zza.zzc(), zza.zzg());
        }
        a.h hVar2 = hVar;
        String zzb = zzd.zzb();
        String zzc = zzd.zzc();
        zzsi[] zzf = zzd.zzf();
        ArrayList arrayList2 = new ArrayList();
        if (zzf != null) {
            for (zzsi zzsiVar : zzf) {
                if (zzsiVar != null) {
                    arrayList2.add(new a.i(zzsiVar.zzb(), zzsiVar.zza()));
                }
            }
        }
        zzsf[] zze = zzd.zze();
        ArrayList arrayList3 = new ArrayList();
        if (zze != null) {
            for (zzsf zzsfVar : zze) {
                if (zzsfVar != null) {
                    arrayList3.add(new a.f(zzsfVar.zza(), zzsfVar.zzb(), zzsfVar.zzd(), zzsfVar.zzc()));
                }
            }
        }
        if (zzd.zzg() != null) {
            arrayList = Arrays.asList((String[]) Preconditions.checkNotNull(zzd.zzg()));
        } else {
            arrayList = new ArrayList();
        }
        List list = arrayList;
        zzsa[] zzd2 = zzd.zzd();
        ArrayList arrayList4 = new ArrayList();
        if (zzd2 != null) {
            for (zzsa zzsaVar : zzd2) {
                if (zzsaVar != null) {
                    arrayList4.add(new a.C0722a(zzsaVar.zza(), zzsaVar.zzb()));
                }
            }
        }
        return new a.d(hVar2, zzb, zzc, arrayList2, arrayList3, list, arrayList4);
    }

    @Override // vd.a
    public final Point[] i() {
        return this.f54230a.zzo();
    }

    @Override // vd.a
    public final a.f j() {
        zzsf zzf = this.f54230a.zzf();
        if (zzf == null) {
            return null;
        }
        return new a.f(zzf.zza(), zzf.zzb(), zzf.zzd(), zzf.zzc());
    }

    @Override // vd.a
    public final a.g k() {
        zzsg zzg = this.f54230a.zzg();
        if (zzg != null) {
            return new a.g(zzg.zza(), zzg.zzb());
        }
        return null;
    }

    @Override // vd.a
    public final a.l l() {
        zzsl zzk = this.f54230a.zzk();
        if (zzk != null) {
            return new a.l(zzk.zzc(), zzk.zzb(), zzk.zza());
        }
        return null;
    }
}
