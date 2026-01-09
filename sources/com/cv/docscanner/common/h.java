package com.cv.docscanner.common;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.common.h;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.p4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.z;
import com.cv.lufick.common.helper.z0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import java.util.Objects;
import sg.b;
/* compiled from: HeadingItems.java */
/* loaded from: classes2.dex */
public class h extends com.mikepenz.fastadapter.items.a<h, a> implements p4 {

    /* renamed from: a  reason: collision with root package name */
    public AppMainActivity f12005a;

    /* renamed from: b  reason: collision with root package name */
    private String f12006b;

    /* renamed from: c  reason: collision with root package name */
    private int f12007c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f12008d;

    public h(AppMainActivity appMainActivity, String str, int i10, boolean z10) {
        this.f12006b = str;
        this.f12007c = i10;
        this.f12008d = z10;
        this.f12005a = appMainActivity;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f12007c != hVar.f12007c || this.f12008d != hVar.f12008d) {
            return false;
        }
        return Objects.equals(this.f12006b, hVar.f12006b);
    }

    public int g() {
        return this.f12007c;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.folder_heading;
    }

    @Override // sg.l
    public int getType() {
        return R.id.heading_item;
    }

    public String h() {
        return this.f12006b;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        String str = this.f12006b;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        return (((i10 * 31) + this.f12007c) * 31) + (this.f12008d ? 1 : 0);
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: i */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        return false;
    }

    public void j(int i10) {
        this.f12007c = i10;
    }

    /* compiled from: HeadingItems.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<h> {

        /* renamed from: b  reason: collision with root package name */
        TextView f12009b;

        /* renamed from: c  reason: collision with root package name */
        TextView f12010c;

        /* renamed from: d  reason: collision with root package name */
        IconicsImageView f12011d;

        public a(View view) {
            super(view);
            this.f12009b = (TextView) view.findViewById(R.id.heading_text);
            this.f12010c = (TextView) view.findViewById(R.id.heading_count);
            this.f12011d = (IconicsImageView) view.findViewById(R.id.image_new_folder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(h hVar, String str, String str2) {
            AppMainActivity appMainActivity = hVar.f12005a;
            appMainActivity.f11093t.s0(str, str2, appMainActivity.f11081h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void g(final h hVar, View view) {
            AppMainActivity appMainActivity = hVar.f12005a;
            if (appMainActivity != null) {
                new z(appMainActivity, appMainActivity.f11081h, new z0() { // from class: com.cv.docscanner.common.g
                    @Override // com.cv.lufick.common.helper.z0
                    public final void a(String str, String str2) {
                        h.a.f(h.this, str, str2);
                    }
                }).F(q3.e(R.string.create_folder)).H();
            }
        }

        private void h(boolean z10) {
            int i10;
            IconicsImageView iconicsImageView = this.f12011d;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            iconicsImageView.setVisibility(i10);
        }

        private void i(final h hVar) {
            this.f12011d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.common.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    h.a.g(h.this, view);
                }
            });
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void bindView(h hVar, List<Object> list) {
            this.f12009b.setText(hVar.h());
            TextView textView = this.f12010c;
            textView.setText("(" + hVar.g() + ")");
            if (hVar.f12008d && hVar.f12005a != null) {
                h(true);
                this.f12011d.setIcon(k2.p(CommunityMaterial.Icon2.cmd_folder_plus).L(28).D(2));
                i(hVar);
                return;
            }
            h(false);
        }

        @Override // sg.b.f
        /* renamed from: j */
        public void unbindView(h hVar) {
        }
    }
}
