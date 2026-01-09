package com.cv.docscanner.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.h;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.cloudsystem.sync.a0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.l;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.j8;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import r4.a1;
import r4.b1;
import r4.c1;
import r4.d1;
import r4.e1;
import r4.f1;
import r4.u0;
import r4.v0;
import r4.w0;
import r4.x0;
import r4.y0;
import r4.z0;
/* loaded from: classes.dex */
public class LocalBackupSettings extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Context f11207a;

    /* renamed from: b */
    Toolbar f11208b;

    /* renamed from: c */
    LocalBackupDBSync f11209c;

    /* loaded from: classes.dex */
    public static class a extends h {
        private void U() {
            LocalBackupSettings localBackupSettings = (LocalBackupSettings) getActivity();
            if (localBackupSettings != null && a0.o()) {
                if (j8.n()) {
                    localBackupSettings.getPermissionHelper().f(new f1(localBackupSettings));
                } else {
                    localBackupSettings.P();
                }
            }
        }

        public /* synthetic */ void W(Preference preference) {
            e0(preference);
            U();
        }

        public /* synthetic */ boolean X(Preference preference, Preference preference2) {
            try {
                String j10 = com.cv.lufick.common.helper.c.d().f().j(a0.f13095b, "");
                w4.j1("DLP_BACKUP_CHANGED_" + j10);
            } catch (Exception unused) {
            }
            LocalBackupSettings.U(getActivity(), new e1(this, preference));
            return false;
        }

        public /* synthetic */ boolean Y(LocalBackupDBSync localBackupDBSync, Preference preference, Preference preference2) {
            localBackupDBSync.y(true, localBackupDBSync.B(LocalBackupDBSync.DLPCallbackType.BACKUP));
            e0(preference);
            return false;
        }

        public static /* synthetic */ boolean Z(LocalBackupDBSync localBackupDBSync, Preference preference) {
            localBackupDBSync.n0(localBackupDBSync.B(LocalBackupDBSync.DLPCallbackType.RESTORE));
            return false;
        }

        public static /* synthetic */ void a0(LocalBackupDBSync localBackupDBSync, MaterialDialog materialDialog, DialogAction dialogAction) {
            localBackupDBSync.m0(localBackupDBSync.B(LocalBackupDBSync.DLPCallbackType.DELETE));
        }

        public static /* synthetic */ boolean b0(LocalBackupDBSync localBackupDBSync, Preference preference) {
            localBackupDBSync.j0(q3.e(R.string.are_you_sure_want_continue), new c1(localBackupDBSync));
            return false;
        }

        public static /* synthetic */ void c0(LocalBackupDBSync localBackupDBSync, Preference preference, LocalBackupSettings localBackupSettings, boolean z10) {
            if (z10) {
                LocalBackupDBSync.c B = localBackupDBSync.B(LocalBackupDBSync.DLPCallbackType.CALCULATE_SIZE);
                B.f13090a = preference;
                localBackupDBSync.o0(B);
                return;
            }
            w4.z1(localBackupSettings, q3.e(R.string.no_backup_found));
        }

        public static /* synthetic */ boolean d0(LocalBackupSettings localBackupSettings, LocalBackupDBSync localBackupDBSync, Preference preference, Preference preference2) {
            a0.p(localBackupSettings, new d1(localBackupDBSync, preference, localBackupSettings));
            return false;
        }

        private void e0(Preference preference) {
            CharSequence e10;
            String j10 = com.cv.lufick.common.helper.c.d().f().j(a0.f13095b, "");
            if (!TextUtils.equals(j10, "Limited") && !TextUtils.isEmpty(j10)) {
                if (TextUtils.equals(j10, a0.f13097d)) {
                    e10 = q3.e(R.string.full_backup_enabled);
                } else if (TextUtils.equals(j10, a0.f13096c)) {
                    e10 = q3.e(R.string.offline_backup_disabled);
                } else {
                    e10 = q3.e(R.string.limited_backup_enabled);
                }
                preference.z0(e10);
                return;
            }
            String str = q3.e(R.string.limited_backup_enabled) + TokenAuthenticationScheme.SCHEME_DELIMITER + Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), 400000000L);
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#e54304")), 0, str.length(), 33);
            preference.z0(spannableString);
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            q(R.xml.local_backup_preferences);
            LocalBackupSettings localBackupSettings = (LocalBackupSettings) getActivity();
            LocalBackupDBSync localBackupDBSync = localBackupSettings.f11209c;
            Preference i10 = i("local_backup_type");
            i10.q0(k2.p(CommunityMaterial.Icon3.cmd_sync));
            e0(i10);
            i10.v0(new x0(this, i10));
            Preference i11 = i("backup_local_data");
            i11.q0(k2.p(CommunityMaterial.Icon.cmd_export));
            i11.v0(new y0(this, localBackupDBSync, i10));
            Preference i12 = i("restore_local_backup_data");
            i12.q0(k2.p(CommunityMaterial.Icon.cmd_backup_restore));
            i12.v0(new z0(localBackupDBSync));
            Preference i13 = i("clear_local_backup_data");
            i13.q0(k2.p(CommunityMaterial.Icon.cmd_delete_empty));
            i13.v0(new a1(localBackupDBSync));
            Preference i14 = i("total_backup_size");
            i14.q0(k2.p(CommunityMaterial.Icon.cmd_disc));
            i14.C0(q3.e(R.string.total_backup_size) + " : " + q3.e(R.string.click_to_calculate));
            i14.v0(new b1(localBackupSettings, localBackupDBSync, i14));
            Preference i15 = i("dlp_backup_info");
            if (i15 != null) {
                i15.z0(Html.fromHtml(q3.e(R.string.backup_info_msg)));
            }
        }
    }

    public /* synthetic */ void Q(MaterialDialog materialDialog, DialogAction dialogAction) {
        LocalBackupDBSync localBackupDBSync = this.f11209c;
        localBackupDBSync.n0(localBackupDBSync.B(LocalBackupDBSync.DLPCallbackType.RESTORE));
    }

    public static /* synthetic */ boolean R(List list, l lVar, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        com.cv.lufick.common.helper.c.d().f().o(a0.f13095b, (String) list.get(i10));
        if (lVar != null) {
            lVar.a();
            return true;
        }
        return true;
    }

    private void T() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(true);
        }
    }

    static void U(Context context, l lVar) {
        int indexOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(a0.f13096c, "Disable (Disable offline backup)");
        linkedHashMap.put(a0.f13097d, "Enable (Enable full document backup)");
        linkedHashMap.put("Limited", "Limited (Backup recently added documents only)");
        ArrayList arrayList = new ArrayList(linkedHashMap.keySet());
        String j10 = com.cv.lufick.common.helper.c.d().f().j(a0.f13095b, "Limited");
        if (TextUtils.isEmpty(j10)) {
            indexOf = -1;
        } else {
            indexOf = arrayList.indexOf(j10);
        }
        new MaterialDialog.e(context).S(R.string.select_backup_option).y(linkedHashMap.values()).C(indexOf, new v0(arrayList, lVar)).L(R.string.select).P();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public void P() {
        try {
            if (this.f11209c.F()) {
                this.f11209c.k0(q3.e(R.string.restore_existing_backups_file_msg), new w0(this), null);
            } else {
                LocalBackupDBSync localBackupDBSync = this.f11209c;
                localBackupDBSync.y(true, localBackupDBSync.B(LocalBackupDBSync.DLPCallbackType.BACKUP));
            }
        } catch (Exception e10) {
            w4.z1(this, o6.a.h(e10));
        }
    }

    public void S(String str) {
        Toolbar toolbar = this.f11208b;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f11209c.a0(i10, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_import_and_export);
        this.f11209c = new LocalBackupDBSync(this);
        getSupportFragmentManager().q().s(R.id.content_import_and_export, new a()).i();
        T();
        this.f11207a = this;
        this.f11208b = (Toolbar) findViewById(R.id.toolbar);
        S("");
        setSupportActionBar(this.f11208b);
        S(q3.e(R.string.backup_and_restore));
        getSupportActionBar().s(true);
        this.f11208b.setNavigationOnClickListener(new u0(this));
        initGlobal(r6.b.f51797p);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }
}
