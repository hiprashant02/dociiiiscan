package h6;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.e2;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import sg.b;
/* compiled from: TagsBean.java */
/* loaded from: classes2.dex */
public class v extends com.mikepenz.fastadapter.items.a<v, a> {

    /* renamed from: b */
    public static DocumentSubTypeEnum f44298b = DocumentSubTypeEnum.DEFAULT;

    /* renamed from: c */
    public static DocumentCategoryEnum f44299c = DocumentCategoryEnum.ALL_DOCUMENT;

    /* renamed from: d */
    public static Set<DocumentSubTypeEnum> f44300d = new HashSet();

    /* renamed from: e */
    public static Set<DocumentCategoryEnum> f44301e = new HashSet();

    /* renamed from: a */
    public com.cv.lufick.common.model.f f44302a;

    public v(com.cv.lufick.common.model.f fVar) {
        this.f44302a = fVar;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v) || !super.equals(obj)) {
            return false;
        }
        return Objects.equals(this.f44302a, ((v) obj).f44302a);
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.tag_filter_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.tag_filter_card;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        return (super.hashCode() * 31) + Objects.hashCode(this.f44302a);
    }

    /* compiled from: TagsBean.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<v> {

        /* renamed from: b */
        public TextView f44303b;

        /* renamed from: c */
        public TextView f44304c;

        /* renamed from: d */
        MaterialCardView f44305d;

        /* renamed from: e */
        IconicsImageView f44306e;

        /* renamed from: f */
        View f44307f;

        /* renamed from: g */
        View f44308g;

        /* renamed from: h */
        View f44309h;

        /* renamed from: i */
        View f44310i;

        /* renamed from: j */
        public IconicsImageView f44311j;

        /* renamed from: k */
        final ColorStateList f44312k;

        /* renamed from: l */
        CheckBox f44313l;

        /* renamed from: m */
        CheckBox f44314m;

        /* renamed from: n */
        CheckBox f44315n;

        /* renamed from: o */
        CheckBox f44316o;

        /* renamed from: p */
        CheckBox f44317p;

        /* renamed from: q */
        CheckBox f44318q;

        /* renamed from: r */
        CheckBox f44319r;

        /* renamed from: s */
        CheckBox f44320s;

        public a(View view) {
            super(view);
            this.f44303b = (TextView) view.findViewById(R.id.filter_tag_name);
            this.f44305d = (MaterialCardView) view.findViewById(R.id.tag_card);
            this.f44307f = view.findViewById(R.id.recent_tag_image_layout);
            this.f44308g = view.findViewById(R.id.filter_doctype_layout);
            this.f44306e = (IconicsImageView) view.findViewById(R.id.recent_filter_tag_icon);
            this.f44311j = (IconicsImageView) view.findViewById(R.id.filter_doctype_icon);
            this.f44309h = view.findViewById(R.id.recent_item_indicator);
            this.f44304c = (TextView) view.findViewById(R.id.indicator_text_view);
            this.f44310i = view.findViewById(R.id.tag_divider);
            this.f44312k = this.f44303b.getTextColors();
        }

        private void h() {
            this.f44313l.setOnCheckedChangeListener(new t(this));
        }

        private void j(StringBuilder sb2) {
            if (this.f44313l.isChecked()) {
                sb2.append(this.f44313l.getText());
                sb2.append(", ");
            }
            if (this.f44314m.isChecked()) {
                sb2.append(this.f44314m.getText());
                sb2.append(", ");
            }
            if (this.f44315n.isChecked()) {
                sb2.append(this.f44315n.getText());
                sb2.append(", ");
            }
            if (this.f44316o.isChecked()) {
                sb2.append(this.f44316o.getText());
                sb2.append(", ");
            }
            if (this.f44317p.isChecked()) {
                sb2.append(this.f44317p.getText());
                sb2.append(", ");
            }
            if (this.f44318q.isChecked()) {
                sb2.append(this.f44318q.getText());
                sb2.append(", ");
            }
            if (this.f44319r.isChecked()) {
                sb2.append(this.f44319r.getText());
                sb2.append(", ");
            }
            if (this.f44320s.isChecked()) {
                sb2.append(this.f44320s.getText());
                sb2.append(", ");
            }
            if (sb2.length() > 0) {
                sb2.setLength(sb2.length() - 2);
            }
        }

        private int k(int i10) {
            return androidx.core.graphics.a.c(com.lufick.globalappsmodule.theme.b.f30219c, i10, 0.5f);
        }

        private ColorStateList l() {
            return this.f44312k;
        }

        private void m(View view) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            this.f44313l = (CheckBox) view.findViewById(R.id.menu_all);
            this.f44314m = (CheckBox) view.findViewById(R.id.menu_image);
            this.f44315n = (CheckBox) view.findViewById(R.id.menu_pdf);
            this.f44316o = (CheckBox) view.findViewById(R.id.menu_doc);
            this.f44317p = (CheckBox) view.findViewById(R.id.menu_xls);
            this.f44318q = (CheckBox) view.findViewById(R.id.menu_txt);
            this.f44319r = (CheckBox) view.findViewById(R.id.menu_ppt);
            this.f44320s = (CheckBox) view.findViewById(R.id.menu_odt);
            boolean z15 = true;
            if ((v.f44300d.isEmpty() && v.f44301e.isEmpty()) || v.f44301e.contains(DocumentCategoryEnum.ALL_DOCUMENT)) {
                this.f44313l.setChecked(true);
                return;
            }
            this.f44314m.setChecked(v.f44301e.contains(DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY));
            CheckBox checkBox = this.f44315n;
            if (v.f44300d.contains(DocumentSubTypeEnum.PDF) && v.f44301e.contains(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY)) {
                z10 = true;
            } else {
                z10 = false;
            }
            checkBox.setChecked(z10);
            CheckBox checkBox2 = this.f44316o;
            if (v.f44300d.contains(DocumentSubTypeEnum.DOC) && v.f44301e.contains(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY)) {
                z11 = true;
            } else {
                z11 = false;
            }
            checkBox2.setChecked(z11);
            CheckBox checkBox3 = this.f44317p;
            if (v.f44300d.contains(DocumentSubTypeEnum.XLS) && v.f44301e.contains(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY)) {
                z12 = true;
            } else {
                z12 = false;
            }
            checkBox3.setChecked(z12);
            CheckBox checkBox4 = this.f44318q;
            if (v.f44300d.contains(DocumentSubTypeEnum.TXT) && v.f44301e.contains(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY)) {
                z13 = true;
            } else {
                z13 = false;
            }
            checkBox4.setChecked(z13);
            CheckBox checkBox5 = this.f44319r;
            if (v.f44300d.contains(DocumentSubTypeEnum.PPT) && v.f44301e.contains(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY)) {
                z14 = true;
            } else {
                z14 = false;
            }
            checkBox5.setChecked(z14);
            CheckBox checkBox6 = this.f44320s;
            if (!v.f44300d.contains(DocumentSubTypeEnum.ODT) || !v.f44301e.contains(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY)) {
                z15 = false;
            }
            checkBox6.setChecked(z15);
        }

        public /* synthetic */ void n(CompoundButton compoundButton, boolean z10) {
            if (z10) {
                this.f44316o.setChecked(false);
                this.f44314m.setChecked(false);
                this.f44315n.setChecked(false);
                this.f44317p.setChecked(false);
                this.f44318q.setChecked(false);
                this.f44319r.setChecked(false);
                this.f44320s.setChecked(false);
            }
        }

        public /* synthetic */ void o(v vVar, View view) {
            if (this.f44311j.getTag() != null && ((Boolean) this.f44311j.getTag()).booleanValue()) {
                return;
            }
            this.f44311j.setTag(Boolean.TRUE);
            w(view, vVar);
        }

        public /* synthetic */ void p(CompoundButton compoundButton, boolean z10) {
            if (z10) {
                this.f44313l.setChecked(false);
            }
        }

        public /* synthetic */ void q(v vVar, PopupWindow popupWindow, View view) {
            v(vVar);
            popupWindow.dismiss();
        }

        public /* synthetic */ void r() {
            this.f44311j.setTag(Boolean.FALSE);
        }

        private void s(CheckBox checkBox) {
            checkBox.setOnCheckedChangeListener(new u(this));
        }

        private void t(v vVar) {
            this.f44310i.setBackgroundColor(k(-16777216));
            this.f44308g.setBackgroundColor(q3.b(R.color.black_30));
            this.f44311j.setIcon(k2.p(CommunityMaterial.Icon2.cmd_gesture_tap).m(R.color.white).D(6));
            this.f44303b.setTextColor(q3.b(R.color.white));
            long j10 = vVar.f44302a.f13850a;
            if (j10 == 2) {
                this.f44306e.setIcon(k2.p(CommunityMaterial.Icon3.cmd_star).m(R.color.white));
            } else if (j10 == 1) {
                this.f44306e.setIcon(k2.p(CommunityMaterial.Icon2.cmd_history).m(R.color.white));
            }
            this.f44305d.setCardBackgroundColor(com.lufick.globalappsmodule.theme.b.f30219c);
            this.f44305d.setStrokeWidth(0);
            this.f44303b.setTypeface(Typeface.defaultFromStyle(1));
        }

        private void u(v vVar) {
            int i10;
            this.f44310i.setBackgroundColor(l().getColorForState(new int[0], l().getDefaultColor()));
            this.f44308g.setBackgroundColor(q3.b(R.color.transparent));
            this.f44311j.setIcon(k2.p(CommunityMaterial.Icon2.cmd_gesture_tap).l(l()).D(6));
            this.f44303b.setTextColor(l());
            long j10 = vVar.f44302a.f13850a;
            if (j10 == 2) {
                this.f44306e.setIcon(k2.p(CommunityMaterial.Icon3.cmd_star).l(l()));
            } else if (j10 == 1) {
                this.f44306e.setIcon(k2.p(CommunityMaterial.Icon2.cmd_history).l(l()));
            }
            this.f44305d.setCardBackgroundColor(q3.b(R.color.transparent));
            this.f44305d.setStrokeColor(l());
            int r02 = h.r0(this.itemView.getContext(), R.attr.colorSurface);
            MaterialCardView materialCardView = this.f44305d;
            if (r2.a.g(r02)) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            materialCardView.setStrokeWidth(i10);
            this.f44305d.setCardElevation(0.0f);
            this.f44303b.setTypeface(Typeface.defaultFromStyle(0));
        }

        private void v(v vVar) {
            v.f44300d.clear();
            v.f44301e.clear();
            if (this.f44313l.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.DEFAULT);
                v.f44301e.add(DocumentCategoryEnum.ALL_DOCUMENT);
            }
            if (this.f44314m.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.DEFAULT);
                v.f44301e.add(DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY);
            }
            if (this.f44315n.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.PDF);
                v.f44301e.add(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            }
            if (this.f44316o.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.DOC);
                v.f44301e.add(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            }
            if (this.f44317p.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.XLS);
                v.f44301e.add(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            }
            if (this.f44318q.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.TXT);
                v.f44301e.add(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            }
            if (this.f44319r.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.PPT);
                v.f44301e.add(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            }
            if (this.f44320s.isChecked()) {
                v.f44300d.add(DocumentSubTypeEnum.ODT);
                v.f44301e.add(DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY);
            }
            if (v.f44300d.isEmpty() && v.f44301e.isEmpty()) {
                this.f44313l.setChecked(true);
            }
            StringBuilder sb2 = new StringBuilder();
            j(sb2);
            String sb3 = sb2.toString();
            vVar.f44302a.c(sb3);
            this.f44303b.setText(sb3);
            this.f44311j.setTag(Boolean.FALSE);
            e2.p0();
        }

        private void w(View view, v vVar) {
            try {
                LayoutInflater layoutInflater = (LayoutInflater) androidx.core.content.b.getSystemService(view.getContext(), LayoutInflater.class);
                if (layoutInflater == null) {
                    return;
                }
                View inflate = layoutInflater.inflate(R.layout.custom_popup_menu, (ViewGroup) null);
                PopupWindow popupWindow = new PopupWindow(inflate, -2, -2, true);
                popupWindow.setElevation(8.0f);
                m(inflate);
                h();
                s(this.f44314m);
                s(this.f44315n);
                s(this.f44316o);
                s(this.f44317p);
                s(this.f44318q);
                s(this.f44319r);
                s(this.f44320s);
                ((Button) inflate.findViewById(R.id.btn_ok)).setOnClickListener(new r(this, vVar, popupWindow));
                popupWindow.setOnDismissListener(new s(this));
                popupWindow.showAsDropDown(view, 0, 8);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: i */
        public void bindView(v vVar, List<Object> list) {
            try {
                long j10 = vVar.f44302a.f13850a;
                if (j10 == 0) {
                    this.f44307f.setVisibility(8);
                    this.f44308g.setVisibility(0);
                    this.f44309h.setVisibility(8);
                } else if (j10 == 1) {
                    com.cv.lufick.common.helper.c.d().f().f("RECENT_NUMBER", 50);
                    int f10 = com.cv.lufick.common.helper.c.d().f().f("recent_tag_count", 0);
                    this.f44306e.setIcon(k2.p(CommunityMaterial.Icon2.cmd_history));
                    this.f44307f.setVisibility(0);
                    if (f10 > 0) {
                        this.f44304c.setText(String.valueOf(f10));
                        this.f44309h.setVisibility(0);
                    } else {
                        this.f44309h.setVisibility(8);
                    }
                    this.f44308g.setVisibility(8);
                } else if (j10 == 2) {
                    this.f44306e.setIcon(k2.p(CommunityMaterial.Icon3.cmd_star));
                    this.f44309h.setVisibility(8);
                    this.f44307f.setVisibility(0);
                    this.f44308g.setVisibility(8);
                } else {
                    this.f44309h.setVisibility(8);
                    this.f44307f.setVisibility(8);
                    this.f44308g.setVisibility(8);
                }
                if (vVar.isSelected()) {
                    t(vVar);
                } else {
                    u(vVar);
                }
                this.f44303b.setText(vVar.f44302a.a());
                this.f44311j.setOnClickListener(new q(this, vVar));
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // sg.b.f
        /* renamed from: x */
        public void unbindView(v vVar) {
        }
    }
}
