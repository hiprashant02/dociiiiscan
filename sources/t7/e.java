package t7;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import java.lang.ref.WeakReference;
/* compiled from: GDLMainRendererSurfaceState.java */
/* loaded from: classes2.dex */
public class e implements m.e {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d> f52885a = new WeakReference<>(null);

    /* compiled from: GDLMainRendererSurfaceState.java */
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
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d getLayer() {
        return this.f52885a.get();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    /* renamed from: e */
    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d c0(Context context) {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d layer = getLayer();
        if (layer == null) {
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d dVar = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.d(context, this);
            this.f52885a = new WeakReference<>(dVar);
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
        if (getLayer() != null) {
            getLayer().z();
        }
        this.f52885a = new WeakReference<>(null);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return false;
    }

    protected e(Parcel parcel) {
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }
}
