package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import u6.b;
/* compiled from: ColorTuneState.java */
/* loaded from: classes2.dex */
public class c extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d {
    public static final Parcelable.Creator<c> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    float f14598a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    float f14599b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    float f14600c;
    @d.b

    /* renamed from: d  reason: collision with root package name */
    float f14601d;
    @d.b

    /* renamed from: e  reason: collision with root package name */
    float f14602e;
    @d.b

    /* renamed from: f  reason: collision with root package name */
    float f14603f;
    @d.b

    /* renamed from: g  reason: collision with root package name */
    float f14604g;
    @d.b

    /* renamed from: h  reason: collision with root package name */
    float f14605h;
    @d.b

    /* renamed from: i  reason: collision with root package name */
    float f14606i;
    @d.b

    /* renamed from: j  reason: collision with root package name */
    float f14607j;
    @d.b

    /* renamed from: k  reason: collision with root package name */
    int f14608k;
    @d.b

    /* renamed from: l  reason: collision with root package name */
    int f14609l;
    @d.b

    /* renamed from: m  reason: collision with root package name */
    float f14610m;
    @d.b

    /* renamed from: n  reason: collision with root package name */
    float f14611n;
    @d.b

    /* renamed from: o  reason: collision with root package name */
    float f14612o;
    @d.b

    /* renamed from: p  reason: collision with root package name */
    float f14613p;
    @d.b

    /* renamed from: q  reason: collision with root package name */
    int f14614q;
    @d.b

    /* renamed from: r  reason: collision with root package name */
    float f14615r;

    /* compiled from: ColorTuneState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c() {
        super(u6.b.class);
        init();
    }

    public float A() {
        return this.f14605h;
    }

    public float B() {
        return this.f14600c;
    }

    public float C() {
        return this.f14612o;
    }

    public float D() {
        return this.f14602e;
    }

    public float E() {
        return this.f14613p;
    }

    public int F() {
        return this.f14614q;
    }

    public float G() {
        return this.f14615r;
    }

    public void H(float f10) {
        this.f14606i = f10;
    }

    public c I(float f10) {
        this.f14599b = f10;
        return this;
    }

    public void J(float f10) {
        this.f14601d = f10;
        getEventBus().p(new b.a());
    }

    public c K(float f10) {
        this.f14598a = f10;
        return this;
    }

    public void L(float f10) {
        this.f14607j = f10;
    }

    public void M(int i10) {
        this.f14608k = i10;
    }

    public void N(int i10) {
        this.f14609l = i10;
    }

    public void O(float f10) {
        this.f14604g = f10;
    }

    public void P(float f10) {
        this.f14610m = f10;
    }

    public void Q(float f10) {
        this.f14603f = f10;
    }

    public void R(float f10) {
        this.f14611n = f10;
    }

    public void S(float f10) {
        this.f14605h = f10;
    }

    public c U(float f10) {
        this.f14600c = f10;
        return this;
    }

    public void W(float f10) {
        this.f14612o = f10;
    }

    public void X(float f10) {
        this.f14602e = f10;
    }

    public void Y(float f10) {
        this.f14613p = f10;
    }

    public void Z(int i10) {
        this.f14614q = i10;
    }

    public float a() {
        return this.f14606i;
    }

    public void b0(float f10) {
        this.f14615r = f10;
    }

    public void callPreviewDirty() {
        getEventBus().p(new b.c());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float e() {
        return this.f14599b;
    }

    public float g() {
        return this.f14601d;
    }

    public float h() {
        return this.f14598a;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        if (this.f14598a == 0.0f && this.f14599b == 0.0f && this.f14600c == 0.0f && this.f14601d == 0.0f && this.f14602e == 0.0f && this.f14603f == 1.0f && this.f14604g == 0.0f && this.f14605h == 0.0f && this.f14606i == 0.0f && this.f14607j == 0.0f && this.f14608k == 0 && this.f14609l == 0 && this.f14610m == 0.0f && this.f14611n == 0.0f && this.f14612o == 0.0f && this.f14613p == 0.0f && this.f14614q == 0 && this.f14615r == 0.0f) {
            return false;
        }
        return true;
    }

    public float i() {
        return this.f14607j;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14598a = 0.0f;
        this.f14599b = 0.0f;
        this.f14600c = 0.0f;
        this.f14601d = 0.0f;
        this.f14602e = 0.0f;
        this.f14603f = 1.0f;
        this.f14604g = 0.0f;
        this.f14605h = 0.0f;
        this.f14606i = 0.0f;
        this.f14607j = 0.0f;
        this.f14608k = 0;
        this.f14609l = 0;
        this.f14610m = 0.0f;
        this.f14611n = 0.0f;
        this.f14612o = 0.0f;
        this.f14613p = 0.0f;
        this.f14614q = 0;
        this.f14615r = 0.0f;
    }

    public int j() {
        return this.f14608k;
    }

    public int l() {
        return this.f14609l;
    }

    public float m() {
        return this.f14604g;
    }

    public float o() {
        return this.f14610m;
    }

    public float p() {
        return this.f14603f;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f14598a);
        parcel.writeFloat(this.f14599b);
        parcel.writeFloat(this.f14600c);
        parcel.writeFloat(this.f14601d);
        parcel.writeFloat(this.f14602e);
        parcel.writeFloat(this.f14603f);
        parcel.writeFloat(this.f14604g);
        parcel.writeFloat(this.f14605h);
        parcel.writeFloat(this.f14606i);
        parcel.writeFloat(this.f14607j);
        parcel.writeInt(this.f14608k);
        parcel.writeInt(this.f14609l);
        parcel.writeFloat(this.f14610m);
        parcel.writeFloat(this.f14611n);
        parcel.writeFloat(this.f14612o);
        parcel.writeFloat(this.f14613p);
        parcel.writeInt(this.f14614q);
        parcel.writeFloat(this.f14615r);
    }

    public float z() {
        return this.f14611n;
    }

    protected c(Parcel parcel) {
        super(parcel);
        init();
        this.f14598a = parcel.readFloat();
        this.f14599b = parcel.readFloat();
        this.f14600c = parcel.readFloat();
        this.f14601d = parcel.readFloat();
        this.f14602e = parcel.readFloat();
        this.f14603f = parcel.readFloat();
        this.f14604g = parcel.readFloat();
        this.f14605h = parcel.readFloat();
        this.f14606i = parcel.readFloat();
        this.f14607j = parcel.readFloat();
        this.f14608k = parcel.readInt();
        this.f14609l = parcel.readInt();
        this.f14610m = parcel.readFloat();
        this.f14611n = parcel.readFloat();
        this.f14612o = parcel.readFloat();
        this.f14613p = parcel.readFloat();
        this.f14614q = parcel.readInt();
        this.f14615r = parcel.readFloat();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
    }
}
