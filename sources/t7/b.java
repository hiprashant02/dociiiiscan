package t7;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.FieldEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d;
import e7.b;
import java.lang.ref.WeakReference;
import to.l;
import u6.b0;
import u6.d0;
/* compiled from: CanvasSurfaceState.java */
/* loaded from: classes2.dex */
public class b extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d implements m.e {
    public static final Parcelable.Creator<b> CREATOR = new a();
    @d.b

    /* renamed from: a  reason: collision with root package name */
    float f52874a;
    @d.b

    /* renamed from: b  reason: collision with root package name */
    float f52875b;
    @d.b

    /* renamed from: c  reason: collision with root package name */
    int f52876c;
    @d.b(strategy = FieldEnum.INTERF_INV_PROCESSOR)

    /* renamed from: d  reason: collision with root package name */
    e7.b f52877d;

    /* renamed from: e  reason: collision with root package name */
    boolean f52878e;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<v7.b> f52879f;

    /* compiled from: CanvasSurfaceState.java */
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

    public b() {
        super(b0.class);
        init();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        return m7.b.class;
    }

    protected void a(n nVar) {
        boolean z10;
        if (nVar.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14103f) {
            z10 = true;
        } else {
            z10 = false;
        }
        s0(z10);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b c0(Context context) {
        v7.b layer = getLayer();
        if (layer == null) {
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.a aVar = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.a(context, this);
            this.f52879f = new WeakReference<>(aVar);
            return aVar;
        }
        return layer;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public e7.c getBrush() {
        throw new RuntimeException("Self destructive error, Please create init here");
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b getLayer() {
        return this.f52879f.get();
    }

    public e7.b getPainting() {
        return this.f52877d;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean hasNonDefaults() {
        boolean z10;
        b.c i10 = this.f52877d.i();
        i10.a();
        if (i10.size() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        i10.c();
        return z10;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.f52874a = 0.05f;
        this.f52875b = 0.5f;
        this.f52876c = 0;
        this.f52878e = false;
        this.f52879f = new WeakReference<>(null);
        this.f52877d = new e7.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f fVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f) bVar.g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.f.class);
        if (this.f52876c == 0) {
            this.f52876c = w4.X();
        }
        saveInitState();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f52879f = new WeakReference<>(null);
    }

    @l(sticky = true)
    public void onMassageEvent(d0 d0Var) {
        a((n) getStateModel(n.class));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return this.f52878e;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
        this.f52878e = z10;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeFloat(this.f52874a);
        parcel.writeFloat(this.f52875b);
        parcel.writeInt(this.f52876c);
        parcel.writeParcelable(this.f52877d, i10);
    }

    protected b(Parcel parcel) {
        super(parcel);
        init();
        this.f52874a = parcel.readFloat();
        this.f52875b = parcel.readFloat();
        this.f52876c = parcel.readInt();
        this.f52877d = (e7.b) parcel.readParcelable(e7.b.class.getClassLoader());
    }
}
