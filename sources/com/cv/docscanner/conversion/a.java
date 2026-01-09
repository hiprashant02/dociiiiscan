package com.cv.docscanner.conversion;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: ConversionListView.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0272a> {

    /* renamed from: a  reason: collision with root package name */
    String f12064a;

    /* renamed from: b  reason: collision with root package name */
    String f12065b;

    public a(String str, String str2) {
        this.f12064a = str;
        this.f12065b = str2;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0272a getViewHolder(View view) {
        return new C0272a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_conversion_list_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    /* compiled from: ConversionListView.java */
    /* renamed from: com.cv.docscanner.conversion.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0272a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f12066b;

        /* renamed from: c  reason: collision with root package name */
        public IconicsImageView f12067c;

        /* renamed from: d  reason: collision with root package name */
        TextView f12068d;

        /* renamed from: e  reason: collision with root package name */
        TextView f12069e;

        public C0272a(View view) {
            super(view);
            this.f12068d = (TextView) view.findViewById(R.id.name_txt);
            this.f12069e = (TextView) view.findViewById(R.id.path_txt);
            this.f12066b = (ImageView) view.findViewById(R.id.doc_icon);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.menu_icon);
            this.f12067c = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_dots_vertical).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        public static dh.c d(String str) {
            if (w4.s(str, ".docx")) {
                return k2.r(CommunityMaterial.Icon3.cmd_microsoft_word, R.color.blue_900).L(48).D(8);
            }
            if (w4.s(str, ".doc")) {
                return k2.r(CommunityMaterial.Icon3.cmd_microsoft_word, R.color.blue_900).L(48).D(8);
            }
            if (w4.s(str, ".pptx")) {
                return k2.r(CommunityMaterial.Icon3.cmd_microsoft_powerpoint, R.color.orange_900).L(48).D(8);
            }
            if (w4.s(str, ".xlsx")) {
                return k2.r(CommunityMaterial.Icon3.cmd_microsoft_excel, R.color.green_900).L(48).D(8);
            }
            if (w4.s(str, ".html")) {
                return k2.r(CommunityMaterial.Icon2.cmd_file_document_outline, R.color.blue_500).L(48).D(8);
            }
            if (w4.s(str, ".odt")) {
                return k2.r(CommunityMaterial.Icon2.cmd_file_code, R.color.red_900).L(48).D(8);
            }
            if (w4.s(str, ".pdf")) {
                return k2.r(CommunityMaterial.Icon3.cmd_pdf_box, R.color.red_900).L(48).D(8);
            }
            return k2.r(CommunityMaterial.Icon2.cmd_file, R.color.blue_900).L(48);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f12068d.setText(aVar.f12065b);
            this.f12069e.setText(aVar.f12064a);
            this.f12066b.setImageDrawable(d(aVar.f12065b));
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void unbindView(a aVar) {
        }
    }
}
