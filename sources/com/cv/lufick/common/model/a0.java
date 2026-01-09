package com.cv.lufick.common.model;

import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.PassportUnitEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;
import sg.b;
/* compiled from: PassportPhotoView.java */
/* loaded from: classes2.dex */
public class a0 extends com.mikepenz.fastadapter.items.a<a0, RecyclerView.e0> implements bh.a {

    /* renamed from: a  reason: collision with root package name */
    int f13774a;

    /* renamed from: b  reason: collision with root package name */
    int f13775b;

    /* renamed from: c  reason: collision with root package name */
    String f13776c;

    /* renamed from: d  reason: collision with root package name */
    String f13777d;

    /* renamed from: e  reason: collision with root package name */
    String f13778e;

    public a0(String str, String str2, String str3, int i10) {
        this.f13776c = str;
        this.f13777d = str2;
        this.f13778e = str3;
        this.f13775b = i10;
    }

    public int f() {
        return this.f13775b;
    }

    public String g() {
        return this.f13777d;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.passport_photo_list_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_card_view;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public RecyclerView.e0 getViewHolder(View view) {
        return new a(view);
    }

    public int h() {
        return this.f13774a;
    }

    public String i() {
        return this.f13778e;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }

    public String j() {
        return this.f13776c;
    }

    public void l(int i10) {
        this.f13775b = i10;
    }

    public void m(String str) {
        this.f13777d = str;
    }

    public void n(int i10) {
        this.f13774a = i10;
    }

    public void o(String str) {
        this.f13778e = str;
    }

    public void p(String str) {
        this.f13776c = str;
    }

    public a0() {
    }

    /* compiled from: PassportPhotoView.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<a0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13779b;

        /* renamed from: c  reason: collision with root package name */
        TextView f13780c;

        /* renamed from: d  reason: collision with root package name */
        TextView f13781d;

        /* renamed from: e  reason: collision with root package name */
        MaterialCardView f13782e;

        /* renamed from: f  reason: collision with root package name */
        RelativeLayout f13783f;

        /* renamed from: g  reason: collision with root package name */
        public IconicsImageView f13784g;

        public a(View view) {
            super(view);
            this.f13779b = (TextView) view.findViewById(R.id.width_height_txt);
            this.f13780c = (TextView) view.findViewById(R.id.unit_txt);
            this.f13781d = (TextView) view.findViewById(R.id.dpi_txt);
            this.f13782e = (MaterialCardView) view.findViewById(R.id.parent_card_view);
            this.f13783f = (RelativeLayout) view.findViewById(R.id.size_box_layout);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.passport_delete_icon_img);
            this.f13784g = iconicsImageView;
            iconicsImageView.setIcon(k2.d(CommunityMaterial.Icon.cmd_close_circle_outline, 28, 8).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a0 a0Var, List<Object> list) {
            this.f13779b.setText(a0Var.j() + " x " + a0Var.g());
            this.f13780c.setText(a0Var.f13778e);
            this.f13781d.setText(" DPI = " + a0Var.f13775b);
            if (w4.L(a0Var.f13778e, PassportUnitEnum.PIXEL.name())) {
                this.f13781d.setVisibility(8);
            } else {
                this.f13781d.setVisibility(0);
            }
            if (a0Var.isSelected()) {
                this.f13782e.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f13782e.setStrokeWidth(rh.b.b(3).a(this.f13782e.getContext()));
            } else {
                this.f13782e.setStrokeColor(q3.b(R.color.grey_400));
                this.f13782e.setStrokeWidth(rh.b.b(1).a(this.f13782e.getContext()));
            }
            try {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f13783f.getLayoutParams();
                double floatValue = new BigDecimal(a0Var.j()).divide(new BigDecimal(a0Var.g()), MathContext.DECIMAL32).floatValue();
                layoutParams.width = (int) Math.round((floatValue / Math.cbrt(floatValue)) * layoutParams.height);
                this.f13783f.setLayoutParams(layoutParams);
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a0 a0Var) {
        }
    }
}
