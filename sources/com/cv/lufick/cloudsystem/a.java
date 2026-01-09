package com.cv.lufick.cloudsystem;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.model.i;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CloudAccountModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0281a> {

    /* renamed from: a  reason: collision with root package name */
    i f13057a;

    /* renamed from: b  reason: collision with root package name */
    boolean f13058b;

    public a(i iVar, boolean z10) {
        this.f13057a = iVar;
        this.f13058b = z10;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0281a getViewHolder(View view) {
        return new C0281a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.remove_account_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* compiled from: CloudAccountModel.java */
    /* renamed from: com.cv.lufick.cloudsystem.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0281a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        ImageView f13059b;

        /* renamed from: c  reason: collision with root package name */
        TextView f13060c;

        /* renamed from: d  reason: collision with root package name */
        TextView f13061d;

        /* renamed from: e  reason: collision with root package name */
        TextView f13062e;

        /* renamed from: f  reason: collision with root package name */
        IconicsImageView f13063f;

        public C0281a(View view) {
            super(view);
            this.f13059b = (ImageView) view.findViewById(R.id.cloud_logo);
            this.f13060c = (TextView) view.findViewById(R.id.name_txt);
            this.f13061d = (TextView) view.findViewById(R.id.email_txt);
            this.f13062e = (TextView) view.findViewById(R.id.account_type_txt);
            this.f13063f = (IconicsImageView) view.findViewById(R.id.check_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f13060c.setText(aVar.f13057a.i());
            this.f13061d.setText(aVar.f13057a.a());
            this.f13062e.setText(aVar.f13057a.j().name());
            if (aVar.f13058b) {
                this.f13063f.setVisibility(0);
            } else {
                this.f13063f.setVisibility(8);
            }
            if (!TextUtils.isEmpty(aVar.f13057a.f())) {
                com.bumptech.glide.b.u(this.f13059b.getContext()).u(aVar.f13057a.f()).d0(R.drawable.user_profile_portrait).m(R.drawable.user_profile_portrait).I0(this.f13059b);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
