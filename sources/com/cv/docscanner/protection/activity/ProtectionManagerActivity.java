package com.cv.docscanner.protection.activity;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.h;
import com.cv.docscanner.R;
import com.cv.lufick.common.activity.b;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.s0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import n5.d;
import n5.p;
import n6.e;
import o5.f;
import o5.g;
import org.greenrobot.eventbus.ThreadMode;
import to.c;
import to.l;
/* loaded from: classes2.dex */
public class ProtectionManagerActivity extends b {

    /* renamed from: a */
    Toolbar f12268a;

    /* loaded from: classes2.dex */
    public static class a extends h {

        /* renamed from: j */
        SwitchPreference f12269j;

        public /* synthetic */ void S(boolean z10) {
            e.c();
            m3.c();
            Y();
            c.d().p(new r0().a());
        }

        public static /* synthetic */ boolean T(Preference preference, Object obj) {
            return false;
        }

        public /* synthetic */ boolean U(Preference preference) {
            if (e.e() == null) {
                startActivity(new Intent(getActivity(), SetSecurityPasswordActivity.class));
                return false;
            }
            R();
            return false;
        }

        public /* synthetic */ boolean V(Preference preference) {
            Z();
            return false;
        }

        public /* synthetic */ boolean W(SwitchPreference switchPreference, Preference preference) {
            if (e.e() == null) {
                Toast.makeText(getActivity(), q3.e(R.string.setup_password_first), 0).show();
                switchPreference.L0(false);
            } else if (d.e(getActivity())) {
                try {
                    Toast.makeText(getActivity(), q3.e(R.string.add_fingerprint_to_enable_in_app), 1).show();
                    switchPreference.L0(false);
                    Intent intent = new Intent("android.settings.BIOMETRIC_ENROLL");
                    intent.putExtra("android.provider.extra.BIOMETRIC_AUTHENTICATORS_ALLOWED", 32783);
                    startActivityForResult(intent, 1353);
                } catch (ActivityNotFoundException unused) {
                    Toast.makeText(getActivity(), q3.e(R.string.your_device_doesnt_support_fingerprint), 0).show();
                    switchPreference.L0(false);
                } catch (Exception e10) {
                    Toast.makeText(getActivity(), q3.e(R.string.your_device_doesnt_support_fingerprint), 0).show();
                    switchPreference.L0(false);
                    o6.a.h(e10);
                }
            } else if (d.f(getActivity())) {
                com.cv.lufick.common.helper.c.d().f().k("IS_BIOMETRIC_ENABLE", switchPreference.K0());
            } else {
                Toast.makeText(getActivity(), q3.e(R.string.your_device_doesnt_support_fingerprint), 0).show();
                switchPreference.L0(false);
            }
            return false;
        }

        public /* synthetic */ void X(boolean z10) {
            Intent intent = new Intent(getActivity(), SetSecurityPasswordActivity.class);
            intent.putExtra("UPDATE_PASSWORD_KEY", true);
            startActivity(intent);
        }

        public void R() {
            p.E(getActivity(), null, new g(this));
        }

        public void Y() {
            if (e.e() == null) {
                this.f12269j.L0(false);
            } else {
                this.f12269j.L0(true);
            }
        }

        public void Z() {
            if (e.e() == null) {
                Toast.makeText(getActivity(), q3.e(R.string.setup_password_first), 0).show();
            } else {
                p.E(getActivity(), null, new f(this));
            }
        }

        @l(sticky = true, threadMode = ThreadMode.MAIN)
        public void onMessageEvent(s0 s0Var) {
            c.d().u(s0Var);
            Y();
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onStart() {
            super.onStart();
            c.d().r(this);
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onStop() {
            super.onStop();
            c.d().w(this);
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            q(R.xml.protection_manager_preferences);
            this.f12269j = (SwitchPreference) i("enable_disable_protection");
            Y();
            this.f12269j.q0(k2.p(CommunityMaterial.Icon3.cmd_shield_lock));
            this.f12269j.u0(new o5.b());
            this.f12269j.v0(new o5.c(this));
            Preference i10 = i("update_doc_password");
            i10.q0(k2.p(CommunityMaterial.Icon3.cmd_rename_box));
            i10.v0(new o5.d(this));
            SwitchPreference switchPreference = (SwitchPreference) i("enable_biometric_protection");
            switchPreference.q0(k2.p(CommunityMaterial.Icon2.cmd_fingerprint));
            switchPreference.L0(ProtectionManagerActivity.N());
            switchPreference.D0(true);
            switchPreference.v0(new o5.e(this, switchPreference));
        }
    }

    public static boolean N() {
        return com.cv.lufick.common.helper.c.d().f().d("IS_BIOMETRIC_ENABLE", false);
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_protection_manager);
        getSupportFragmentManager().q().s(R.id.protection_manager_frame, new a()).i();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f12268a = toolbar;
        setSupportActionBar(toolbar);
        this.f12268a.setTitle(R.string.protect_document);
        getSupportActionBar().s(true);
        getSupportActionBar().y(R.string.protect_document);
        this.f12268a.setNavigationOnClickListener(new o5.a(this));
        this.f12268a.setTitle(R.string.protect_document);
    }
}
