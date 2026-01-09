package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.model.p;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.FileMimeType;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.ImgInputSrc;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.Callable;
import u6.f0;
import u6.o;
import u6.q;
/* compiled from: SourceImageState.java */
/* loaded from: classes2.dex */
public class l extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d {

    /* renamed from: r  reason: collision with root package name */
    private static Bitmap f14687r;

    /* renamed from: t  reason: collision with root package name */
    private static String f14689t;

    /* renamed from: a  reason: collision with root package name */
    private Bitmap f14690a;

    /* renamed from: b  reason: collision with root package name */
    private int f14691b;

    /* renamed from: c  reason: collision with root package name */
    private int f14692c;

    /* renamed from: d  reason: collision with root package name */
    private int f14693d;

    /* renamed from: e  reason: collision with root package name */
    private int f14694e;

    /* renamed from: f  reason: collision with root package name */
    private int f14695f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f14696g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f14697h;

    /* renamed from: i  reason: collision with root package name */
    private FileMimeType f14698i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f14699j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f14700k;

    /* renamed from: l  reason: collision with root package name */
    private int f14701l;

    /* renamed from: m  reason: collision with root package name */
    private int f14702m;

    /* renamed from: n  reason: collision with root package name */
    public long f14703n;

    /* renamed from: o  reason: collision with root package name */
    public long f14704o;

    /* renamed from: p  reason: collision with root package name */
    public p f14705p;

    /* renamed from: q  reason: collision with root package name */
    public String f14706q;

    /* renamed from: s  reason: collision with root package name */
    private static int f14688s = l7.i.c("imageSourcePathLoad");
    public static final Parcelable.Creator<l> CREATOR = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SourceImageState.java */
    /* loaded from: classes2.dex */
    public class a implements Callable<Object> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            l.this.H();
            l.this.getEventBus().p(new q());
            return null;
        }
    }

    /* compiled from: SourceImageState.java */
    /* loaded from: classes2.dex */
    class b implements Parcelable.Creator<l> {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public l createFromParcel(Parcel parcel) {
            return new l(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public l[] newArray(int i10) {
            return new l[i10];
        }
    }

    public l() {
        super((Class<? extends u6.a>) null);
        this.isRevertible = false;
        init();
    }

    public static boolean A() {
        Bitmap bitmap = f14687r;
        if (bitmap != null && !bitmap.isRecycled()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        int k10;
        int i10;
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(f14689t, options);
        if (options.outWidth <= 0 && options.outHeight <= 0) {
            this.f14697h = true;
            options.outWidth = 1000;
            options.outHeight = 1000;
            this.f14691b = 0;
            k10 = 0;
        } else {
            k10 = q1.k(f14689t);
            try {
                this.f14698i = ImgInputSrc.z(new FileInputStream(new File(f14689t)));
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
        r2.k("infos", "angle load", Integer.valueOf(this.f14691b));
        if (k10 % SubsamplingScaleImageView.ORIENTATION_180 == 0) {
            z10 = false;
        }
        int i11 = options.outWidth;
        this.f14694e = i11;
        int i12 = options.outHeight;
        this.f14695f = i12;
        if (z10) {
            i10 = i12;
        } else {
            i10 = i11;
        }
        this.f14692c = i10;
        if (!z10) {
            i11 = i12;
        }
        this.f14693d = i11;
        this.f14701l = i10;
        this.f14702m = i11;
        this.f14696g = false;
    }

    private void I(n nVar) {
        if (f14689t == null || !nVar.N() || this.f14696g) {
            return;
        }
        this.f14696g = true;
        m2.e.d(new a());
    }

    public static void N(Bitmap bitmap, int i10) {
        int B = w4.B(200, 16);
        try {
            Bitmap bitmap2 = f14687r;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            f14687r = q1.j(bitmap, B, B, i10);
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public static void e() {
        Bitmap bitmap = f14687r;
        if (bitmap != null) {
            bitmap.recycle();
            f14687r = null;
        }
    }

    public static String m() {
        return f14689t;
    }

    public static Bitmap p() {
        if (f14687r == null) {
            f14687r = q1.e(com.cv.lufick.common.helper.c.e(), R.drawable.default_image, Math.round(com.cv.lufick.common.helper.c.e().getDisplayMetrics().density * 64.0f));
        }
        return f14687r;
    }

    public boolean B() {
        if (this.f14692c > 0 && this.f14693d > 0) {
            return true;
        }
        return false;
    }

    public FileMimeType C() {
        return this.f14698i;
    }

    public boolean D() {
        return this.f14699j;
    }

    public boolean E() {
        return this.f14700k;
    }

    public boolean F() {
        return this.f14697h;
    }

    public boolean G() {
        FileMimeType C = C();
        if (C != FileMimeType.PNG && C != FileMimeType.GIF) {
            return false;
        }
        return true;
    }

    public void J(int i10) {
        this.f14702m = i10;
    }

    public void K(int i10) {
        this.f14701l = i10;
    }

    public void L(boolean z10) {
        this.f14700k = z10;
    }

    public l M(String str) {
        f14689t = str;
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double g() {
        int i10;
        int i11 = this.f14692c;
        if (i11 > 0 && (i10 = this.f14693d) > 0) {
            return i11 / i10;
        }
        return 1.0d;
    }

    public int h() {
        return this.f14702m;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        return false;
    }

    public int i() {
        return this.f14701l;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        f14689t = null;
        this.f14691b = 0;
        this.f14692c = -1;
        this.f14693d = -1;
        this.f14694e = -1;
        this.f14695f = -1;
        this.f14696g = false;
        this.f14697h = false;
        this.f14698i = FileMimeType.JPEG;
        this.f14701l = 0;
        this.f14702m = 0;
        this.f14699j = false;
        this.f14700k = false;
    }

    public int j() {
        return this.f14691b;
    }

    public int l() {
        return this.f14693d;
    }

    public int o() {
        return this.f14692c;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        f14687r = null;
    }

    @to.l(sticky = true)
    public void onMassageEvent(o oVar) {
        getEventBus().u(oVar);
        I((n) getStateModel(n.class));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(f14689t);
        parcel.writeLong(this.f14703n);
        parcel.writeLong(this.f14704o);
    }

    public Bitmap z() {
        return this.f14690a;
    }

    @to.l(sticky = true)
    public void onMassageEvent(f0 f0Var) {
        I((n) getStateModel(n.class));
    }

    protected l(Parcel parcel) {
        super(parcel);
        f14689t = parcel.readString();
        this.f14703n = parcel.readLong();
        this.f14704o = parcel.readLong();
    }
}
