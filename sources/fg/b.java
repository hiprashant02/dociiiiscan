package fg;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.material.card.MaterialCardView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import com.lufick.globalappsmodule.theme.c;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import dg.f;
import java.util.List;
import sg.b;
/* compiled from: ThemeColorSchemeModel.java */
/* loaded from: classes4.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    public String f42603a;

    /* renamed from: b  reason: collision with root package name */
    public int f42604b;

    /* renamed from: c  reason: collision with root package name */
    public String f42605c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f42606d;

    public b(String str, int i10, String str2) {
        this.f42603a = str;
        this.f42604b = i10;
        this.f42605c = str2;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.f42603a;
        String str2 = ((b) obj).f42603a;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R$layout.inflate_custom_theme_layout;
    }

    @Override // sg.l
    public int getType() {
        return R$id.parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        String str = this.f42603a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public b(String str, int i10, String str2, boolean z10) {
        this.f42603a = str;
        this.f42604b = i10;
        this.f42605c = str2;
        this.f42606d = z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: ThemeColorSchemeModel.java */
    /* loaded from: classes4.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        MaterialCardView f42607b;

        /* renamed from: c  reason: collision with root package name */
        MaterialCardView f42608c;

        /* renamed from: d  reason: collision with root package name */
        RelativeLayout f42609d;

        /* renamed from: e  reason: collision with root package name */
        RelativeLayout f42610e;

        /* renamed from: f  reason: collision with root package name */
        IconicsImageView f42611f;

        /* renamed from: g  reason: collision with root package name */
        TextView f42612g;

        /* renamed from: h  reason: collision with root package name */
        Context f42613h;

        public a(View view) {
            super(view);
            this.f42613h = view.getContext();
            this.f42607b = (MaterialCardView) this.itemView.findViewById(R$id.list_Card);
            this.f42608c = (MaterialCardView) this.itemView.findViewById(R$id.parent);
            this.f42612g = (TextView) this.itemView.findViewById(R$id.template_name);
            this.f42609d = (RelativeLayout) this.itemView.findViewById(R$id.template_toolbar);
            this.f42610e = (RelativeLayout) this.itemView.findViewById(R$id.relative_layout);
            this.f42611f = (IconicsImageView) this.itemView.findViewById(R$id.paid_theme_icon);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            this.f42612g.setText(bVar.f42605c);
            this.f42612g.setVisibility(8);
            try {
                TypedArray obtainStyledAttributes = this.f42613h.obtainStyledAttributes(bVar.f42604b, com.lufick.globalappsmodule.theme.b.f30217a);
                int color = obtainStyledAttributes.getColor(0, -16776961);
                int color2 = obtainStyledAttributes.getColor(1, -16711936);
                int color3 = obtainStyledAttributes.getColor(2, -16777216);
                int color4 = obtainStyledAttributes.getColor(3, -65536);
                this.f42607b.setCardBackgroundColor(color2);
                this.f42610e.setBackgroundColor(color);
                this.f42612g.setTextColor(color3);
                this.f42609d.setBackgroundColor(color4);
                obtainStyledAttributes.recycle();
                String a10 = c.a();
                if (!TextUtils.isEmpty(a10)) {
                    if (TextUtils.equals(bVar.f42603a, a10)) {
                        this.f42608c.setStrokeColor(-256);
                        this.f42608c.setStrokeWidth(4);
                    } else {
                        this.f42608c.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30230n);
                        this.f42608c.setStrokeWidth(1);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (bVar.f42606d) {
                this.f42611f.setVisibility(0);
            } else {
                this.f42611f.setVisibility(8);
            }
            this.f42611f.setIcon(bg.c.a(CommunityMaterial.Icon.cmd_crown).k(-256));
            Activity e11 = vf.c.e(this.f42611f);
            if ((e11 instanceof f) && ((f) e11).Y(bVar)) {
                this.f42611f.setIcon(bg.c.a(CommunityMaterial.Icon2.cmd_lock_open).k(-7829368));
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }
    }
}
