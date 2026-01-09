package com.cv.lufick.cloudsystem;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.h;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.helper.d0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.t2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import z5.d;
/* loaded from: classes2.dex */
public class AutoUploadSetting extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Toolbar f13023a;

    public /* synthetic */ void lambda$onCreate$0(View view) {
        onBackPressed();
    }

    public void N(String str) {
        Toolbar toolbar = this.f13023a;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_auto_upload_setting);
        getSupportFragmentManager().q().s(R.id.content_auto_setting_frame, new a()).i();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f13023a = toolbar;
        setSupportActionBar(toolbar);
        N(q3.e(R.string.auto_upload_pdf_jpeg));
        getSupportActionBar().s(true);
        this.f13023a.setNavigationOnClickListener(new z5.a(this));
        N(q3.e(R.string.auto_upload_pdf_jpeg));
    }

    /* loaded from: classes2.dex */
    public static class a extends h {
        private int O() {
            if (w4.p0() == UploadFormatEnum.PDF || w4.p0() != UploadFormatEnum.JPG) {
                return 0;
            }
            return 1;
        }

        public /* synthetic */ boolean P(SwitchPreference switchPreference, Preference preference, Object obj) {
            if (!w4.V0() && ((Boolean) obj).booleanValue()) {
                x0.o(getActivity(), null);
                return false;
            }
            com.cv.lufick.common.helper.c.d().f().k("AUTO_FOLDER_DATA_CLOUD_SYNC", ((Boolean) obj).booleanValue());
            switchPreference.L0(d0.c());
            return false;
        }

        public static /* synthetic */ void Q(Preference preference, UploadFormatEnum uploadFormatEnum) {
            w4.G0().o("LAST_SELECTED_AUTO_UPLOAD_TYPE", uploadFormatEnum.name());
            preference.y0(uploadFormatEnum.getDisplayName());
        }

        public /* synthetic */ boolean R(Preference preference, Preference preference2) {
            t2.f(getActivity(), O(), new d(preference));
            return true;
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            q(R.xml.auto_upload_preferences);
            SwitchPreference switchPreference = (SwitchPreference) i("enable_auto_upload_document");
            CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_folder_upload;
            switchPreference.q0(k2.p(icon2));
            switchPreference.L0(d0.c());
            switchPreference.u0(new z5.b(this, switchPreference));
            Preference i10 = i("auto_upload_type");
            i10.q0(k2.p(CommunityMaterial.Icon2.cmd_file_upload));
            i10.y0(w4.p0().getDisplayName());
            i10.v0(new z5.c(this, i10));
            i("AUTO_ALL_TYPE_FOLDER_DATA_CLOUD_SYNC").q0(k2.p(icon2));
            i("AUTO_FOLDER_DATA_CLOUD_SYNC_ON_RENAME").q0(k2.p(CommunityMaterial.Icon2.cmd_fountain_pen_tip));
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
        }
    }
}
