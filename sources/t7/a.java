package t7;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import java.lang.ref.WeakReference;
/* compiled from: BlurSurfaceState.java */
/* loaded from: classes2.dex */
public class a implements m.e {
    public static final Parcelable.Creator<a> CREATOR = new C0709a();

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<u7.d> f52873a = new WeakReference<>(null);

    /* compiled from: BlurSurfaceState.java */
    /* renamed from: t7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0709a implements Parcelable.Creator<a> {
        C0709a() {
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
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        return null;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: a */
    public u7.d getLayer() {
        return this.f52873a.get();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: e */
    public u7.d c0(Context context) {
        u7.d layer = getLayer();
        if (layer == null) {
            u7.d dVar = new u7.d(context, this);
            this.f52873a = new WeakReference<>(dVar);
            return dVar;
        }
        return layer;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        return false;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f52873a = new WeakReference<>(null);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return false;
    }

    protected a(Parcel parcel) {
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }
}
