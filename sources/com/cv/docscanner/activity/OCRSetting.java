package com.cv.docscanner.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.j;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.h;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.r7;
import g5.s7;
import r4.h3;
import r4.i3;
/* loaded from: classes.dex */
public class OCRSetting extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Context f11304a;

    /* renamed from: b */
    Toolbar f11305b;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
            OCRSetting.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OCRSetting.this.finish();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends h {

        /* loaded from: classes.dex */
        class a implements Preference.e {
            a() {
                b.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                u4 f10 = com.cv.lufick.common.helper.c.d().f();
                f10.k("OCR_CHOICE", true);
                f10.o("CURRENT_OCR_LANGUAGE", "English");
                f10.o("CURRENT_OCR_MODE", q3.e(R.string.english));
                Preference i10 = b.this.i("ocr_language_key");
                if (i10 != null) {
                    i10.z0(q3.e(R.string.selected_langauge) + " : " + com.cv.lufick.common.helper.c.d().f().j("CURRENT_OCR_LANGUAGE", "English"));
                }
                j activity = b.this.getActivity();
                Toast.makeText(activity, q3.e(R.string.done_button) + "", 0).show();
                return false;
            }
        }

        /* renamed from: com.cv.docscanner.activity.OCRSetting$b$b */
        /* loaded from: classes.dex */
        public class C0265b implements s7 {

            /* renamed from: a */
            final /* synthetic */ Preference f11308a;

            C0265b(Preference preference) {
                b.this = r1;
                this.f11308a = preference;
            }

            @Override // g5.s7
            public void onSuccess(String str) {
                Preference preference = this.f11308a;
                preference.z0(q3.e(R.string.selected_langauge) + " : " + str);
            }
        }

        private OCRSetting N() {
            try {
                return (OCRSetting) getActivity();
            } catch (Exception e10) {
                o6.a.h(e10);
                return null;
            }
        }

        public /* synthetic */ boolean O(Preference preference, Preference preference2) {
            r7.a(N(), new C0265b(preference));
            return false;
        }

        public static /* synthetic */ boolean P(SwitchPreference switchPreference, Preference preference) {
            com.cv.lufick.common.helper.c.d().f().k("fast_ocr_key", switchPreference.K0());
            return false;
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            q(R.xml.ocr_setting);
            Preference i10 = i("ocr_choice");
            i10.q0(k2.p(CommunityMaterial.Icon2.cmd_image_filter_center_focus_weak));
            i10.v0(new a());
            Preference i11 = i("ocr_language_key");
            i11.q0(k2.p(CommunityMaterial.Icon2.cmd_image_search_outline));
            i11.z0(q3.e(R.string.selected_langauge) + " : " + com.cv.lufick.common.helper.c.d().f().j("CURRENT_OCR_LANGUAGE", "English"));
            i11.v0(new h3(this, i11));
            SwitchPreference switchPreference = (SwitchPreference) i("fast_ocr_key");
            switchPreference.q0(k2.p(CommunityMaterial.Icon3.cmd_text));
            switchPreference.L0(com.cv.lufick.common.helper.h.b());
            switchPreference.v0(new i3(switchPreference));
        }
    }

    public void M(String str) {
        Toolbar toolbar = this.f11305b;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_ocr_setting);
        getSupportFragmentManager().q().s(R.id.content_ocr_setting_frame, new b()).i();
        this.f11304a = this;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f11305b = toolbar;
        setSupportActionBar(toolbar);
        M(q3.e(R.string.ocr_setting));
        getSupportActionBar().s(true);
        this.f11305b.setNavigationOnClickListener(new a());
    }
}
