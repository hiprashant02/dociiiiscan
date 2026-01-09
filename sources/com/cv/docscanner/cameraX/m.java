package com.cv.docscanner.cameraX;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.BrushOptions;
import com.cv.lufick.common.helper.q3;
import java.util.List;
import sg.b;
/* compiled from: CameraViewPagerModel.java */
/* loaded from: classes2.dex */
public class m extends com.mikepenz.fastadapter.items.a<m, b> {

    /* renamed from: a  reason: collision with root package name */
    public final a f11669a;

    /* renamed from: b  reason: collision with root package name */
    public int f11670b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11671c = true;

    /* compiled from: CameraViewPagerModel.java */
    /* loaded from: classes2.dex */
    public interface a {
        hh.a getIcon();

        int getName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: CameraViewPagerModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<m> {

        /* renamed from: b  reason: collision with root package name */
        TextView f11672b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f11673c;

        public b(View view) {
            super(view);
            this.f11672b = (TextView) view.findViewById(R.id.label);
            this.f11673c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(m mVar, List<Object> list) {
            this.f11672b.setText(mVar.f11669a.getName());
            this.f11672b.setTextColor(q3.b(R.color.white));
            if (mVar.f11669a.getIcon().equals(BrushOptions.COLOR.getIcon())) {
                if (mVar.f11670b >= -1) {
                    mVar.f11670b = -1;
                }
                this.f11673c.setImageDrawable(com.cv.lufick.common.helper.k2.i(mVar.f11669a.getIcon()).k(mVar.f11670b));
            } else if (mVar.f11671c) {
                this.f11673c.setImageDrawable(com.cv.lufick.common.helper.k2.i(mVar.f11669a.getIcon()).k(q3.b(R.color.white)));
            } else {
                this.f11673c.setImageDrawable(com.cv.lufick.common.helper.k2.i(mVar.f11669a.getIcon()).k(q3.b(R.color.gnt_gray)));
                this.f11672b.setTextColor(q3.b(R.color.gnt_gray));
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(m mVar) {
            this.f11672b.setText((CharSequence) null);
        }
    }

    public m(a aVar) {
        this.f11669a = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public m g(boolean z10) {
        this.f11671c = z10;
        return this;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.camera_view_pager_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.contentHolder;
    }
}
