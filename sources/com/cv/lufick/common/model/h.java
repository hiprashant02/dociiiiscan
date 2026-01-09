package com.cv.lufick.common.model;

import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import sg.b;
/* compiled from: CircularColorModelNew.java */
/* loaded from: classes2.dex */
public class h extends com.mikepenz.fastadapter.items.a<h, a> {

    /* renamed from: a  reason: collision with root package name */
    public int f13867a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13868b;

    public h(int i10) {
        this.f13867a = i10;
    }

    public int f() {
        return this.f13867a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.circular_color_layout_new;
    }

    @Override // sg.l
    public int getType() {
        return R.id.circular_color_container_new;
    }

    public void h(int i10) {
        this.f13867a = i10;
    }

    public h i(boolean z10) {
        this.f13868b = z10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: CircularColorModelNew.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<h> {

        /* renamed from: b  reason: collision with root package name */
        MaterialCardView f13869b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f13870c;

        public a(View view) {
            super(view);
            this.f13869b = (MaterialCardView) view.findViewById(R.id.color_card);
            this.f13870c = (ImageView) view.findViewById(R.id.picker_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(h hVar, List<Object> list) {
            if (hVar.f13868b) {
                this.f13870c.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_eyedropper));
                this.f13870c.setVisibility(0);
            } else {
                this.f13870c.setVisibility(8);
            }
            try {
                this.f13869b.setCardBackgroundColor(hVar.f13867a);
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
            if (hVar.isSelected()) {
                this.f13869b.setStrokeWidth(q3.c(4));
                this.f13869b.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
                return;
            }
            this.f13869b.setStrokeWidth(q3.c(2));
            this.f13869b.setStrokeColor(q3.b(R.color.black_30));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(h hVar) {
        }
    }
}
