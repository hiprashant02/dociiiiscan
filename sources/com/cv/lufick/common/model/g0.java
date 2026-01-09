package com.cv.lufick.common.model;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.DateTimeFormatEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: TagsDataModel.java */
/* loaded from: classes2.dex */
public class g0 extends com.mikepenz.fastadapter.items.a<g0, a> implements bh.a {

    /* renamed from: a  reason: collision with root package name */
    public f f13861a;

    public g0(f fVar) {
        this.f13861a = fVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.tag_data_model_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tag_list;
    }

    @Override // bh.a
    public boolean isDraggable() {
        long j10 = this.f13861a.f13850a;
        if (1 != j10 && 2 != j10) {
            return true;
        }
        return false;
    }

    /* compiled from: TagsDataModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<g0> {

        /* renamed from: b  reason: collision with root package name */
        TextView f13862b;

        /* renamed from: c  reason: collision with root package name */
        TextView f13863c;

        /* renamed from: d  reason: collision with root package name */
        TextView f13864d;

        /* renamed from: e  reason: collision with root package name */
        public IconicsImageView f13865e;

        /* renamed from: f  reason: collision with root package name */
        public IconicsImageView f13866f;

        public a(View view) {
            super(view);
            this.f13862b = (TextView) view.findViewById(R.id.tag_icon);
            this.f13863c = (TextView) view.findViewById(R.id.tag_name);
            this.f13864d = (TextView) view.findViewById(R.id.create_date);
            this.f13865e = (IconicsImageView) view.findViewById(R.id.tags_properties);
            this.f13866f = (IconicsImageView) view.findViewById(R.id.drag_drop_icon);
            this.f13865e.setIcon(k2.q(CommunityMaterial.Icon.cmd_dots_vertical).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(g0 g0Var, List<Object> list) {
            if (!TextUtils.isEmpty(g0Var.f13861a.a()) && g0Var.f13861a.a().length() > 0) {
                long j10 = g0Var.f13861a.f13850a;
                if (j10 == 1) {
                    this.f13864d.setVisibility(8);
                    this.f13866f.setIcon(k2.q(CommunityMaterial.Icon2.cmd_history).k(com.lufick.globalappsmodule.theme.b.f30222f));
                    this.f13866f.setEnabled(false);
                } else if (j10 == 2) {
                    this.f13864d.setVisibility(8);
                    this.f13866f.setIcon(k2.q(CommunityMaterial.Icon3.cmd_star).k(com.lufick.globalappsmodule.theme.b.f30222f));
                    this.f13866f.setEnabled(false);
                } else {
                    this.f13864d.setVisibility(0);
                    this.f13866f.setIcon(k2.q(CommunityMaterial.Icon3.cmd_swap_vertical).k(com.lufick.globalappsmodule.theme.b.f30222f));
                    this.f13866f.setEnabled(true);
                }
                this.f13863c.setText(g0Var.f13861a.a());
                this.f13862b.setText(String.valueOf(g0Var.f13861a.a().charAt(0)));
            }
            if (!TextUtils.isEmpty(g0Var.f13861a.f13852c)) {
                this.f13864d.setText(w4.W(g0Var.f13861a.f13852c, DateTimeFormatEnum.MEDIUM));
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(g0 g0Var) {
        }
    }
}
