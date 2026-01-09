package com.cv.lufick.cloudsystem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.preference.h;
import androidx.work.f;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SettingsNativeActivity;
import com.cv.lufick.cloudsystem.sync.q0;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.helper.d0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.c1;
import com.cv.lufick.common.misc.z;
import com.cv.lufick.common.model.i;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
import z5.a0;
import z5.b0;
import z5.c0;
import z5.e0;
import z5.f0;
import z5.g0;
import z5.h0;
import z5.i0;
import z5.j0;
import z5.k0;
import z5.l0;
import z5.m;
import z5.t0;
import z5.x;
import z5.y;
/* loaded from: classes2.dex */
public class CloudSyncSetting extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    public RelativeLayout f13047a;

    /* renamed from: b */
    Toolbar f13048b;

    /* renamed from: c */
    ProgressBar f13049c;

    public /* synthetic */ void lambda$onCreate$0(View view) {
        onBackPressed();
    }

    public void N(String str) {
        Toolbar toolbar = this.f13048b;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    public void O(int i10, int i11) {
        ProgressBar progressBar = this.f13049c;
        if (progressBar != null) {
            if (i10 > 0 && i11 > 0) {
                progressBar.setIndeterminate(false);
                this.f13049c.setMax(i10);
                this.f13049c.setProgress(i11);
                return;
            }
            progressBar.setIndeterminate(true);
        }
    }

    public void P(boolean z10) {
        ProgressBar progressBar = this.f13049c;
        if (progressBar == null) {
            return;
        }
        if (z10) {
            progressBar.setVisibility(0);
        } else {
            progressBar.setVisibility(8);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (isTaskRoot()) {
            startActivity(new Intent(this, com.cv.lufick.common.helper.c.f13327d));
            finish();
            return;
        }
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.cloud_sync_settings_layout);
        getSupportFragmentManager().q().s(R.id.content_cloud_setting_frame, new a()).i();
        this.f13047a = (RelativeLayout) findViewById(R.id.progress_sync);
        this.f13048b = (Toolbar) findViewById(R.id.toolbar);
        N("");
        setSupportActionBar(this.f13048b);
        N(q3.e(R.string.cloud_sync_restore_title));
        getSupportActionBar().s(true);
        this.f13048b.setNavigationOnClickListener(new x(this));
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.sync_progress_bar);
        this.f13049c = progressBar;
        progressBar.setVisibility(8);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(i iVar) {
        to.c.d().u(iVar);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    /* loaded from: classes2.dex */
    public static class a extends h implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* renamed from: j */
        public SwitchPreference f13050j;

        /* renamed from: k */
        CloudSyncProgress f13051k;

        /* renamed from: l */
        Preference f13052l;

        /* renamed from: m */
        Preference f13053m;

        /* renamed from: n */
        q0 f13054n;

        /* renamed from: o */
        CloudUserLayout f13055o;

        /* renamed from: com.cv.lufick.cloudsystem.CloudSyncSetting$a$a */
        /* loaded from: classes2.dex */
        class C0280a implements m {
            C0280a() {
                a.this = r1;
            }

            @Override // z5.m
            public void a(f fVar, boolean z10) {
                CloudSyncProgress cloudSyncProgress = a.this.f13051k;
                if (cloudSyncProgress == null) {
                    return;
                }
                cloudSyncProgress.D0(z10);
                if (a.this.b0() != null) {
                    a.this.b0().P(z10);
                }
                if (fVar != null) {
                    int h10 = fVar.h("SYNC_PROGRESS_MAX", 0);
                    int h11 = fVar.h("SYNC_PROGRES", 0);
                    a.this.f13051k.K0(h10, h11, fVar.k("SYNC_PROGRESS_MSG"));
                    if (a.this.b0() != null) {
                        a.this.b0().O(h10, h11);
                    }
                }
                a.this.r0();
                a.this.s0();
            }

            @Override // z5.m
            public void b() {
                a.this.s0();
            }
        }

        public /* synthetic */ void d0() {
            u0(true);
            c.n(getActivity());
        }

        public /* synthetic */ void e0() {
            c.B(getActivity(), new b0(this));
        }

        public static /* synthetic */ boolean f0(Preference preference, Object obj) {
            com.cv.lufick.common.helper.c.d().f().k("AUTO_ADD_CLOUD_SYNC", ((Boolean) obj).booleanValue());
            return true;
        }

        public /* synthetic */ boolean g0(boolean z10, Preference preference) {
            i iVar;
            if (z10) {
                w4.o1("open_auto_upload_setting");
            }
            try {
                iVar = d0.a(false);
            } catch (Exception unused) {
                iVar = null;
            }
            if (iVar != null) {
                startActivity(new Intent(getActivity(), AutoUploadSetting.class));
            } else {
                Toast.makeText(getActivity(), q3.e(R.string.no_account_available), 0).show();
            }
            return false;
        }

        public /* synthetic */ boolean h0(Preference preference) {
            startActivity(new Intent(getActivity(), com.cv.lufick.common.helper.c.f13336m));
            return false;
        }

        public /* synthetic */ void i0() {
            if (r0.E()) {
                t0();
            } else {
                Toast.makeText(getActivity(), q3.e(R.string.enable_cloud_sync), 0).show();
            }
        }

        public /* synthetic */ void j0() {
            u0(false);
            c.n(getActivity());
        }

        public /* synthetic */ boolean k0(Preference preference, Object obj) {
            if (obj.toString().equals("true")) {
                if (!r0.w()) {
                    c.B(getActivity(), new a0(this));
                } else {
                    u0(true);
                    c.n(getActivity());
                }
                to.c.d().p(new com.cv.lufick.common.misc.r0());
                return false;
            }
            this.f13050j.B0(R.string.enable_cloud_sync);
            this.f13050j.z0("");
            com.cv.lufick.common.helper.c.d().f().k("auto_sync", false);
            com.cv.lufick.common.helper.c.d().f().k("CLOUD_SYNC_WARNING_NEVER_REMIND_ME_KEY", false);
            com.cv.lufick.cloudsystem.sync.a.b(false);
            com.cv.lufick.cloudsystem.sync.a.a();
            to.c.d().p(new com.cv.lufick.common.misc.r0());
            this.f13055o.O0();
            return true;
        }

        public /* synthetic */ void l0() {
            c.n(getActivity());
            LocalDatabase.I0().n();
            u0(true);
        }

        public /* synthetic */ void m0() {
            c.n(getActivity());
            LocalDatabase.I0().n();
            u0(false);
        }

        public /* synthetic */ boolean n0(Preference preference) {
            c.B(getActivity(), new c0(this));
            return true;
        }

        public /* synthetic */ boolean o0(Preference preference) {
            if (c0().size() == 0) {
                Toast.makeText(b0(), q3.e(R.string.no_account_available), 0).show();
                return true;
            }
            c.C(this);
            return true;
        }

        public /* synthetic */ boolean p0(Preference preference) {
            com.cv.lufick.cloudsystem.sync.a.d(getActivity(), true);
            return true;
        }

        public /* synthetic */ void q0() {
            u0(false);
        }

        public void r0() {
            Preference preference = this.f13052l;
            if (preference != null) {
                preference.z0(r0.o());
            }
        }

        public void s0() {
            Preference preference = this.f13053m;
            if (preference != null) {
                preference.z0(r0.n());
            }
        }

        private void t0() {
            startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.INTERNAL_CONTENT_URI), 100);
        }

        public CloudSyncSetting b0() {
            if (getActivity() != null) {
                return (CloudSyncSetting) getActivity();
            }
            return null;
        }

        public List<i> c0() {
            return CVDatabaseHandler.c2().a1();
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int i10, int i11, Intent intent) {
            super.onActivityResult(i10, i11, intent);
            if (i11 == -1 && i10 == 100 && intent != null) {
                t0.f(getActivity(), intent.getData(), this.f13055o);
            }
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onCreate(Bundle bundle) {
            SpannableString O;
            super.onCreate(bundle);
            q(R.xml.cloud_preferences);
            CloudUserLayout cloudUserLayout = (CloudUserLayout) i("user_detail");
            this.f13055o = cloudUserLayout;
            cloudUserLayout.U = new y(this);
            this.f13055o.V = new z5.d0(this);
            SwitchPreference switchPreference = (SwitchPreference) i("auto_sync");
            this.f13050j = switchPreference;
            switchPreference.q0(k2.p(CommunityMaterial.Icon.cmd_cloud_upload));
            if (r0.E()) {
                u0(false);
            } else {
                this.f13050j.L0(false);
                this.f13050j.B0(R.string.enable_cloud_sync);
                this.f13050j.z0("");
            }
            this.f13050j.u0(new e0(this));
            if (b0().getIntent().getBooleanExtra("START_SIGN_IN", false)) {
                c.B(getActivity(), new f0(this));
            }
            Preference i10 = i("select_default_sync_account");
            i10.q0(k2.p(CommunityMaterial.Icon2.cmd_key_plus));
            i10.v0(new g0(this));
            Preference i11 = i("delete_sync_account");
            i11.q0(k2.p(CommunityMaterial.Icon3.cmd_sync_off));
            i11.v0(new h0(this));
            i("SYNC_FREQUENCY").q0(k2.p(CommunityMaterial.Icon.cmd_calendar_outline));
            i("SYNC_OVER_NETWORK").q0(k2.p(CommunityMaterial.Icon3.cmd_signal_cellular_2));
            this.f13051k = (CloudSyncProgress) i("progress_sync");
            q0 q0Var = new q0(b0());
            this.f13054n = q0Var;
            q0Var.c(new C0280a());
            this.f13052l = i("syncronize");
            r0();
            this.f13052l.v0(new i0(this));
            SwitchPreference switchPreference2 = (SwitchPreference) i("auto_add_cloud_sync");
            switchPreference2.q0(k2.p(CommunityMaterial.Icon2.cmd_file_upload_outline));
            switchPreference2.L0(r0.A());
            switchPreference2.u0(new j0());
            Preference i12 = i("open_auto_upload_setting");
            i12.q0(k2.p(CommunityMaterial.Icon3.cmd_progress_upload));
            boolean Y0 = w4.Y0("open_auto_upload_setting");
            if (Y0 && i12.E() != null && (O = SettingsNativeActivity.O(i12.toString())) != null) {
                i12.C0(O);
            }
            i12.v0(new k0(this, Y0));
            Preference i13 = i("open_upload_history");
            i13.q0(k2.p(CommunityMaterial.Icon2.cmd_history));
            i13.v0(new l0(this));
            this.f13053m = i("sync_status");
        }

        @l(sticky = true, threadMode = ThreadMode.MAIN)
        public void onMessageEvent(z zVar) {
            to.c.d().u(zVar);
            c.A();
            if (!r0.w()) {
                c.B(getActivity(), new z5.z(this));
                return;
            }
            u0(false);
            com.cv.lufick.cloudsystem.sync.a.d(getActivity(), true);
        }

        @Override // androidx.fragment.app.Fragment
        public void onPause() {
            super.onPause();
            u().B().unregisterOnSharedPreferenceChangeListener(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            u().B().registerOnSharedPreferenceChangeListener(this);
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (TextUtils.equals(str, "SYNC_FREQUENCY") || TextUtils.equals(str, "SYNC_OVER_NETWORK")) {
                com.cv.lufick.cloudsystem.sync.a.b(true);
            }
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onStart() {
            super.onStart();
            to.c.d().r(this);
        }

        @Override // androidx.preference.h, androidx.fragment.app.Fragment
        public void onStop() {
            super.onStop();
            to.c.d().w(this);
        }

        public void u0(boolean z10) {
            boolean z11;
            List<i> c02 = c0();
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            Preference.d s10 = this.f13050j.s();
            this.f13050j.u0(null);
            Iterator<i> it2 = c02.iterator();
            while (true) {
                if (it2.hasNext()) {
                    i next = it2.next();
                    if (!TextUtils.isEmpty(f10.j("DEFAULT_ACCOUNT", "")) && TextUtils.equals(f10.j("DEFAULT_ACCOUNT", ""), next.e())) {
                        this.f13050j.C0(q3.e(R.string.cloud_sync_enabled));
                        this.f13050j.z0(q3.e(R.string.account) + " : " + next.f13876d);
                        z11 = true;
                        this.f13050j.L0(true);
                        f10.k("auto_sync", true);
                        com.cv.lufick.cloudsystem.sync.a.b(z10);
                        break;
                    }
                } else {
                    z11 = false;
                    break;
                }
            }
            if (!z11) {
                f10.k("auto_sync", false);
                this.f13050j.B0(R.string.enable_cloud_sync);
                this.f13050j.z0("");
                this.f13050j.L0(false);
                com.cv.lufick.cloudsystem.sync.a.b(z10);
            }
            CloudUserLayout cloudUserLayout = this.f13055o;
            if (cloudUserLayout != null) {
                cloudUserLayout.O0();
            }
            to.c.d().p(new com.cv.lufick.common.misc.j0());
            this.f13050j.u0(s10);
        }

        @l(sticky = true, threadMode = ThreadMode.MAIN)
        public void onMessageEvent(com.cv.lufick.common.misc.b0 b0Var) {
            to.c.d().u(b0Var);
            r0();
            s0();
        }

        @l(sticky = true, threadMode = ThreadMode.MAIN)
        public void onMessageEvent(c1 c1Var) {
            to.c.d().u(c1Var);
            com.cv.lufick.cloudsystem.sync.l0.l(c1Var.f13723a, getActivity(), c1Var.f13724b);
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
        }
    }
}
