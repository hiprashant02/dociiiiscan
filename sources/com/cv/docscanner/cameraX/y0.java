package com.cv.docscanner.cameraX;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* compiled from: CaptureMenuTypeView.java */
/* loaded from: classes2.dex */
public class y0 extends com.mikepenz.fastadapter.items.a<y0, a> {

    /* renamed from: a  reason: collision with root package name */
    int f11778a;

    /* renamed from: b  reason: collision with root package name */
    CaptureTypeMenuEnum f11779b;

    /* compiled from: CaptureMenuTypeView.java */
    /* loaded from: classes2.dex */
    public class a extends b.f<y0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f11780b;

        /* renamed from: c  reason: collision with root package name */
        View f11781c;

        public a(View view) {
            super(view);
            this.f11780b = (TextView) view.findViewById(R.id.title);
            this.f11781c = view.findViewById(R.id.line_view);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(y0 y0Var, List<Object> list) {
            this.f11780b.setText(y0Var.f11779b.getName());
            if (y0Var.isSelected()) {
                this.f11781c.setVisibility(0);
                this.f11780b.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                return;
            }
            this.f11781c.setVisibility(8);
            this.f11780b.setTextColor(-1);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(y0 y0Var) {
            this.f11780b.setText("");
        }
    }

    public y0(int i10, CaptureTypeMenuEnum captureTypeMenuEnum) {
        this.f11778a = i10;
        this.f11779b = captureTypeMenuEnum;
    }

    public CaptureTypeMenuEnum f() {
        return this.f11779b;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.capture_type_menu_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.capture_view_linea;
    }
}
