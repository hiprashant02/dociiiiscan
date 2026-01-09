package com.cv.lufick.common.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.WaterMarkTypeOptions;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import java.util.List;
import sg.b;
/* compiled from: WaterMarkTypeToolModel.java */
/* loaded from: classes2.dex */
public class k0 extends com.mikepenz.fastadapter.items.a<k0, a> {

    /* renamed from: a  reason: collision with root package name */
    public final WaterMarkTypeOptions f13897a;

    /* renamed from: b  reason: collision with root package name */
    WatermarkUIHandler f13898b;

    /* compiled from: WaterMarkTypeToolModel.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<k0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13899b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f13900c;

        /* renamed from: d  reason: collision with root package name */
        View f13901d;

        public a(View view) {
            super(view);
            this.f13901d = view;
            this.f13899b = (TextView) view.findViewById(R.id.label);
            this.f13900c = (ImageView) view.findViewById(R.id.image);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(k0 k0Var, List<Object> list) {
            this.f13899b.setText(k0Var.f13897a.getName());
            this.f13900c.setVisibility(0);
            this.f13900c.setImageDrawable(k2.i(k0Var.f13897a.getIcon()));
            if (k0Var.f13898b.f15127l.a()) {
                this.f13901d.setAlpha(1.0f);
            } else {
                this.f13901d.setAlpha(0.6f);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(k0 k0Var) {
            this.f13899b.setText("");
        }
    }

    public k0(WatermarkUIHandler watermarkUIHandler, WaterMarkTypeOptions waterMarkTypeOptions) {
        this.f13898b = watermarkUIHandler;
        this.f13897a = waterMarkTypeOptions;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pdf_menu_size__list;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bottom_list_item_layout;
    }
}
