package i7;

import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import java.util.List;
import sg.b;
/* compiled from: WaterMarkerColorModel.java */
/* loaded from: classes2.dex */
public class t extends com.mikepenz.fastadapter.items.a<t, a> {

    /* renamed from: a  reason: collision with root package name */
    int f44981a;

    /* renamed from: b  reason: collision with root package name */
    int f44982b;

    public t(int i10, int i11) {
        this.f44981a = i10;
        this.f44982b = i11;
    }

    public int f() {
        return this.f44982b;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_water_marker_color_model;
    }

    @Override // sg.l
    public int getType() {
        return this.f44981a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: WaterMarkerColorModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<t> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f44983b;

        public a(View view) {
            super(view);
            this.f44983b = (ImageView) view.findViewById(R.id.marker_color);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(t tVar, List<Object> list) {
            this.f44983b.setImageDrawable(k2.m(tVar.f44982b));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(t tVar) {
        }
    }
}
