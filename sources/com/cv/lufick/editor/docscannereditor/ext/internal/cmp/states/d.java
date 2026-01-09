package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import java.lang.ref.WeakReference;
import org.greenrobot.eventbus.ThreadMode;
import u6.d0;
/* compiled from: CopyPasteState.java */
/* loaded from: classes2.dex */
public class d extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d implements m.e {
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    float f14616a;

    /* renamed from: b  reason: collision with root package name */
    double f14617b;

    /* renamed from: c  reason: collision with root package name */
    double f14618c;

    /* renamed from: d  reason: collision with root package name */
    double f14619d;

    /* renamed from: e  reason: collision with root package name */
    double f14620e;

    /* renamed from: f  reason: collision with root package name */
    double f14621f;

    /* renamed from: g  reason: collision with root package name */
    double f14622g;

    /* renamed from: h  reason: collision with root package name */
    double f14623h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f14624i;

    /* renamed from: j  reason: collision with root package name */
    boolean f14625j;

    /* renamed from: k  reason: collision with root package name */
    boolean f14626k;

    /* renamed from: l  reason: collision with root package name */
    WeakReference<u7.e> f14627l;

    /* compiled from: CopyPasteState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<d> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public d[] newArray(int i10) {
            return new d[i10];
        }
    }

    /* compiled from: CopyPasteState.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f14628a;

        /* renamed from: b  reason: collision with root package name */
        private final float f14629b = e();

        public b(Rect rect) {
            this.f14628a = rect;
        }

        public float a() {
            return ((float) d.this.f14623h) * Math.min(this.f14628a.width(), this.f14628a.height());
        }

        public float b() {
            return ((float) d.this.f14622g) * Math.min(this.f14628a.width(), this.f14628a.height());
        }

        public float c() {
            return a() * (e() / d());
        }

        public float d() {
            return this.f14629b;
        }

        public float e() {
            return ((float) d.this.f14621f) * Math.min(this.f14628a.width(), this.f14628a.height());
        }

        public float f() {
            return d.this.f14616a;
        }

        public float g() {
            return (((float) d.this.f14617b) * this.f14628a.width()) + this.f14628a.left;
        }

        public float h() {
            return (((float) d.this.f14618c) * this.f14628a.height()) + this.f14628a.top;
        }

        public float i() {
            return b() * (e() / d());
        }

        public void j(float f10, float f11, float f12, float f13) {
            if (this.f14628a.width() != 0 && this.f14628a.height() != 0) {
                Rect rect = this.f14628a;
                Rect rect2 = this.f14628a;
                d dVar = d.this;
                dVar.i((f10 - rect.left) / rect.width(), (f11 - rect2.top) / rect2.height(), f12, f13 / Math.min(this.f14628a.width(), this.f14628a.height()), dVar.f14622g, dVar.f14623h);
            }
        }

        public void k(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f14628a.width() != 0 && this.f14628a.height() != 0) {
                Rect rect = this.f14628a;
                Rect rect2 = this.f14628a;
                d.this.i((f10 - rect.left) / rect.width(), (f11 - rect2.top) / rect2.height(), f12, d.this.f14621f, f14 / Math.min(this.f14628a.width(), this.f14628a.height()), f15 / Math.min(this.f14628a.width(), this.f14628a.height()));
            }
        }
    }

    public d() {
        super(u6.c.class);
        init();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        return m7.d.class;
    }

    public void a(z7.g gVar) {
        if (getLayer() != null) {
            getLayer().w(gVar);
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public b e(Rect rect) {
        return new b(rect);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: g */
    public u7.e getLayer() {
        return this.f14627l.get();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: h */
    public u7.e c0(Context context) {
        u7.e layer = getLayer();
        if (layer == null) {
            u7.e eVar = new u7.e(context, this);
            this.f14627l = new WeakReference<>(eVar);
            return eVar;
        }
        return layer;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        return false;
    }

    public d i(double d10, double d11, float f10, double d12, double d13, double d14) {
        this.f14617b = d10;
        this.f14618c = d11;
        this.f14621f = d12;
        this.f14616a = f10;
        this.f14622g = d13;
        this.f14623h = d14;
        this.f14624i = true;
        if (getLayer() != null) {
            getLayer().u();
        }
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14627l = new WeakReference<>(null);
        this.f14625j = false;
        this.f14616a = 0.0f;
        this.f14617b = 0.5d;
        this.f14618c = 0.5d;
        this.f14619d = 0.5d;
        this.f14620e = 0.5d;
        this.f14621f = 0.75d;
        this.f14622g = 1.0d;
        this.f14623h = 1.0d;
        this.f14626k = false;
    }

    public boolean isMoveMode() {
        return this.f14626k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f14627l = new WeakReference<>(null);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMassageEvent(d0 d0Var) {
        boolean z10;
        if (((n) getStateModel(n.class)).z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14109l) {
            z10 = true;
        } else {
            z10 = false;
        }
        s0(z10);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return this.f14625j;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
        this.f14625j = z10;
        if (z10 && getLayer() != null) {
            getLayer().F();
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    protected d(Parcel parcel) {
        super(parcel);
        init();
    }
}
