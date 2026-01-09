package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.j;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.h;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.PageLayoutManager;
import com.cv.lufick.common.helper.c0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y2;
import com.cv.lufick.common.helper.z2;
import com.cv.lufick.common.misc.f0;
import com.cv.lufick.common.misc.x;
import com.cv.lufick.common.pdf_helper.IPDFFontFamily;
import com.google.android.material.textfield.TextInputEditText;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.h7;
import java.util.ArrayList;
import java.util.List;
import o2.b;
import r4.a4;
import r4.b4;
import r4.c4;
import r4.d4;
import r4.e4;
import r4.f4;
import r4.g4;
import r4.h4;
import r4.i4;
import r4.j4;
import r4.k4;
import r4.l4;
import r4.m4;
import r4.n4;
import r4.o4;
import r4.p3;
import r4.p4;
import r4.q4;
import r4.r3;
import r4.r4;
import r4.s3;
import r4.s4;
import r4.t3;
import r4.t4;
import r4.u3;
import r4.v3;
import r4.w3;
import r4.x3;
import r4.y3;
import r4.z3;
/* loaded from: classes.dex */
public class PdfHeaderFooterSetting extends com.cv.lufick.common.activity.b implements b.h {

    /* renamed from: a */
    a f11315a;

    /* renamed from: b */
    Context f11316b;

    /* renamed from: c */
    Toolbar f11317c;

    /* renamed from: d */
    y2 f11318d;

    /* loaded from: classes.dex */
    public interface a {
        void a(int i10);
    }

    /* loaded from: classes.dex */
    public static class b extends h {

        /* renamed from: j */
        Preference f11319j;

        /* renamed from: k */
        Preference f11320k;

        /* renamed from: l */
        Preference f11321l;

        /* renamed from: m */
        Preference f11322m;

        /* renamed from: n */
        SwitchPreference f11323n;

        public /* synthetic */ boolean R(Preference preference, Object obj) {
            Boolean bool = (Boolean) obj;
            Q().f11318d.f13669h = bool.booleanValue();
            to.c.d().p(new f0());
            X(bool.booleanValue());
            return true;
        }

        public /* synthetic */ boolean S(Preference preference, Object obj) {
            Boolean bool = (Boolean) obj;
            com.cv.lufick.common.helper.c.d().f().k("pdf_global_header_footer_key", bool.booleanValue());
            X(bool.booleanValue());
            to.c.d().p(new x());
            return true;
        }

        public static /* synthetic */ boolean T(Preference preference) {
            to.c.d().p(new f0());
            return false;
        }

        public static /* synthetic */ void U(Preference preference) {
            preference.z0(z2.i().name());
            to.c.d().p(new f0());
        }

        public /* synthetic */ boolean V(Preference preference, Preference preference2) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(PageLayoutManager.PositionType.HEADER);
            arrayList.add(PageLayoutManager.PositionType.FOOTER);
            PdfHeaderFooterSetting.Z0(getActivity(), q3.e(R.string.pdf_number_alligment), "PDF_SKEY_pageNumberLocation", z2.k(arrayList, z2.i()), arrayList, new t4(preference));
            return true;
        }

        public PdfHeaderFooterSetting Q() {
            return (PdfHeaderFooterSetting) getActivity();
        }

        public void W(SwitchPreference switchPreference) {
            if (Q().f11318d != null) {
                switchPreference.L0(Q().f11318d.f13669h);
                switchPreference.u0(new r4(this));
            } else {
                switchPreference.L0(com.cv.lufick.common.helper.c.d().f().d("pdf_global_header_footer_key", q3.a(R.bool.pdf_header_footer_visibility_dv).booleanValue()));
                switchPreference.u0(new s4(this));
            }
            X(switchPreference.K0());
        }

        public void X(boolean z10) {
            if (this.f11323n == null) {
                return;
            }
            this.f11319j.n0(z10);
            this.f11320k.n0(z10);
            this.f11321l.n0(z10);
            this.f11322m.n0(z10);
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            q(R.xml.pdf_header_footer_preferences);
            this.f11319j = i("margin_category");
            this.f11320k = i("page_number_category");
            this.f11321l = i("header_category");
            this.f11322m = i("footer_category");
            w4.j1("PDFHeaderFooter Settings Started");
            SwitchPreference switchPreference = (SwitchPreference) i("header_footer_temp_key");
            this.f11323n = switchPreference;
            W(switchPreference);
            Preference i10 = i("margin_all_sides");
            i10.q0(k2.p(CommunityMaterial.Icon.cmd_crop_free));
            PdfHeaderFooterSetting.V0(getActivity(), i10);
            SwitchPreference switchPreference2 = (SwitchPreference) i("numbering_key");
            CommunityMaterial.Icon icon = CommunityMaterial.Icon.cmd_eye;
            switchPreference2.q0(k2.p(icon));
            PdfHeaderFooterSetting.N0(switchPreference2, "PDF_SKEY_isPagingEnabled", z2.C);
            Preference i11 = i("pdf_margin");
            i11.q0(k2.p(CommunityMaterial.Icon2.cmd_file_document_outline));
            i11.v0(new p4());
            SwitchPreference switchPreference3 = (SwitchPreference) i("show_on_first_page_key");
            CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_home_floor_1;
            switchPreference3.q0(k2.p(icon2));
            PdfHeaderFooterSetting.N0(switchPreference3, "PDF_SKEY_pageNumberSOFP", z2.G);
            Preference i12 = i("header_numbering_key");
            i12.q0(k2.p(CommunityMaterial.Icon2.cmd_format_list_numbered));
            PdfHeaderFooterSetting.Q0(getActivity(), i12, "PDF_SKEY_pageStartNumber", z2.J, q3.e(R.string.numbering));
            Preference i13 = i("pattern_key");
            i13.q0(k2.p(CommunityMaterial.Icon2.cmd_format_columns));
            PdfHeaderFooterSetting.W0(getActivity(), i13);
            Preference i14 = i("text_size_key");
            CommunityMaterial.Icon2 icon22 = CommunityMaterial.Icon2.cmd_format_size;
            i14.q0(k2.p(icon22));
            PdfHeaderFooterSetting.Q0(getActivity(), i14, "PDF_SKEY_pdfPageNumberTextSize", z2.B, q3.e(R.string.numbering_text_Size));
            Preference i15 = i("font_style_key");
            CommunityMaterial.Icon2 icon23 = CommunityMaterial.Icon2.cmd_format_font;
            i15.q0(k2.p(icon23));
            PdfHeaderFooterSetting.P0(getActivity(), i15, "PDF_SKEY_pageNumberFontFamily", z2.f13708x, q3.e(R.string.select_font_family));
            Preference i16 = i("numbering_place");
            CommunityMaterial.Icon2 icon24 = CommunityMaterial.Icon2.cmd_format_wrap_top_bottom;
            i16.q0(k2.p(icon24));
            i16.z0(z2.i().name());
            i16.v0(new q4(this, i16));
            PdfHeaderFooterSetting.Y0(getActivity(), "PDF_SKEY_pageNumberColor", i("numbering_text_color"));
            SwitchPreference switchPreference4 = (SwitchPreference) i("header_key");
            switchPreference4.q0(k2.p(icon));
            PdfHeaderFooterSetting.N0(switchPreference4, "PDF_SKEY_isHeaderTitleEnabled", z2.D);
            SwitchPreference switchPreference5 = (SwitchPreference) i("show_header_on_first_page_key");
            switchPreference5.q0(k2.p(icon2));
            PdfHeaderFooterSetting.N0(switchPreference5, "PDF_SKEY_headerTitleSOFP", z2.H);
            Preference i17 = i("header_title_key");
            CommunityMaterial.Icon2 icon25 = CommunityMaterial.Icon2.cmd_format_title;
            i17.q0(k2.p(icon25));
            PdfHeaderFooterSetting.S0(getActivity(), i17, "PDF_SKEY_hTitle", z2.f13689e, q3.e(R.string.header_title));
            Preference i18 = i("header_text_size");
            i18.q0(k2.p(icon22));
            PdfHeaderFooterSetting.Q0(getActivity(), i18, "PDF_SKEY_hTitleSize", z2.f13690f, q3.e(R.string.header_text_size));
            Preference i19 = i("header_title_place_key");
            i19.q0(k2.p(icon24));
            PdfHeaderFooterSetting.M0(getActivity(), "PDF_SKEY_hTitleAlignment", i19);
            Preference i20 = i("header_sub_title_key");
            i20.q0(k2.p(icon25));
            PdfHeaderFooterSetting.S0(getActivity(), i20, "PDF_SKEY_hSubtitle", z2.f13692h, q3.e(R.string.header_sub_title));
            Preference i21 = i("header_sub_title_size");
            i21.q0(k2.p(icon22));
            PdfHeaderFooterSetting.Q0(getActivity(), i21, "PDF_SKEY_hSubTitleSize", z2.f13693i, q3.e(R.string.header_sub_title_size));
            Preference i22 = i("header_sub_title_alignment_key");
            i22.q0(k2.p(icon24));
            PdfHeaderFooterSetting.M0(getActivity(), "PDF_SKEY_hSubTitleAlignment", i22);
            Preference i23 = i("header_font_style_key");
            i23.q0(k2.p(icon23));
            PdfHeaderFooterSetting.P0(getActivity(), i23, "PDF_SKEY_hFontFamily", z2.f13709y, q3.e(R.string.select_header_font_family));
            PdfHeaderFooterSetting.Y0(getActivity(), "PDF_SKEY_hTitleColor", i("header_title_text_color"));
            PdfHeaderFooterSetting.Y0(getActivity(), "PDF_SKEY_hSubTitleColor", i("header_sub_title_text_color"));
            Preference i24 = i("body_and_header_footer_margin_key");
            i24.q0(k2.p(CommunityMaterial.Icon.cmd_border_bottom));
            PdfHeaderFooterSetting.Q0(getActivity(), i24, "PDF_SKEY_marginBTWBodyAndHF", z2.A, null);
            SwitchPreference switchPreference6 = (SwitchPreference) i("header_overlap_on_document");
            CommunityMaterial.Icon3 icon3 = CommunityMaterial.Icon3.cmd_vector_arrange_below;
            switchPreference6.q0(k2.p(icon3));
            PdfHeaderFooterSetting.N0(switchPreference6, "PDF_SKEY_headerOverlapOnDocument", z2.K);
            SwitchPreference switchPreference7 = (SwitchPreference) i("footer_key");
            switchPreference7.q0(k2.p(icon));
            PdfHeaderFooterSetting.N0(switchPreference7, "PDF_SKEY_isFooterTitleEnabled", z2.F);
            SwitchPreference switchPreference8 = (SwitchPreference) i("show_footer_on_first_page_key");
            switchPreference8.q0(k2.p(icon2));
            PdfHeaderFooterSetting.N0(switchPreference8, "PDF_SKEY_footerTitleSOFP", z2.I);
            Preference i25 = i("footer_title");
            i25.q0(k2.p(icon25));
            PdfHeaderFooterSetting.S0(getActivity(), i25, "PDF_SKEY_fTitle", z2.f13695k, q3.e(R.string.footer_title));
            Preference i26 = i("footer_text_size");
            i26.q0(k2.p(icon22));
            PdfHeaderFooterSetting.Q0(getActivity(), i26, "PDF_SKEY_fTitleSize", z2.f13696l, q3.e(R.string.footer_title_text_size));
            Preference i27 = i("footer_title_place_key");
            i27.q0(k2.p(icon24));
            PdfHeaderFooterSetting.M0(getActivity(), "PDF_SKEY_fTitleAlignment", i27);
            Preference i28 = i("footer_sub_title_key");
            i28.q0(k2.p(icon25));
            PdfHeaderFooterSetting.S0(getActivity(), i28, "PDF_SKEY_fSubtitle", z2.f13698n, q3.e(R.string.footer_sub_title));
            Preference i29 = i("footer_sub_title_size");
            i29.q0(k2.p(icon22));
            PdfHeaderFooterSetting.Q0(getActivity(), i29, "PDF_SKEY_fSubTitleSize", z2.f13699o, q3.e(R.string.footer_sub_title_size));
            Preference i30 = i("footer_sub_title_alignment_key");
            i30.q0(k2.p(icon24));
            PdfHeaderFooterSetting.M0(getActivity(), "PDF_SKEY_fSubTitleAlignment", i30);
            Preference i31 = i("footer_font_style_key");
            i31.q0(k2.p(icon23));
            PdfHeaderFooterSetting.P0(getActivity(), i31, "PDF_SKEY_fFontFamily", z2.f13710z, q3.e(R.string.select_font_family));
            PdfHeaderFooterSetting.Y0(getActivity(), "PDF_SKEY_fTitleColor", i("footer_title_text_color"));
            PdfHeaderFooterSetting.Y0(getActivity(), "PDF_SKEY_fSubTitleColor", i("footer_sub_title_text_color"));
            SwitchPreference switchPreference9 = (SwitchPreference) i("footer_overlap_on_document");
            switchPreference9.q0(k2.p(icon3));
            PdfHeaderFooterSetting.N0(switchPreference9, "PDF_SKEY_footerOverlapOnDocument", z2.L);
        }
    }

    public static /* synthetic */ void A0(TextInputEditText textInputEditText, TextInputEditText textInputEditText2, TextInputEditText textInputEditText3, TextInputEditText textInputEditText4, Preference preference, DialogInterface dialogInterface, int i10) {
        com.cv.lufick.common.helper.c.d().f().l("PDF_SKEY_mLeft", m0(textInputEditText));
        com.cv.lufick.common.helper.c.d().f().l("PDF_SKEY_mRight", m0(textInputEditText2));
        com.cv.lufick.common.helper.c.d().f().l("PDF_SKEY_mTop", m0(textInputEditText3));
        com.cv.lufick.common.helper.c.d().f().l("PDF_SKEY_mBottom", m0(textInputEditText4));
        R0(preference);
        to.c.d().p(new f0());
        dialogInterface.dismiss();
    }

    public static /* synthetic */ boolean C0(Activity activity, Preference preference, Preference preference2) {
        try {
            String str = null;
            View inflate = activity.getLayoutInflater().inflate(R.layout.margin_input_layout, (ViewGroup) null);
            TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.left_margin);
            TextInputEditText textInputEditText2 = (TextInputEditText) inflate.findViewById(R.id.right_margin);
            TextInputEditText textInputEditText3 = (TextInputEditText) inflate.findViewById(R.id.top_margin);
            TextInputEditText textInputEditText4 = (TextInputEditText) inflate.findViewById(R.id.bottom_margin);
            textInputEditText.setText("" + z2.g("PDF_SKEY_mLeft", (int) z2.f13685a));
            textInputEditText2.setText("" + z2.g("PDF_SKEY_mRight", (int) z2.f13686b));
            textInputEditText3.setText("" + z2.g("PDF_SKEY_mTop", (int) z2.f13687c));
            textInputEditText4.setText("" + z2.g("PDF_SKEY_mBottom", (int) z2.f13688d));
            if (!TextUtils.isEmpty(preference.E())) {
                str = preference.E().toString();
            }
            new bb.b(activity).u(str).d(false).v(inflate).p(R.string.f11025ok, new y3(textInputEditText, textInputEditText2, textInputEditText3, textInputEditText4, preference)).k(R.string.cancel, new z3()).d(false).w();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return false;
    }

    public static /* synthetic */ void D0(com.cv.lufick.common.helper.r4 r4Var, TextInputEditText textInputEditText, Preference preference, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(textInputEditText);
        String valueOf = String.valueOf(textInputEditText.getText());
        com.cv.lufick.common.helper.c.d().f().o("PDF_SKEY_pageNumberTitle", valueOf);
        preference.z0(valueOf);
        to.c.d().p(new f0());
        materialDialog.dismiss();
    }

    public static /* synthetic */ void E0(com.cv.lufick.common.helper.r4 r4Var, TextInputEditText textInputEditText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(textInputEditText);
        materialDialog.dismiss();
    }

    public static /* synthetic */ boolean F0(Activity activity, Preference preference, Preference preference2) {
        String l10 = z2.l("PDF_SKEY_pageNumberTitle", z2.f13701q);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(q3.e(R.string.use_current_page_number_to_replace_with));
        sb2.append("(current_page)");
        sb2.append("\n");
        sb2.append(q3.e(R.string.use_total_page_count_to_replace_with));
        sb2.append("(total_count)");
        View inflate = activity.getLayoutInflater().inflate(R.layout.pdf_setting_number_pattern_layout, (ViewGroup) null);
        TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.edittext);
        ((TextView) inflate.findViewById(R.id.hint_txt)).setText(sb2);
        textInputEditText.setText(l10);
        com.cv.lufick.common.helper.r4 r4Var = new com.cv.lufick.common.helper.r4();
        r4Var.d(textInputEditText);
        new MaterialDialog.e(activity).S(R.string.numbering).o(inflate, false).f(false).L(R.string.f11025ok).K(new v3(r4Var, textInputEditText, preference)).E(R.string.close).I(new w3(r4Var, textInputEditText)).P();
        r4Var.e(textInputEditText);
        return false;
    }

    public static /* synthetic */ void G0(com.cv.lufick.common.helper.r4 r4Var, EditText editText, Context context, String str, h7 h7Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        if (TextUtils.isEmpty(editText.getText())) {
            Toast.makeText(context, (int) R.string.empty_field_alert, 0).show();
            return;
        }
        try {
            com.cv.lufick.common.helper.c.d().f().o(str, String.valueOf(editText.getText()));
            h7Var.a();
            materialDialog.dismiss();
        } catch (NumberFormatException unused) {
            Toast.makeText(context, q3.e(R.string.invalid_value), 1).show();
        } catch (Exception unused2) {
            Toast.makeText(context, q3.e(R.string.unable_to_process_request), 1).show();
        }
    }

    public static /* synthetic */ void H0(com.cv.lufick.common.helper.r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public static /* synthetic */ void I0(String str, Preference preference, int i10) {
        try {
            com.cv.lufick.common.helper.c.d().f().l(str, i10);
            preference.q0(k2.p(CommunityMaterial.Icon.cmd_circle).k(i10));
            to.c.d().p(new f0());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static /* synthetic */ boolean J0(Activity activity, String str, Preference preference, Preference preference2) {
        if (activity instanceof PdfHeaderFooterSetting) {
            ((PdfHeaderFooterSetting) activity).f11315a = new x3(str, preference);
            new b.g(activity, R.string.select_color).f(R.string.done_button).d(R.string.cancel).b(R.string.back).g(true).e(c0.f13341a, c0.f13342b).h((j) activity);
            return false;
        }
        return false;
    }

    public static /* synthetic */ boolean K0(String str, List list, h7 h7Var, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        w4.G0().o(str, ((PageLayoutManager.PositionType) list.get(i10)).name());
        h7Var.a();
        return true;
    }

    public static void M0(Activity activity, String str, Preference preference) {
        preference.z0(z2.h(str).name());
        preference.v0(new m4(str, activity, preference));
    }

    public static void N0(SwitchPreference switchPreference, String str, boolean z10) {
        switchPreference.L0(z2.c(str, z10));
        switchPreference.v0(new n4(str, switchPreference));
    }

    public static void P0(Activity activity, Preference preference, String str, IPDFFontFamily iPDFFontFamily, String str2) {
        preference.z0(z2.f(str, iPDFFontFamily).name());
        preference.v0(new i4(activity, str2, str, iPDFFontFamily, preference));
    }

    public static void Q0(Activity activity, Preference preference, String str, int i10, String str2) {
        preference.z0(String.valueOf(z2.g(str, i10)));
        preference.v0(new l4(activity, str2, str, i10, preference));
    }

    private static void R0(Preference preference) {
        preference.z0("left: " + z2.g("PDF_SKEY_mLeft", (int) z2.f13685a) + ", right: " + z2.g("PDF_SKEY_mRight", (int) z2.f13686b) + ", top: " + z2.g("PDF_SKEY_mTop", (int) z2.f13687c) + ", bottom: " + z2.g("PDF_SKEY_mBottom", (int) z2.f13688d));
    }

    public static void S0(Activity activity, Preference preference, String str, String str2, String str3) {
        preference.z0(z2.l(str, str2));
        preference.v0(new a4(activity, str3, str, str2, preference));
    }

    public static void T0(Context context, String str, IPDFFontFamily iPDFFontFamily, String str2, h7 h7Var) {
        List<IPDFFontFamily> a10 = z2.a();
        new MaterialDialog.e(context).T(str).f(false).y(a10).C(z2.e(a10, iPDFFontFamily), new f4(str2, a10, h7Var)).L(R.string.select).E(R.string.close).I(new g4()).P();
    }

    public static void U0(Context context, String str, String str2, String str3, h7 h7Var) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.inflate_simple_input_dialog, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.simple_edittext);
        editText.setInputType(2);
        if (!TextUtils.isEmpty(str2)) {
            editText.setText(str2);
        }
        com.cv.lufick.common.helper.r4 r4Var = new com.cv.lufick.common.helper.r4();
        r4Var.d(editText);
        new MaterialDialog.e(context).T(str).f(false).o(inflate, false).L(R.string.f11025ok).K(new d4(r4Var, editText, context, str3, h7Var)).E(R.string.close).I(new e4(r4Var, editText)).P();
        r4Var.e(editText);
    }

    public static void V0(Activity activity, Preference preference) {
        R0(preference);
        preference.v0(new j4(activity, preference));
    }

    public static void W0(Activity activity, Preference preference) {
        preference.z0(z2.l("PDF_SKEY_pageNumberTitle", z2.f13701q));
        preference.v0(new k4(activity, preference));
    }

    public static void X0(Context context, String str, String str2, String str3, h7 h7Var) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.inflate_simple_input_dialog, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.simple_edittext);
        editText.setInputType(1);
        if (!TextUtils.isEmpty(str2)) {
            editText.setText(str2);
        }
        com.cv.lufick.common.helper.r4 r4Var = new com.cv.lufick.common.helper.r4();
        r4Var.d(editText);
        new MaterialDialog.e(context).T(str).f(false).o(inflate, false).L(R.string.f11025ok).K(new b4(r4Var, editText, context, str3, h7Var)).E(R.string.close).I(new c4(r4Var, editText)).P();
        r4Var.e(editText);
    }

    public static void Y0(Activity activity, String str, Preference preference) {
        preference.q0(k2.p(CommunityMaterial.Icon.cmd_circle).k(z2.d(str, sj.a.f52497l).hashCode()));
        preference.v0(new h4(activity, str, preference));
    }

    public static void Z0(Context context, String str, String str2, int i10, List<PageLayoutManager.PositionType> list, h7 h7Var) {
        new MaterialDialog.e(context).T(str).f(false).y(list).C(i10, new r4.q3(str2, list, h7Var)).L(R.string.select).E(R.string.close).I(new r3()).P();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    private static int m0(TextInputEditText textInputEditText) {
        try {
            if (textInputEditText.getText() != null && !TextUtils.isEmpty(textInputEditText.getText().toString())) {
                return Integer.parseInt(textInputEditText.getText().toString());
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public static /* synthetic */ void n0(Preference preference, String str) {
        preference.z0(z2.h(str).name());
        to.c.d().p(new f0());
    }

    public static /* synthetic */ boolean o0(String str, Activity activity, Preference preference, Preference preference2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PageLayoutManager.PositionType.ALIGN_LEFT);
        arrayList.add(PageLayoutManager.PositionType.ALIGN_CENTER);
        arrayList.add(PageLayoutManager.PositionType.ALIGN_RIGHT);
        Z0(activity, q3.e(R.string.set_alignment), str, z2.k(arrayList, z2.h(str)), arrayList, new u3(preference, str));
        return true;
    }

    public static /* synthetic */ boolean p0(String str, SwitchPreference switchPreference, Preference preference) {
        com.cv.lufick.common.helper.c.d().f().k(str, switchPreference.K0());
        to.c.d().p(new f0());
        return false;
    }

    public static /* synthetic */ void q0(Preference preference, String str, IPDFFontFamily iPDFFontFamily) {
        preference.z0(z2.f(str, iPDFFontFamily).name());
        to.c.d().p(new f0());
    }

    public static /* synthetic */ boolean r0(Activity activity, String str, String str2, IPDFFontFamily iPDFFontFamily, Preference preference, Preference preference2) {
        T0(activity, str, z2.f(str2, iPDFFontFamily), str2, new o4(preference, str2, iPDFFontFamily));
        return true;
    }

    public static /* synthetic */ void s0(Preference preference, String str, int i10) {
        preference.z0(String.valueOf(z2.g(str, i10)));
        to.c.d().p(new f0());
    }

    public static /* synthetic */ boolean t0(Activity activity, String str, String str2, int i10, Preference preference, Preference preference2) {
        U0(activity, str, String.valueOf(z2.g(str2, i10)), str2, new t3(preference, str2, i10));
        return false;
    }

    public static /* synthetic */ void u0(Preference preference, String str, String str2) {
        preference.z0(z2.l(str, str2));
        to.c.d().p(new f0());
    }

    public static /* synthetic */ boolean v0(Activity activity, String str, String str2, String str3, Preference preference, Preference preference2) {
        X0(activity, str, z2.l(str2, str3), str2, new s3(preference, str2, str3));
        return false;
    }

    public static /* synthetic */ boolean w0(String str, List list, h7 h7Var, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        w4.G0().o(str, ((IPDFFontFamily) list.get(i10)).name());
        h7Var.a();
        return true;
    }

    public static /* synthetic */ void y0(com.cv.lufick.common.helper.r4 r4Var, EditText editText, Context context, String str, h7 h7Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        if (TextUtils.isEmpty(editText.getText())) {
            Toast.makeText(context, (int) R.string.empty_number_alert, 0).show();
            return;
        }
        try {
            com.cv.lufick.common.helper.c.d().f().l(str, Integer.parseInt(String.valueOf(editText.getText())));
            h7Var.a();
            materialDialog.dismiss();
        } catch (NumberFormatException unused) {
            Toast.makeText(context, q3.e(R.string.invalid_value), 1).show();
        } catch (Exception unused2) {
            Toast.makeText(context, q3.e(R.string.unable_to_process_request), 1).show();
        }
    }

    public static /* synthetic */ void z0(com.cv.lufick.common.helper.r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public void O0(String str) {
        Toolbar toolbar = this.f11317c;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    @Override // o2.b.h
    public void e(o2.b bVar, int i10) {
        a aVar = this.f11315a;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_pdf_header_footer);
        getSupportFragmentManager().q().s(R.id.content_pdf_setting_frame, new b()).i();
        this.f11316b = this;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f11317c = toolbar;
        setSupportActionBar(toolbar);
        O0(q3.e(R.string.pdf_header_footer_setting));
        getSupportActionBar().s(true);
        this.f11317c.setNavigationOnClickListener(new p3(this));
        Object b10 = com.cv.lufick.common.helper.c.d().c().b("PDF_HF_CREATOR_SETTING", true);
        if (b10 instanceof y2) {
            this.f11318d = (y2) b10;
        }
        if (getIntent().getBooleanExtra("PDF_LOCAL_CREATOR_SOURCE", false) && this.f11318d == null) {
            finish();
        } else {
            initGlobal(r6.b.f51797p);
        }
    }

    @Override // o2.b.h
    public void z(o2.b bVar) {
    }
}
