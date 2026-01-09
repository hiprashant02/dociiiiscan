package zd;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsa;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzse;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List f55845a;

    /* renamed from: b  reason: collision with root package name */
    private final String f55846b;

    /* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
    /* loaded from: classes2.dex */
    public static class c extends d {

        /* renamed from: e  reason: collision with root package name */
        private final float f55853e;

        /* renamed from: f  reason: collision with root package name */
        private final float f55854f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c(zzsk zzskVar, Matrix matrix) {
            super(zzskVar.zzd(), zzskVar.zzc(), zzskVar.zze(), "", matrix);
            this.f55853e = zzskVar.zzb();
            this.f55854f = zzskVar.zza();
        }
    }

    /* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
    /* loaded from: classes2.dex */
    static class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f55855a;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f55856b;

        /* renamed from: c  reason: collision with root package name */
        private final Point[] f55857c;

        /* renamed from: d  reason: collision with root package name */
        private final String f55858d;

        d(String str, Rect rect, List list, String str2, Matrix matrix) {
            this.f55855a = str;
            Rect rect2 = new Rect(rect);
            if (matrix != null) {
                yd.b.c(rect2, matrix);
            }
            this.f55856b = rect2;
            Point[] pointArr = new Point[list.size()];
            for (int i10 = 0; i10 < list.size(); i10++) {
                pointArr[i10] = new Point((Point) list.get(i10));
            }
            if (matrix != null) {
                yd.b.b(pointArr, matrix);
            }
            this.f55857c = pointArr;
            this.f55858d = str2;
        }

        public Rect a() {
            return this.f55856b;
        }

        public String b() {
            return this.f55858d;
        }

        protected final String c() {
            String str = this.f55855a;
            if (str == null) {
                return "";
            }
            return str;
        }
    }

    public a(zzsg zzsgVar, Matrix matrix) {
        ArrayList arrayList = new ArrayList();
        this.f55845a = arrayList;
        this.f55846b = zzsgVar.zza();
        arrayList.addAll(zzbx.zza(zzsgVar.zzb(), new zd.e(matrix)));
    }

    public String a() {
        return this.f55846b;
    }

    public List<e> b() {
        return Collections.unmodifiableList(this.f55845a);
    }

    public a(String str, List list) {
        ArrayList arrayList = new ArrayList();
        this.f55845a = arrayList;
        arrayList.addAll(list);
        this.f55846b = str;
    }

    /* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
    /* loaded from: classes2.dex */
    public static class b extends d {

        /* renamed from: e  reason: collision with root package name */
        private final List f55850e;

        /* renamed from: f  reason: collision with root package name */
        private final float f55851f;

        /* renamed from: g  reason: collision with root package name */
        private final float f55852g;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(zzse zzseVar, Matrix matrix, float f10, float f11) {
            super(zzseVar.zze(), zzseVar.zzc(), zzseVar.zzf(), zzseVar.zzd(), matrix);
            this.f55850e = zzbx.zza(zzseVar.zzg(), new g(matrix));
            this.f55851f = f10;
            this.f55852g = f11;
        }

        @Override // zd.a.d
        public /* bridge */ /* synthetic */ String b() {
            return super.b();
        }

        public synchronized List<C0766a> d() {
            return this.f55850e;
        }

        public String e() {
            return c();
        }

        public b(String str, Rect rect, List list, String str2, Matrix matrix, List list2, float f10, float f11) {
            super(str, rect, list, str2, matrix);
            this.f55850e = list2;
            this.f55851f = f10;
            this.f55852g = f11;
        }
    }

    /* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
    /* loaded from: classes2.dex */
    public static class e extends d {

        /* renamed from: e  reason: collision with root package name */
        private final List f55859e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public e(zzsa zzsaVar, Matrix matrix) {
            super(zzsaVar.zzc(), zzsaVar.zza(), zzsaVar.zzd(), zzsaVar.zzb(), matrix);
            this.f55859e = zzbx.zza(zzsaVar.zze(), new h(matrix));
        }

        @Override // zd.a.d
        public /* bridge */ /* synthetic */ Rect a() {
            return super.a();
        }

        public synchronized List<b> d() {
            return this.f55859e;
        }

        public String e() {
            return c();
        }

        public e(String str, Rect rect, List list, String str2, Matrix matrix, List list2) {
            super(str, rect, list, str2, matrix);
            this.f55859e = list2;
        }
    }

    /* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
    /* renamed from: zd.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0766a extends d {

        /* renamed from: e  reason: collision with root package name */
        private final List f55847e;

        /* renamed from: f  reason: collision with root package name */
        private final float f55848f;

        /* renamed from: g  reason: collision with root package name */
        private final float f55849g;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0766a(zzsc zzscVar, Matrix matrix) {
            super(zzscVar.zze(), zzscVar.zzc(), zzscVar.zzf(), zzscVar.zzd(), matrix);
            this.f55848f = zzscVar.zzb();
            this.f55849g = zzscVar.zza();
            List zzg = zzscVar.zzg();
            this.f55847e = zzbx.zza(zzg == null ? new ArrayList() : zzg, new f(matrix));
        }

        @Override // zd.a.d
        public /* bridge */ /* synthetic */ Rect a() {
            return super.a();
        }

        public String d() {
            return c();
        }

        public C0766a(String str, Rect rect, List list, String str2, Matrix matrix, float f10, float f11, List list2) {
            super(str, rect, list, str2, matrix);
            this.f55848f = f10;
            this.f55849g = f11;
            this.f55847e = list2;
        }
    }
}
