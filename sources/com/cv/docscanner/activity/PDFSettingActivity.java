package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.h;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.CvUtility.ListPreferenceCompat;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.PDFPageOrientationEnum;
import com.cv.lufick.common.helper.b3;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.f0;
import com.cv.lufick.common.misc.x;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
import java.util.List;
import r4.j3;
import r4.k3;
import r4.l3;
import r4.m3;
import r4.n3;
import r4.o3;
/* loaded from: classes.dex */
public class PDFSettingActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Toolbar f11311a;

    public /* synthetic */ void lambda$onCreate$0(View view) {
        onBackPressed();
    }

    public void N(String str) {
        Toolbar toolbar = this.f11311a;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pdf_setting_activity);
        getSupportFragmentManager().q().s(R.id.content_auto_setting_frame, new a()).i();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f11311a = toolbar;
        setSupportActionBar(toolbar);
        N(q3.e(R.string.pdf_settings));
        getSupportActionBar().s(true);
        this.f11311a.setNavigationOnClickListener(new j3(this));
        initGlobal(r6.b.f51797p);
    }

    /* loaded from: classes.dex */
    public static class a extends h {

        /* renamed from: com.cv.docscanner.activity.PDFSettingActivity$a$a */
        /* loaded from: classes.dex */
        class C0266a implements Preference.e {
            C0266a() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                to.c.d().p(new f0());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class b implements Preference.e {
            b() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                to.c.d().p(new f0());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class c implements Preference.e {
            c() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                a.this.startActivity(new Intent(a.this.getActivity(), PdfHeaderFooterSetting.class));
                return false;
            }
        }

        public static int Q() {
            if (w4.o0() == PDFPageOrientationEnum.AUTO) {
                return 0;
            }
            if (w4.o0() == PDFPageOrientationEnum.PORTRAIT || w4.o0() != PDFPageOrientationEnum.LANDSCAPE) {
                return 1;
            }
            return 2;
        }

        public /* synthetic */ boolean R(Preference preference) {
            W(getActivity(), preference);
            return false;
        }

        public static /* synthetic */ boolean S(SwitchPreference switchPreference, Preference preference) {
            com.cv.lufick.common.helper.c.d().f().k("ENABLE_PDF_SEARCH_TEXT_KEY", switchPreference.K0());
            to.c.d().p(new x());
            return false;
        }

        public static /* synthetic */ boolean T(Preference preference) {
            to.c.d().p(new x());
            return false;
        }

        public static /* synthetic */ boolean U(List list, Preference preference, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
            w4.G0().o("LAST_SELECTED_PDF_ORIENTATION", ((PDFPageOrientationEnum) list.get(i10)).name());
            to.c.d().p(new f0());
            materialDialog.dismiss();
            if (preference != null) {
                preference.z0(w4.o0().getName());
                return true;
            }
            return true;
        }

        public static void W(Activity activity, Preference preference) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(PDFPageOrientationEnum.AUTO);
            arrayList.add(PDFPageOrientationEnum.PORTRAIT);
            arrayList.add(PDFPageOrientationEnum.LANDSCAPE);
            new MaterialDialog.e(activity).S(R.string.pdf_page_orientation).f(false).y(arrayList).C(Q(), new n3(arrayList, preference)).L(R.string.select).E(R.string.close).I(new o3()).P();
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            q(R.xml.pdf_setting_preferences);
            Preference i10 = i("pdf_margin");
            i10.q0(k2.p(CommunityMaterial.Icon2.cmd_file_document_outline));
            i10.v0(new C0266a());
            Preference i11 = i("pdf_page_size");
            i11.q0(k2.p(CommunityMaterial.Icon2.cmd_format_page_break));
            if (i11 instanceof ListPreferenceCompat) {
                ListPreferenceCompat listPreferenceCompat = (ListPreferenceCompat) i11;
                listPreferenceCompat.W0(b3.g());
                listPreferenceCompat.X0(b3.f());
            }
            i11.v0(new b());
            Preference i12 = i("pdf_orientation_key");
            i12.q0(k2.p(CommunityMaterial.Icon3.cmd_phone_rotate_landscape));
            i12.z0(w4.o0().getName());
            i12.v0(new k3(this));
            SwitchPreference switchPreference = (SwitchPreference) i("pdf_searchable_text_key");
            switchPreference.q0(k2.p(CommunityMaterial.Icon.cmd_card_text));
            switchPreference.L0(w2.h());
            switchPreference.v0(new l3(switchPreference));
            SwitchPreference switchPreference2 = (SwitchPreference) i("pdf_global_watermark_key");
            switchPreference2.q0(k2.p(CommunityMaterial.Icon3.cmd_stamper));
            switchPreference2.v0(new m3());
            Preference i13 = i("pdf_hf_setting");
            i13.q0(k2.p(CommunityMaterial.Icon3.cmd_page_layout_body));
            i13.v0(new c());
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
        }
    }
}
