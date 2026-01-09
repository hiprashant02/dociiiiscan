package t7;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.FieldEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import java.lang.ref.WeakReference;
import m7.o;
import m7.p;
import u6.n0;
/* compiled from: TextSurfaceState.java */
/* loaded from: classes2.dex */
public class j extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d implements i {
    public static final Parcelable.Creator<j> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    float f52917a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    double f52918b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    double f52919c;
    @d.b

    /* renamed from: d  reason: collision with root package name */
    double f52920d;
    @d.b

    /* renamed from: e  reason: collision with root package name */
    double f52921e;
    @d.b

    /* renamed from: f  reason: collision with root package name */
    boolean f52922f;
    @d.b(strategy = FieldEnum.CLONE_INV_PROCESSOR)

    /* renamed from: g  reason: collision with root package name */
    StickerConfigInterface f52923g;
    @d.b

    /* renamed from: h  reason: collision with root package name */
    h f52924h;
    @d.b

    /* renamed from: i  reason: collision with root package name */
    int f52925i;
    @d.b

    /* renamed from: j  reason: collision with root package name */
    int f52926j;

    /* renamed from: k  reason: collision with root package name */
    boolean f52927k;

    /* renamed from: l  reason: collision with root package name */
    boolean f52928l;

    /* renamed from: m  reason: collision with root package name */
    WeakReference<v7.b> f52929m;

    /* compiled from: TextSurfaceState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<j> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public j[] newArray(int i10) {
            return new j[i10];
        }
    }

    /* compiled from: TextSurfaceState.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f52930a;

        public b(Rect rect) {
            this.f52930a = rect;
        }

        public float a() {
            return j.this.i();
        }

        public float b() {
            return ((float) j.this.j()) * Math.min(this.f52930a.width(), this.f52930a.height());
        }

        public float c() {
            return ((float) j.this.l()) * Math.min(this.f52930a.width(), this.f52930a.height());
        }

        public float d() {
            return (((float) j.this.f52918b) * this.f52930a.width()) + this.f52930a.left;
        }

        public float e() {
            return (((float) j.this.f52919c) * this.f52930a.height()) + this.f52930a.top;
        }

        public boolean f() {
            return j.this.o();
        }

        public void g(float f10, float f11, float f12, float f13) {
            if (this.f52930a.width() != 0 && this.f52930a.height() != 0) {
                Rect rect = this.f52930a;
                double width = (f10 - rect.left) / rect.width();
                Rect rect2 = this.f52930a;
                j.this.p(width, (f11 - rect2.top) / rect2.height(), f12, f13 / Math.min(this.f52930a.width(), this.f52930a.height()));
            }
        }

        public void h(float f10, float f11, float f12, float f13, float f14) {
            if (this.f52930a.width() != 0 && this.f52930a.height() != 0) {
                Rect rect = this.f52930a;
                double width = (f10 - rect.left) / rect.width();
                Rect rect2 = this.f52930a;
                j.this.z(width, (f11 - rect2.top) / rect2.height(), f12, f13 / Math.min(this.f52930a.width(), this.f52930a.height()), f14 / Math.min(this.f52930a.width(), this.f52930a.height()));
            }
        }

        public void i(float f10) {
            if (this.f52930a.width() != 0 && this.f52930a.height() != 0) {
                j.this.C(f10 / Math.min(this.f52930a.width(), this.f52930a.height()));
            }
        }
    }

    public j(TextDrawModel textDrawModel) {
        super(n0.class);
        init();
        this.f52923g = textDrawModel;
    }

    @Override // t7.i
    /* renamed from: A */
    public j R0(StickerConfigInterface stickerConfigInterface) {
        this.f52923g = stickerConfigInterface;
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).Z();
        }
        return this;
    }

    @Override // t7.i
    /* renamed from: B */
    public j T(float f10) {
        this.f52917a = f10;
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
        }
        return this;
    }

    public void C(double d10) {
        this.f52921e = d10;
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).Z();
        }
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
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
    public j v() {
        this.f52922f = !o();
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
        }
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b c0(Context context) {
        v7.b layer = getLayer();
        if (layer == null) {
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f fVar = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f(context, this);
            this.f52929m = new WeakReference<>(fVar);
            return fVar;
        }
        return layer;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // t7.i
    /* renamed from: e */
    public j t() {
        this.f52917a = (this.f52917a + 180.0f) % 360.0f;
        this.f52922f = !o();
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
        }
        return this;
    }

    public b g(Rect rect) {
        return new b(rect);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b getLayer() {
        return this.f52929m.get();
    }

    public h h() {
        if (this.f52924h == null) {
            this.f52924h = new h();
        }
        return this.f52924h;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        return false;
    }

    public float i() {
        return this.f52917a;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f52917a = 0.0f;
        this.f52918b = 0.5d;
        this.f52919c = 0.5d;
        this.f52920d = 0.05000000074505806d;
        this.f52921e = -1.0d;
        this.f52922f = false;
        this.f52924h = null;
        this.f52925i = 0;
        this.f52926j = 0;
        this.f52927k = false;
        this.f52928l = false;
        this.f52929m = new WeakReference<>(null);
    }

    public double j() {
        return Math.min(Math.max(this.f52920d, 0.002d), 1.5d);
    }

    public double l() {
        return this.f52921e;
    }

    public boolean m() {
        return this.f52928l;
    }

    public boolean o() {
        return this.f52922f;
    }

    @Override // t7.i
    public int o0() {
        return this.f52925i;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f52929m = new WeakReference<>(null);
    }

    public j p(double d10, double d11, float f10, double d12) {
        this.f52928l = true;
        this.f52918b = d10;
        this.f52919c = d11;
        this.f52917a = f10;
        if (this.f52920d != d12) {
            this.f52920d = d12;
        }
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
        }
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return this.f52927k;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void revertState(d.c cVar) {
        super.revertState(cVar);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
        this.f52927k = z10;
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
        }
    }

    @Override // t7.i
    public StickerConfigInterface u0() {
        return this.f52923g;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f52917a);
        parcel.writeDouble(this.f52918b);
        parcel.writeDouble(this.f52919c);
        parcel.writeDouble(this.f52920d);
        parcel.writeDouble(this.f52921e);
        parcel.writeByte(this.f52922f ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f52923g, i10);
        parcel.writeParcelable(this.f52924h, i10);
        parcel.writeInt(this.f52925i);
        parcel.writeInt(this.f52926j);
        parcel.writeByte(this.f52927k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f52928l ? (byte) 1 : (byte) 0);
    }

    public j z(double d10, double d11, float f10, double d12, double d13) {
        boolean z10 = true;
        this.f52928l = true;
        this.f52918b = d10;
        this.f52919c = d11;
        this.f52917a = f10;
        if (this.f52920d != d12) {
            this.f52920d = d12;
            z10 = false;
        }
        if (this.f52921e != d13) {
            this.f52921e = d13;
            if (z10 && getLayer() != null) {
                ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).Z();
            }
        }
        if (getLayer() != null) {
            ((com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.f) getLayer()).u();
        }
        return this;
    }

    protected j(Parcel parcel) {
        super(parcel);
        init();
        this.f52917a = parcel.readFloat();
        this.f52918b = parcel.readDouble();
        this.f52919c = parcel.readDouble();
        this.f52920d = parcel.readDouble();
        this.f52921e = parcel.readDouble();
        this.f52922f = parcel.readByte() != 0;
        this.f52923g = (StickerConfigInterface) parcel.readParcelable(StickerConfigInterface.class.getClassLoader());
        this.f52924h = (h) parcel.readParcelable(h.class.getClassLoader());
        this.f52925i = parcel.readInt();
        this.f52926j = parcel.readInt();
        this.f52927k = parcel.readByte() != 0;
        this.f52928l = parcel.readByte() != 0;
    }
}
