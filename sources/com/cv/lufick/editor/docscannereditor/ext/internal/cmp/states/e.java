package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.FieldEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.CropRotateSurface;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.util.Iterator;
import org.greenrobot.eventbus.ThreadMode;
import u6.e0;
import u6.o0;
/* compiled from: CropRotateState.java */
/* loaded from: classes2.dex */
public class e extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d implements m.e {
    public static final Parcelable.Creator<e> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    i7.g f14631a;
    @d.b(isNonHasChangesMarker = true)

    /* renamed from: b  reason: collision with root package name */
    double f14632b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    boolean f14633c;
    @d.b

    /* renamed from: d  reason: collision with root package name */
    boolean f14634d;
    @d.b

    /* renamed from: e  reason: collision with root package name */
    protected int f14635e;
    @d.b

    /* renamed from: f  reason: collision with root package name */
    float f14636f;

    /* renamed from: g  reason: collision with root package name */
    double f14637g;
    @d.b(strategy = FieldEnum.CLONE_INV_PROCESSOR)

    /* renamed from: h  reason: collision with root package name */
    g7.a f14638h;

    /* renamed from: i  reason: collision with root package name */
    Rect f14639i;

    /* renamed from: j  reason: collision with root package name */
    WeakReference<CropRotateSurface> f14640j;

    /* renamed from: k  reason: collision with root package name */
    RectF f14641k;

    /* renamed from: l  reason: collision with root package name */
    g7.b f14642l;

    /* compiled from: CropRotateState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e() {
        super(o0.class);
        init();
    }

    private void a(g7.c cVar, Rect rect) {
        double width = cVar.width();
        double height = cVar.height();
        double d10 = width / height;
        boolean z10 = true;
        boolean z11 = false;
        if (!e().i()) {
            double doubleValue = e().g().doubleValue();
            if (d10 != doubleValue) {
                if (doubleValue >= d10) {
                    height = width / doubleValue;
                } else {
                    if (doubleValue < d10) {
                        width = height * doubleValue;
                    }
                    d10 = doubleValue;
                }
                z11 = true;
                d10 = doubleValue;
            }
        }
        g7.c L = g7.c.L(cVar);
        this.f14642l.setRotate(B(), cVar.centerX(), cVar.centerY());
        this.f14642l.h(L, rect, true);
        double width2 = L.width();
        double height2 = L.height();
        double d11 = width2 / height2;
        if (d10 >= d11 && width > width2) {
            height = width2 / d10;
            width = width2;
        } else if (d10 <= d11 && height > height2) {
            width = height2 * d10;
            height = height2;
        } else {
            z10 = z11;
        }
        if (z10) {
            double d12 = width / 2.0d;
            double d13 = height / 2.0d;
            cVar.set((float) (cVar.centerX() - d12), (float) (cVar.centerY() - d13), (float) (cVar.centerX() + d12), (float) (cVar.centerY() + d13));
        }
        L.U(cVar);
        this.f14642l.setRotate(B(), L.centerX(), L.centerY());
        this.f14642l.mapRect(L);
        L.d0(rect);
        cVar.X(L.centerX(), L.centerY());
        L.N();
    }

    public g7.a A() {
        return this.f14638h;
    }

    public float B() {
        return ((this.f14635e + this.f14636f) + 360.0f) % 360.0f;
    }

    public boolean C() {
        return this.f14634d;
    }

    public boolean D() {
        return this.f14633c;
    }

    public void E() {
        getEventBus().p(new o0.b());
    }

    protected void F(n nVar, l lVar) {
        Rect A = nVar.A();
        this.f14639i = A;
        if (A == null) {
            return;
        }
        i7.g e10 = e();
        G(e10);
        this.f14637g = Math.min(1.0d, 64.0d / Math.min(lVar.o(), lVar.l()));
        float abs = Math.abs(e10.g().floatValue() - (this.f14639i.width() / this.f14639i.height()));
        if (!e10.i() && abs > 0.01d && com.cv.lufick.editor.activity.a.f14048e != EDITING_MODE.PASSPORT_PHOTO_EDITING) {
            Iterator<com.mikepenz.fastadapter.items.a> it2 = ((f) getSettingsModel(f.class)).j().iterator();
            m7.e eVar = null;
            while (it2.hasNext()) {
                com.mikepenz.fastadapter.items.a next = it2.next();
                if (next instanceof m7.e) {
                    eVar = (m7.e) next;
                }
            }
            if (eVar != null) {
                ((k) getStateModel(k.class)).z(eVar);
            } else {
                ((k) getStateModel(k.class)).z(new m7.e(R.string.crop_rotate, k2.i(CommunityMaterial.Icon.cmd_crop_rotate)));
            }
        }
        saveInitState();
    }

    public e G(i7.g gVar) {
        this.f14631a = gVar;
        if (gVar.i()) {
            this.f14634d = false;
        } else {
            this.f14634d = true;
            BigDecimal g10 = gVar.g();
            if (g10 != null) {
                this.f14632b = g10.doubleValue();
            } else {
                this.f14632b = -1.0d;
            }
        }
        getEventBus().p(new o0.a());
        return this;
    }

    public void H(g7.c cVar) {
        g7.a A = A();
        A.o(this.f14639i, cVar);
        M(A);
    }

    public void I(g7.b bVar, g7.c cVar) {
        this.f14641k.set(cVar);
        bVar.a().j(this.f14641k, false);
        this.f14638h.o(this.f14639i, this.f14641k);
        M(this.f14638h);
    }

    public void J(boolean z10) {
        this.f14633c = z10;
        getEventBus().p(new o0.d());
    }

    public void K(float f10) {
        this.f14636f = f10;
        getEventBus().p(new o0.f());
    }

    public void L(int i10) {
        boolean z10;
        if (this.f14635e % SubsamplingScaleImageView.ORIENTATION_180 != i10 % SubsamplingScaleImageView.ORIENTATION_180) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            g7.c h10 = h(g7.c.I());
            h10.set(h10.centerX() - (h10.height() / 2.0f), h10.centerY() - (h10.width() / 2.0f), h10.centerX() + (h10.height() / 2.0f), h10.centerY() + (h10.width() / 2.0f));
            H(h10);
            h10.N();
            if (!this.f14634d) {
                this.f14632b = 1.0d / this.f14632b;
                this.f14635e = i10;
                getEventBus().p(new o0.f());
                getEventBus().p(new o0.c());
                return;
            }
            double d10 = 1.0d / this.f14632b;
            Iterator<i7.g> it2 = ((f) getSettingsModel(f.class)).e().iterator();
            while (it2.hasNext()) {
                i7.g next = it2.next();
                if (Math.abs(next.g().doubleValue() - d10) < 0.01d) {
                    this.f14631a = next;
                    this.f14632b = next.g().doubleValue();
                    this.f14635e = i10;
                    getEventBus().p(new o0.f());
                    getEventBus().p(new o0.c());
                    getEventBus().p(new o0.a());
                }
            }
            return;
        }
        this.f14635e = i10;
        getEventBus().p(new o0.f());
    }

    public void M(g7.a aVar) {
        double d10;
        if (aVar.B() < this.f14637g || aVar.l() < this.f14637g) {
            double B = aVar.B() / aVar.l();
            int i10 = (B > 1.0d ? 1 : (B == 1.0d ? 0 : -1));
            double d11 = this.f14637g;
            if (i10 > 0) {
                d11 *= B;
            }
            double d12 = d11 / 2.0d;
            if (i10 > 0) {
                d10 = this.f14637g;
            } else {
                d10 = this.f14637g / B;
            }
            double d13 = d10 / 2.0d;
            aVar.m(aVar.h() - d12, aVar.i() - d13, aVar.h() + d12, aVar.i() + d13);
        }
        this.f14638h = aVar;
        getEventBus().p(new o0.c());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        return null;
    }

    public void callPreviewDirty() {
        getEventBus().p(new o0.e());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public i7.g e() {
        i7.g gVar = this.f14631a;
        if (gVar == null) {
            return ((f) getStateModel(f.class)).e().get(0);
        }
        return gVar;
    }

    public double g() {
        double d10 = this.f14632b;
        if (d10 == -1.0d) {
            return ((l) getStateModel(l.class)).g();
        }
        return d10;
    }

    public g7.c h(g7.c cVar) {
        return i(cVar, this.f14639i);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        if (this.f14638h.A(0.0d, 0.0d, 1.0d, 1.0d) && Math.abs(this.f14636f) <= 0.001f && this.f14635e == 0 && !this.f14633c) {
            return false;
        }
        return true;
    }

    public g7.c i(g7.c cVar, Rect rect) {
        A().j(cVar, rect);
        a(cVar, rect);
        return cVar;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14631a = null;
        this.f14632b = -1.0d;
        this.f14633c = false;
        this.f14634d = false;
        this.f14635e = 0;
        this.f14636f = 0.0f;
        this.f14637g = 0.0d;
        this.f14638h = new g7.a(0.0d, 0.0d, 1.0d, 1.0d, 1.0d);
        this.f14639i = new Rect();
        this.f14640j = new WeakReference<>(null);
        this.f14641k = new RectF();
        this.f14642l = new g7.b();
    }

    public g7.c j(g7.c cVar, g7.b bVar) {
        return l(cVar, bVar, this.f14639i);
    }

    public g7.c l(g7.c cVar, g7.b bVar, Rect rect) {
        i(cVar, rect);
        bVar.j(cVar, false);
        return cVar;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: m */
    public CropRotateSurface getLayer() {
        return this.f14640j.get();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: o */
    public CropRotateSurface c0(Context context) {
        CropRotateSurface layer = getLayer();
        if (layer == null) {
            CropRotateSurface cropRotateSurface = new CropRotateSurface(context);
            this.f14640j = new WeakReference<>(cropRotateSurface);
            return cropRotateSurface;
        }
        return layer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
        if (this.f14631a == null) {
            this.f14631a = ((f) bVar.g(f.class)).e().get(0);
        }
        getEventBus().p(new o0.b());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f14640j = new WeakReference<>(null);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(e0 e0Var) {
        F((n) getStateModel(n.class), (l) getStateModel(l.class));
    }

    public float p() {
        return this.f14636f;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14100c.equals(((n) getStateModel(n.class)).z());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f14631a, i10);
        parcel.writeDouble(this.f14632b);
        parcel.writeByte(this.f14633c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f14634d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f14635e);
        parcel.writeFloat(this.f14636f);
        parcel.writeDouble(this.f14637g);
        parcel.writeParcelable(this.f14638h, i10);
        parcel.writeParcelable(this.f14639i, i10);
        parcel.writeParcelable(this.f14641k, i10);
    }

    public int z() {
        return this.f14635e;
    }

    protected e(Parcel parcel) {
        super(parcel);
        init();
        this.f14631a = (i7.g) parcel.readParcelable(i7.g.class.getClassLoader());
        this.f14632b = parcel.readDouble();
        this.f14633c = parcel.readByte() != 0;
        this.f14634d = parcel.readByte() != 0;
        this.f14635e = parcel.readInt();
        this.f14636f = parcel.readFloat();
        this.f14637g = parcel.readDouble();
        this.f14638h = (g7.a) parcel.readParcelable(g7.a.class.getClassLoader());
        this.f14639i = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        this.f14641k = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
    }
}
