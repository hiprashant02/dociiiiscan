package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.BlendTextureEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import java.lang.ref.WeakReference;
import u6.c;
/* compiled from: BlendState.java */
/* loaded from: classes2.dex */
public class a extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d implements m.e {
    public static final Parcelable.Creator<a> CREATOR = new C0294a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    i7.d f14585a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    BlendTextureEnum f14586b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    float f14587c;

    /* renamed from: d  reason: collision with root package name */
    WeakReference<v7.b> f14588d;

    /* compiled from: BlendState.java */
    /* renamed from: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0294a implements Parcelable.Creator<a> {
        C0294a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a() {
        super(u6.c.class);
        init();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        return m7.a.class;
    }

    public BlendTextureEnum a() {
        return this.f14586b;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b c0(Context context) {
        v7.b layer = getLayer();
        if (layer == null) {
            u7.c cVar = new u7.c(context, this);
            this.f14588d = new WeakReference<>(cVar);
            return cVar;
        }
        return layer;
    }

    public void callPreviewDirty() {
        getEventBus().p(new c.d());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public i7.d e() {
        return this.f14585a;
    }

    public void g(BlendTextureEnum blendTextureEnum) {
        this.f14586b = blendTextureEnum;
        getEventBus().p(new c.b());
    }

    public float getIntensity() {
        return this.f14587c;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b getLayer() {
        return this.f14588d.get();
    }

    public void h(i7.d dVar) {
        this.f14585a = dVar;
        getEventBus().p(new c.a());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        i7.d dVar = this.f14585a;
        if (dVar != null && dVar != i7.d.f44909f && this.f14587c != 0.0f) {
            return true;
        }
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14585a = i7.d.f44909f;
        this.f14586b = BlendTextureEnum.NORMAL;
        this.f14587c = 0.5f;
        this.f14588d = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f14588d = new WeakReference<>(null);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r3 < 1.0f) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setIntensity(float r3) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Lc
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lc
            goto Ld
        Lc:
            r3 = r0
        Ld:
            r2.f14587c = r3
            to.c r3 = r2.getEventBus()
            u6.c$c r0 = new u6.c$c
            r0.<init>()
            r3.p(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.a.setIntensity(float):void");
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f14585a, i10);
        BlendTextureEnum blendTextureEnum = this.f14586b;
        if (blendTextureEnum == null) {
            ordinal = -1;
        } else {
            ordinal = blendTextureEnum.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeFloat(this.f14587c);
    }

    protected a(Parcel parcel) {
        super(parcel);
        init();
        this.f14585a = (i7.d) parcel.readParcelable(i7.d.class.getClassLoader());
        int readInt = parcel.readInt();
        this.f14586b = readInt == -1 ? null : BlendTextureEnum.values()[readInt];
        this.f14587c = parcel.readFloat();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
    }
}
