package com.cv.lufick.common.model;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.BrushOptions;
import com.cv.lufick.common.helper.k2;
import java.util.List;
import sg.b;
/* compiled from: ScaleTypeToolModel.java */
/* loaded from: classes2.dex */
public class c0 extends com.mikepenz.fastadapter.items.a<c0, b> {

    /* renamed from: a  reason: collision with root package name */
    public final a f13805a;

    /* renamed from: b  reason: collision with root package name */
    public int f13806b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f13807c = false;

    /* compiled from: ScaleTypeToolModel.java */
    /* loaded from: classes2.dex */
    public interface a {
        hh.a getIcon();

        int getName();
    }

    /* compiled from: ScaleTypeToolModel.java */
    /* loaded from: classes2.dex */
    public class b extends b.f<c0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13808b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f13809c;

        /* renamed from: d  reason: collision with root package name */
        View f13810d;

        public b(View view) {
            super(view);
            this.f13808b = (TextView) view.findViewById(R.id.label);
            this.f13809c = (ImageView) view.findViewById(R.id.image);
            this.f13810d = view.findViewById(R.id.new_ui_indicator);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(c0 c0Var, List<Object> list) {
            this.f13808b.setText(c0Var.f13805a.getName());
            if (c0Var.f13805a.getIcon().equals(BrushOptions.COLOR.getIcon())) {
                if (c0Var.f13806b >= -1) {
                    c0Var.f13806b = -1;
                }
                this.f13809c.setImageDrawable(k2.i(c0Var.f13805a.getIcon()).k(c0Var.f13806b));
            } else {
                this.f13809c.setImageDrawable(k2.i(c0Var.f13805a.getIcon()));
            }
            if (c0Var.f13807c) {
                this.f13810d.setVisibility(0);
            } else {
                this.f13810d.setVisibility(8);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(c0 c0Var) {
            this.f13808b.setText("");
        }
    }

    public c0(a aVar) {
        this.f13805a = aVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public b getViewHolder(View view) {
        return new b(view);
    }

    public c0 g(boolean z10) {
        this.f13807c = z10;
        return this;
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
