package t7;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n;
import java.lang.ref.WeakReference;
import m7.l;
import org.opencv.android.LoaderCallbackInterface;
import u6.d0;
/* compiled from: MarkerSurfaceState.java */
/* loaded from: classes2.dex */
public class g extends BrushState implements m.e {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private ImageBlendModesEnum f52914a;

    /* renamed from: b  reason: collision with root package name */
    boolean f52915b;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<v7.b> f52916c;

    /* compiled from: MarkerSurfaceState.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<g> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    public g() {
        super((Class<? extends u6.a>) null);
        this.f52914a = ImageBlendModesEnum.MULTIPLY;
        init();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean X0() {
        return true;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public Class<? extends n7.a> Z0() {
        return l.class;
    }

    public ImageBlendModesEnum a() {
        return this.f52914a;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b c0(Context context) {
        v7.b layer = getLayer();
        if (layer == null) {
            u7.h hVar = new u7.h(context, this);
            this.f52916c = new WeakReference<>(hVar);
            return hVar;
        }
        return layer;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void e(n nVar) {
        boolean z10;
        if (nVar.z() == com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.a.f14106i) {
            z10 = true;
        } else {
            z10 = false;
        }
        s0(z10);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState
    public float getBrushSize() {
        return this.brushSize;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public v7.b getLayer() {
        return this.f52916c.get();
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d
    public void init() {
        this.brushSize = 0.010307238f;
        this.brushHardness = 0.8f;
        this.brushColor = q3.b(R.color.yellow_A200);
        this.stampSize = 0.07f;
        this.stampHardness = 1.0f;
        this.f52915b = false;
        this.f52916c = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.c
    public void onBind(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.onBind(bVar);
        saveInitState();
        if (this.brushHardness <= 0.01f) {
            this.brushHardness = 0.8f;
        }
        if (this.brushAlpha <= 3) {
            this.brushAlpha = LoaderCallbackInterface.INIT_FAILED;
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void onDestroy() {
        this.f52916c = new WeakReference<>(null);
    }

    @to.l(sticky = true)
    public void onMassageEvent(d0 d0Var) {
        e((n) getStateModel(n.class));
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public boolean q() {
        return this.f52915b;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m.e
    public void s0(boolean z10) {
        this.f52915b = z10;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.BrushState, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
    }

    protected g(Parcel parcel) {
        super(parcel);
        this.f52914a = ImageBlendModesEnum.MULTIPLY;
    }
}
