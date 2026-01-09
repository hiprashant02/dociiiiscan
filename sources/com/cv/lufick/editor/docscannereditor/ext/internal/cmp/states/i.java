package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import u6.i;
/* compiled from: FilterState.java */
/* loaded from: classes2.dex */
public class i extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d {
    public static final Parcelable.Creator<i> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    q7.b f14674a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    float f14675b;

    /* compiled from: FilterState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<i> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public i[] newArray(int i10) {
            return new i[i10];
        }
    }

    public i() {
        super(u6.i.class);
        init();
    }

    public q7.b a() {
        return this.f14674a;
    }

    public void callPreviewDirty() {
        getEventBus().p(new i.a());
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(q7.b bVar) {
        this.f14674a = bVar;
    }

    public float getIntensity() {
        return this.f14675b;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        q7.b bVar = this.f14674a;
        if (bVar != null && !(bVar instanceof q7.a)) {
            return true;
        }
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14674a = null;
        this.f14675b = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
        if (this.f14674a == null) {
            this.f14674a = new q7.d();
        }
        saveInitState();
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
            r2.f14675b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.i.setIntensity(float):void");
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeParcelable(this.f14674a, i10);
        parcel.writeFloat(this.f14675b);
    }

    protected i(Parcel parcel) {
        super(parcel);
        init();
        this.f14674a = (q7.b) parcel.readParcelable(q7.b.class.getClassLoader());
        this.f14675b = parcel.readFloat();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
    }
}
