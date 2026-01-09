package e3;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
/* compiled from: MemorySizeCalculator.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final int f41826a;

    /* renamed from: b  reason: collision with root package name */
    private final int f41827b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f41828c;

    /* renamed from: d  reason: collision with root package name */
    private final int f41829d;

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: i  reason: collision with root package name */
        static final int f41830i;

        /* renamed from: a  reason: collision with root package name */
        final Context f41831a;

        /* renamed from: b  reason: collision with root package name */
        ActivityManager f41832b;

        /* renamed from: c  reason: collision with root package name */
        c f41833c;

        /* renamed from: e  reason: collision with root package name */
        float f41835e;

        /* renamed from: d  reason: collision with root package name */
        float f41834d = 2.0f;

        /* renamed from: f  reason: collision with root package name */
        float f41836f = 0.4f;

        /* renamed from: g  reason: collision with root package name */
        float f41837g = 0.33f;

        /* renamed from: h  reason: collision with root package name */
        int f41838h = 4194304;

        static {
            int i10;
            if (Build.VERSION.SDK_INT < 26) {
                i10 = 4;
            } else {
                i10 = 1;
            }
            f41830i = i10;
        }

        public a(Context context) {
            this.f41835e = f41830i;
            this.f41831a = context;
            this.f41832b = (ActivityManager) context.getSystemService("activity");
            this.f41833c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && i.e(this.f41832b)) {
                this.f41835e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final DisplayMetrics f41839a;

        b(DisplayMetrics displayMetrics) {
            this.f41839a = displayMetrics;
        }

        @Override // e3.i.c
        public int a() {
            return this.f41839a.heightPixels;
        }

        @Override // e3.i.c
        public int b() {
            return this.f41839a.widthPixels;
        }
    }

    /* compiled from: MemorySizeCalculator.java */
    /* loaded from: classes.dex */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        int i10;
        boolean z10;
        this.f41828c = aVar.f41831a;
        if (e(aVar.f41832b)) {
            i10 = aVar.f41838h / 2;
        } else {
            i10 = aVar.f41838h;
        }
        this.f41829d = i10;
        int c10 = c(aVar.f41832b, aVar.f41836f, aVar.f41837g);
        float b10 = aVar.f41833c.b() * aVar.f41833c.a() * 4;
        int round = Math.round(aVar.f41835e * b10);
        int round2 = Math.round(b10 * aVar.f41834d);
        int i11 = c10 - i10;
        int i12 = round2 + round;
        if (i12 <= i11) {
            this.f41827b = round2;
            this.f41826a = round;
        } else {
            float f10 = i11;
            float f11 = aVar.f41835e;
            float f12 = aVar.f41834d;
            float f13 = f10 / (f11 + f12);
            this.f41827b = Math.round(f12 * f13);
            this.f41826a = Math.round(f13 * aVar.f41835e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f41827b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f41826a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            if (i12 > c10) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            sb2.append(", max size: ");
            sb2.append(f(c10));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f41832b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f41832b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        boolean e10 = e(activityManager);
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (e10) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f41828c, i10);
    }

    public int a() {
        return this.f41829d;
    }

    public int b() {
        return this.f41826a;
    }

    public int d() {
        return this.f41827b;
    }
}
