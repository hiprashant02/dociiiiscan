package t7;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.FieldEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import java.lang.ref.WeakReference;
import m7.o;
import m7.p;
import org.opencv.android.LoaderCallbackInterface;
import u6.m;
/* compiled from: ImgStickerSurfaceState.java */
/* loaded from: classes2.dex */
public class f extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d implements i {
    public static final Parcelable.Creator<f> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    float f52886a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    double f52887b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    double f52888c;
    @d.b

    /* renamed from: d  reason: collision with root package name */
    double f52889d;
    @d.b

    /* renamed from: e  reason: collision with root package name */
    double f52890e;
    @d.b

    /* renamed from: f  reason: collision with root package name */
    double f52891f;
    @d.b

    /* renamed from: g  reason: collision with root package name */
    boolean f52892g;
    @d.b(strategy = FieldEnum.CLONE_INV_PROCESSOR)

    /* renamed from: h  reason: collision with root package name */
    StickerConfigInterface f52893h;
    @d.b

    /* renamed from: i  reason: collision with root package name */
    h f52894i;

    /* renamed from: j  reason: collision with root package name */
    h f52895j;

    /* renamed from: k  reason: collision with root package name */
    h f52896k;
    @d.b

    /* renamed from: l  reason: collision with root package name */
    int f52897l;
    @d.b

    /* renamed from: m  reason: collision with root package name */
    int f52898m;
    @d.b

    /* renamed from: n  reason: collision with root package name */
    float f52899n;
    @d.b

    /* renamed from: o  reason: collision with root package name */
    float f52900o;
    @d.b

    /* renamed from: p  reason: collision with root package name */
    float f52901p;
    @d.b

    /* renamed from: q  reason: collision with root package name */
    int f52902q;
    @d.b

    /* renamed from: r  reason: collision with root package name */
    int f52903r;
    @d.b

    /* renamed from: s  reason: collision with root package name */
    ImageBlendModesEnum f52904s;
    @d.b

    /* renamed from: t  reason: collision with root package name */
    int f52905t;

    /* renamed from: u  reason: collision with root package name */
    boolean f52906u;

    /* renamed from: v  reason: collision with root package name */
    boolean f52907v;

    /* renamed from: w  reason: collision with root package name */
    double f52908w;

    /* renamed from: x  reason: collision with root package name */
    private WeakReference<v7.b> f52909x;

    /* renamed from: y  reason: collision with root package name */
    float f52910y;

    /* renamed from: z  reason: collision with root package name */
    public StickerOpenMode f52911z;

    /* compiled from: ImgStickerSurfaceState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public f[] newArray(int i10) {
            return new f[i10];
        }
    }

    /* compiled from: ImgStickerSurfaceState.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f52912a;

        public b(Rect rect) {
            this.f52912a = rect;
        }

        public float a() {
            return ((float) f.this.p()) * Math.min(this.f52912a.width(), this.f52912a.height());
        }

        public float b() {
            return f.this.o();
        }

        public float c() {
            return (((float) f.this.f52887b) * this.f52912a.width()) + this.f52912a.left;
        }

        public float d() {
            return (((float) f.this.f52888c) * this.f52912a.height()) + this.f52912a.top;
        }

        public boolean e() {
            return f.this.A();
        }

        public void f(float f10, float f11, float f12, float f13) {
            if (this.f52912a.width() != 0 && this.f52912a.height() != 0) {
                Rect rect = this.f52912a;
                double width = (f10 - rect.left) / rect.width();
                Rect rect2 = this.f52912a;
                f.this.G(width, (f11 - rect2.top) / rect2.height(), f12, f13 / Math.min(this.f52912a.width(), this.f52912a.height()));
            }
        }
    }

    public f(StickerConfigInterface stickerConfigInterface) {
        super(m.class);
        init();
        this.f52893h = stickerConfigInterface;
    }

    public boolean A() {
        return this.f52892g;
    }

    public void B(ImageBlendModesEnum imageBlendModesEnum) {
        this.f52904s = imageBlendModesEnum;
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
    }

    public void C(float f10) {
        this.f52900o = f10;
        L();
    }

    public void D(int i10) {
        this.f52903r = i10;
        if (getLayer() != null) {
            ((u7.i) getLayer()).K();
        }
    }

    public void E(float f10) {
        this.f52910y = f10;
        if (getLayer() != null) {
            ((u7.i) getLayer()).K();
        }
    }

    public void F(int i10) {
        this.f52902q = i10;
        if (getLayer() != null) {
            ((u7.i) getLayer()).K();
        }
    }

    public f G(double d10, double d11, float f10, double d12) {
        this.f52887b = d10;
        this.f52888c = d11;
        this.f52891f = d12;
        this.f52886a = f10;
        this.f52907v = true;
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
        return this;
    }

    public void H(float f10) {
        this.f52901p = f10;
        L();
    }

    public void I(double d10) {
        this.f52908w = d10;
    }

    @Override // t7.i
    /* renamed from: J */
    public f R0(StickerConfigInterface stickerConfigInterface) {
        this.f52893h = stickerConfigInterface;
        if (getLayer() != null) {
            ((u7.i) getLayer()).K();
        }
        return this;
    }

    @Override // t7.i
    /* renamed from: K */
    public f T(float f10) {
        this.f52886a = f10;
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
        return this;
    }

    protected void L() {
        this.f52894i.reset();
        int i10 = this.f52897l;
        if (i10 != 0) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            colorMatrix.postConcat(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, Color.red(i10), 0.0f, 0.0f, 0.0f, 0.0f, Color.green(this.f52897l), 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(this.f52897l), 0.0f, 0.0f, 0.0f, Color.alpha(this.f52897l) / 255.0f, 0.0f}));
            this.f52894i.postConcat(colorMatrix);
        } else if (this.f52898m != 0) {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            this.f52894i.setSaturation(0.0f);
            this.f52894i.postConcat(new ColorMatrix(new float[]{Color.red(this.f52898m) / 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, Color.green(this.f52898m) / 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, Color.blue(this.f52898m) / 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, Color.alpha(this.f52898m) / 255.0f, 0.0f}));
            this.f52894i.postConcat(colorMatrix2);
        }
        h hVar = this.f52895j;
        if (hVar != null) {
            this.f52894i.postConcat(hVar);
        }
        this.f52894i.postConcat(l7.b.d(this.f52901p));
        this.f52894i.postConcat(l7.b.b(this.f52899n));
        this.f52894i.postConcat(l7.b.a(this.f52900o));
        h hVar2 = this.f52896k;
        if (hVar2 != null) {
            this.f52894i.postConcat(hVar2);
        }
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        if (u0() instanceof TextDrawModel) {
            return p.class;
        }
        return o.class;
    }

    @Override // t7.i
    /* renamed from: a */
    public f v() {
        this.f52892g = !A();
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b c0(Context context) {
        v7.b layer = getLayer();
        if (layer == null) {
            u7.i iVar = new u7.i(context, this);
            this.f52909x = new WeakReference<>(iVar);
            return iVar;
        }
        return layer;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // t7.i
    /* renamed from: e */
    public f t() {
        this.f52886a = (this.f52886a + 180.0f) % 360.0f;
        this.f52892g = !A();
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
        return this;
    }

    public b g(Rect rect) {
        return new b(rect);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b getLayer() {
        return this.f52909x.get();
    }

    public ImageBlendModesEnum h() {
        return this.f52904s;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        return true;
    }

    public int i() {
        return this.f52903r;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f52886a = 0.0f;
        this.f52887b = 0.5d;
        this.f52888c = 0.5d;
        this.f52889d = 0.5d;
        this.f52890e = 0.5d;
        this.f52891f = 0.75d;
        this.f52892g = false;
        this.f52894i = new h();
        this.f52895j = null;
        this.f52896k = null;
        this.f52897l = 0;
        this.f52898m = 0;
        this.f52899n = 0.0f;
        this.f52900o = 0.0f;
        this.f52901p = 0.0f;
        this.f52906u = false;
        this.f52907v = false;
        this.f52908w = 1.0d;
        this.f52909x = new WeakReference<>(null);
        this.f52902q = LoaderCallbackInterface.INIT_FAILED;
        this.f52903r = 0;
        this.f52905t = 0;
        this.f52904s = ImageBlendModesEnum.NONE;
        this.f52910y = 0.0f;
    }

    public float j() {
        return this.f52910y;
    }

    public int l() {
        return this.f52902q;
    }

    public float m() {
        return this.f52901p;
    }

    public float o() {
        return this.f52886a;
    }

    @Override // t7.i
    public int o0() {
        return this.f52897l;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f52909x = new WeakReference<>(null);
    }

    public double p() {
        return Math.min(Math.max(this.f52891f, 0.01d), 2.5d);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return this.f52906u;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void revertState() {
        super.revertState();
        L();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
        this.f52906u = z10;
        if (getLayer() != null) {
            ((u7.i) getLayer()).u();
        }
    }

    @Override // t7.i
    public StickerConfigInterface u0() {
        return this.f52893h;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f52886a);
        parcel.writeDouble(this.f52887b);
        parcel.writeDouble(this.f52888c);
        parcel.writeDouble(this.f52889d);
        parcel.writeDouble(this.f52890e);
        parcel.writeDouble(this.f52891f);
        parcel.writeByte(this.f52892g ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f52893h, i10);
        parcel.writeParcelable(this.f52894i, i10);
        parcel.writeParcelable(this.f52895j, i10);
        parcel.writeParcelable(this.f52896k, i10);
        parcel.writeInt(this.f52897l);
        parcel.writeInt(this.f52898m);
        parcel.writeFloat(this.f52899n);
        parcel.writeFloat(this.f52900o);
        parcel.writeFloat(this.f52901p);
        parcel.writeInt(this.f52902q);
        parcel.writeInt(this.f52903r);
        ImageBlendModesEnum imageBlendModesEnum = this.f52904s;
        if (imageBlendModesEnum == null) {
            ordinal = -1;
        } else {
            ordinal = imageBlendModesEnum.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeInt(this.f52905t);
        parcel.writeByte(this.f52906u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f52907v ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.f52908w);
        parcel.writeFloat(this.f52910y);
    }

    public boolean z() {
        return this.f52907v;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void revertState(d.c cVar) {
        super.revertState(cVar);
        L();
    }

    protected f(Parcel parcel) {
        super(parcel);
        init();
        this.f52886a = parcel.readFloat();
        this.f52887b = parcel.readDouble();
        this.f52888c = parcel.readDouble();
        this.f52889d = parcel.readDouble();
        this.f52890e = parcel.readDouble();
        this.f52891f = parcel.readDouble();
        this.f52892g = parcel.readByte() != 0;
        this.f52893h = (StickerConfigInterface) parcel.readParcelable(StickerConfigInterface.class.getClassLoader());
        this.f52894i = (h) parcel.readParcelable(h.class.getClassLoader());
        this.f52895j = (h) parcel.readParcelable(h.class.getClassLoader());
        this.f52896k = (h) parcel.readParcelable(h.class.getClassLoader());
        this.f52897l = parcel.readInt();
        this.f52898m = parcel.readInt();
        this.f52899n = parcel.readFloat();
        this.f52900o = parcel.readFloat();
        this.f52901p = parcel.readFloat();
        this.f52902q = parcel.readInt();
        this.f52903r = parcel.readInt();
        int readInt = parcel.readInt();
        this.f52904s = readInt == -1 ? null : ImageBlendModesEnum.values()[readInt];
        this.f52905t = parcel.readInt();
        this.f52906u = parcel.readByte() != 0;
        this.f52907v = parcel.readByte() != 0;
        this.f52908w = parcel.readDouble();
        this.f52910y = parcel.readFloat();
        L();
    }
}
