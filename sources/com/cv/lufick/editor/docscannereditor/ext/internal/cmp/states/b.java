package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.BlurComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import u6.d;
/* compiled from: BlurState.java */
/* loaded from: classes2.dex */
public class b extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d {
    public static final Parcelable.Creator<b> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    float f14589a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    double f14590b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    double f14591c;
    @d.b

    /* renamed from: d  reason: collision with root package name */
    double f14592d;
    @d.b

    /* renamed from: e  reason: collision with root package name */
    double f14593e;
    @d.b

    /* renamed from: f  reason: collision with root package name */
    float f14594f;
    @d.b

    /* renamed from: g  reason: collision with root package name */
    BlurComponent.MODE f14595g;

    /* compiled from: BlurState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public b[] newArray(int i10) {
            return new b[i10];
        }
    }

    /* compiled from: BlurState.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0295b {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f14596a;

        public C0295b(Rect rect) {
            this.f14596a = rect;
        }

        public float a() {
            return b.this.e();
        }

        public float b() {
            return ((float) b.this.g()) * Math.min(this.f14596a.width(), this.f14596a.height());
        }

        public float c() {
            return ((float) b.this.i()) * Math.min(this.f14596a.width(), this.f14596a.height());
        }

        public float d() {
            return (((float) b.this.f14590b) * this.f14596a.width()) + this.f14596a.left;
        }

        public float e() {
            return (((float) b.this.f14591c) * this.f14596a.height()) + this.f14596a.top;
        }

        public float f() {
            return ((float) b.this.j()) * Math.min(this.f14596a.width(), this.f14596a.height());
        }

        public void g(float f10) {
            b.this.l(f10 / Math.min(this.f14596a.width(), this.f14596a.height()));
        }

        public void h(float f10, float f11, float f12, float f13) {
            Rect rect = this.f14596a;
            double width = (f10 - rect.left) / rect.width();
            Rect rect2 = this.f14596a;
            double min = f13 / Math.min(this.f14596a.width(), this.f14596a.height());
            b.this.m(width, (f11 - rect2.top) / rect2.height(), f12, min, min * (f() / b()));
        }
    }

    public b() {
        super(u6.d.class);
        init();
    }

    public C0295b a(Rect rect) {
        return new C0295b(rect);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float e() {
        return this.f14589a;
    }

    public double g() {
        return Math.min(Math.max(this.f14592d, 0.01d), 1.5d);
    }

    public BlurComponent.MODE h() {
        return this.f14595g;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        if (this.f14595g != BlurComponent.MODE.NO_FOCUS) {
            return true;
        }
        return false;
    }

    public double i() {
        return Math.min(Math.max(this.f14593e, g() + (this.f14594f / 20.0f)), 2.5d);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14589a = 0.0f;
        this.f14590b = 0.5d;
        this.f14591c = 0.5d;
        this.f14592d = 0.25d;
        this.f14593e = 0.5d;
        this.f14594f = 0.5f;
        this.f14595g = BlurComponent.MODE.NO_FOCUS;
    }

    public double j() {
        return Math.min(Math.max(this.f14593e, g()), 2.5d);
    }

    public void l(double d10) {
        this.f14593e = d10;
        getEventBus().p(new d.c());
    }

    public b m(double d10, double d11, float f10, double d12, double d13) {
        this.f14590b = d10;
        this.f14591c = d11;
        this.f14589a = f10;
        this.f14592d = d12;
        this.f14593e = g() * (d13 / d12);
        getEventBus().p(new d.c());
        return this;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f14589a);
        parcel.writeDouble(this.f14590b);
        parcel.writeDouble(this.f14591c);
        parcel.writeDouble(this.f14592d);
        parcel.writeDouble(this.f14593e);
        parcel.writeFloat(this.f14594f);
        BlurComponent.MODE mode = this.f14595g;
        if (mode == null) {
            ordinal = -1;
        } else {
            ordinal = mode.ordinal();
        }
        parcel.writeInt(ordinal);
    }

    protected b(Parcel parcel) {
        super(parcel);
        init();
        this.f14589a = parcel.readFloat();
        this.f14590b = parcel.readDouble();
        this.f14591c = parcel.readDouble();
        this.f14592d = parcel.readDouble();
        this.f14593e = parcel.readDouble();
        this.f14594f = parcel.readFloat();
        int readInt = parcel.readInt();
        this.f14595g = readInt == -1 ? null : BlurComponent.MODE.values()[readInt];
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
    }
}
