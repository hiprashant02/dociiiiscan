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
/* compiled from: CircularColorModel.java */
/* loaded from: classes2.dex */
public class g extends com.mikepenz.fastadapter.items.a<g, a> {

    /* renamed from: a  reason: collision with root package name */
    public int f13857a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f13858b;

    public g(int i10, boolean z10) {
        this.f13857a = i10;
        this.f13858b = z10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    public void g(int i10) {
        this.f13857a = i10;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.circular_color_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.circular_color_container;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: CircularColorModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<g> {

        /* renamed from: b  reason: collision with root package name */
        MaterialCardView f13859b;

        /* renamed from: c  reason: collision with root package name */
        ImageView f13860c;

        public a(View view) {
            super(view);
            this.f13859b = (MaterialCardView) view.findViewById(R.id.color_card);
            this.f13860c = (ImageView) view.findViewById(R.id.picker_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(g gVar, List<Object> list) {
            if (gVar.f13858b) {
                this.f13860c.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_eyedropper));
            }
            try {
                this.f13859b.setCardBackgroundColor(gVar.f13857a);
            } catch (Exception e10) {
                Log.e(getClass().getSimpleName(), "Error:", e10);
            }
            if (gVar.isSelected()) {
                this.f13859b.setStrokeWidth(q3.c(4));
                this.f13859b.setStrokeColor(com.lufick.globalappsmodule.theme.b.f());
                return;
            }
            this.f13859b.setStrokeWidth(q3.c(2));
            this.f13859b.setStrokeColor(q3.b(R.color.black_30));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(g gVar) {
        }
    }
}
