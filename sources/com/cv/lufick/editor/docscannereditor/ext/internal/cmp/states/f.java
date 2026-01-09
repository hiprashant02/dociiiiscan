package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.model.r;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpunits.RotationHandler;
import java.util.ArrayList;
/* compiled from: DataProviderState.java */
/* loaded from: classes2.dex */
public class f extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    RotationHandler.SCREEN_ROTATION_MODE f14643a;

    /* renamed from: b  reason: collision with root package name */
    RotationHandler.SCREEN_ROTATION_MODE f14644b;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<com.mikepenz.fastadapter.items.a> f14645c;

    /* renamed from: d  reason: collision with root package name */
    ArrayList<i7.g> f14646d;

    /* compiled from: DataProviderState.java */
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

    public f() {
        super((Class<? extends u6.a>) null);
        this.isRevertible = false;
        init();
    }

    public ArrayList<i7.d> a() {
        return v6.a.a();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<i7.g> e() {
        if (this.f14646d == null) {
            this.f14646d = v6.b.a();
        }
        return this.f14646d;
    }

    public ArrayList<q7.b> g() {
        return v6.d.a();
    }

    public ArrayList<r> h() {
        return v6.e.a();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public boolean hasChanges() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        return false;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> i() {
        return v6.f.b();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f14643a = RotationHandler.SCREEN_ROTATION_MODE.SENSOR_ALWAYS;
        this.f14644b = RotationHandler.SCREEN_ROTATION_MODE.FIXED_ORIENTATION;
    }

    public ArrayList<com.mikepenz.fastadapter.items.a> j() {
        if (this.f14645c == null) {
            this.f14645c = v6.c.a();
        }
        return this.f14645c;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        super.writeToParcel(parcel, i10);
        RotationHandler.SCREEN_ROTATION_MODE screen_rotation_mode = this.f14643a;
        int i11 = -1;
        if (screen_rotation_mode == null) {
            ordinal = -1;
        } else {
            ordinal = screen_rotation_mode.ordinal();
        }
        parcel.writeInt(ordinal);
        RotationHandler.SCREEN_ROTATION_MODE screen_rotation_mode2 = this.f14644b;
        if (screen_rotation_mode2 != null) {
            i11 = screen_rotation_mode2.ordinal();
        }
        parcel.writeInt(i11);
    }

    protected f(Parcel parcel) {
        super(parcel);
        init();
        int readInt = parcel.readInt();
        this.f14643a = readInt == -1 ? null : RotationHandler.SCREEN_ROTATION_MODE.values()[readInt];
        int readInt2 = parcel.readInt();
        this.f14644b = readInt2 != -1 ? RotationHandler.SCREEN_ROTATION_MODE.values()[readInt2] : null;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
    }
}
