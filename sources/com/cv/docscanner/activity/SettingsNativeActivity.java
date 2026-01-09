package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.CameraSettingEnum;
import com.cv.docscanner.cameraX.k0;
import com.cv.docscanner.helper.VersionNameLayout;
import com.cv.docscanner.protection.activity.ProtectionManagerActivity;
import com.cv.docscanner.views.Help;
import com.cv.lufick.cloudsystem.CloudSyncSetting;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.activity.InternalSettingsActivity;
import com.cv.lufick.common.enums.DateTimeFormatEnum;
import com.cv.lufick.common.helper.i4;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.l4;
import com.cv.lufick.common.helper.p2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.cv.lufick.common.helper.w3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.s;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.d6;
import g5.h3;
import g5.ha;
import g5.j8;
import g5.o8;
import g5.x2;
import java.util.ArrayList;
import java.util.Arrays;
import r4.a5;
import r4.a6;
import r4.b5;
import r4.b6;
import r4.c5;
import r4.c6;
import r4.d5;
import r4.e5;
import r4.e6;
import r4.f5;
import r4.f6;
import r4.g5;
import r4.g6;
import r4.h5;
import r4.i5;
import r4.j5;
import r4.k5;
import r4.l5;
import r4.m5;
import r4.n5;
import r4.o5;
import r4.p5;
import r4.q5;
import r4.r5;
import r4.s5;
import r4.t5;
import r4.u4;
import r4.u5;
import r4.v4;
import r4.v5;
import r4.w2;
import r4.w5;
import r4.x4;
import r4.x5;
import r4.y4;
import r4.y5;
import r4.z4;
import r4.z5;
import s4.g;
/* loaded from: classes.dex */
public class SettingsNativeActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    public boolean f11353a = false;

    /* renamed from: b */
    Context f11354b;

    /* renamed from: c */
    Toolbar f11355c;

    /* loaded from: classes.dex */
    public static class a extends androidx.preference.h {

        /* renamed from: j */
        int f11356j = 0;

        /* renamed from: k */
        String f11357k = null;

        /* renamed from: com.cv.docscanner.activity.SettingsNativeActivity$a$a */
        /* loaded from: classes.dex */
        public class C0271a implements MaterialDialog.j {
            C0271a() {
                a.this = r1;
            }

            @Override // com.afollestad.materialdialogs.MaterialDialog.j
            public boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
                return false;
            }
        }

        /* loaded from: classes.dex */
        public class b extends xg.a<s4.g> {

            /* renamed from: a */
            final /* synthetic */ ug.a f11359a;

            b(ug.a aVar) {
                this.f11359a = aVar;
            }

            @Override // xg.a, xg.c
            public View a(RecyclerView.e0 e0Var) {
                if (e0Var instanceof g.a) {
                    return ((g.a) e0Var).f52232b;
                }
                return null;
            }

            @Override // xg.a
            /* renamed from: d */
            public void c(View view, int i10, sg.b<s4.g> bVar, s4.g gVar) {
                a.t1(i10, this.f11359a);
            }
        }

        /* loaded from: classes.dex */
        class c implements Preference.d {

            /* renamed from: a */
            final /* synthetic */ boolean f11360a;

            /* renamed from: b */
            final /* synthetic */ SwitchPreference f11361b;

            /* renamed from: c */
            final /* synthetic */ SwitchPreference f11362c;

            /* renamed from: d */
            final /* synthetic */ Preference f11363d;

            c(boolean z10, SwitchPreference switchPreference, SwitchPreference switchPreference2, Preference preference) {
                a.this = r1;
                this.f11360a = z10;
                this.f11361b = switchPreference;
                this.f11362c = switchPreference2;
                this.f11363d = preference;
            }

            @Override // androidx.preference.Preference.d
            public boolean a(Preference preference, Object obj) {
                if (this.f11360a) {
                    w4.o1("tag_item_key");
                }
                boolean booleanValue = ((Boolean) obj).booleanValue();
                s6.a.f52285a = com.cv.lufick.common.model.f.f13847d;
                to.c.d().p(new r0().a());
                a.this.u1(this.f11361b, this.f11362c, this.f11363d, booleanValue);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class d implements Preference.e {

            /* renamed from: a */
            final /* synthetic */ SwitchPreference f11365a;

            d(SwitchPreference switchPreference) {
                a.this = r1;
                this.f11365a = switchPreference;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                com.cv.lufick.common.helper.c.d().f().k(CameraSettingEnum.HOMESCREEN.name(), this.f11365a.K0());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class e implements Preference.e {

            /* renamed from: a */
            final /* synthetic */ SwitchPreference f11367a;

            e(SwitchPreference switchPreference) {
                a.this = r1;
                this.f11367a = switchPreference;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                com.cv.lufick.common.helper.c.d().f().k(CameraSettingEnum.CAPTURESOUND.name(), this.f11367a.K0());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class f implements Preference.e {

            /* renamed from: a */
            final /* synthetic */ boolean f11369a;

            f(boolean z10) {
                a.this = r1;
                this.f11369a = z10;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                if (this.f11369a) {
                    w4.o1("feedback_via_email");
                }
                d5.d.z(a.this.getActivity());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class g implements Preference.e {
            g() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                Help.P(a.this.getActivity());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class h implements Preference.e {
            h() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                a.this.startActivity(new Intent(com.cv.lufick.common.helper.c.d(), RenameSettings.class));
                return false;
            }
        }

        /* loaded from: classes.dex */
        class i implements Preference.e {
            i() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                a.this.startActivity(new Intent(com.cv.lufick.common.helper.c.d(), DonateActivity.class));
                return false;
            }
        }

        /* loaded from: classes.dex */
        class j implements Preference.e {
            j() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                a.this.startActivity(new Intent(com.cv.lufick.common.helper.c.d(), CustomThemeActivity.class));
                return false;
            }
        }

        /* loaded from: classes.dex */
        class k implements Preference.e {
            k() {
                a.this = r1;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                a.this.startActivity(new Intent(com.cv.lufick.common.helper.c.d(), ProtectionManagerActivity.class));
                return false;
            }
        }

        private SettingsNativeActivity B0() {
            try {
                return (SettingsNativeActivity) getActivity();
            } catch (Exception e10) {
                o6.a.h(e10);
                return null;
            }
        }

        public /* synthetic */ void C0(String[] strArr, MaterialDialog materialDialog, DialogAction dialogAction) {
            try {
                int n10 = materialDialog.n();
                if (w4.T0(strArr, n10)) {
                    String str = strArr[n10];
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                    w4.H0(getActivity()).p("SELECTED_LANGUAGE_KEY", str);
                    p2.g(com.cv.lufick.common.helper.c.d(), w4.G0());
                    to.c.d().p(new s());
                    getActivity().getIntent().putExtra(ha.f43138c, "language_settings");
                    com.lufick.globalappsmodule.theme.c.b(getActivity());
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        public /* synthetic */ void D0() {
            int i10 = this.f11356j + 1;
            this.f11356j = i10;
            if (i10 == 30) {
                this.f11356j = 0;
                p1(getActivity());
            }
        }

        public /* synthetic */ boolean E0(Preference preference) {
            startActivity(new Intent(getActivity(), PDFSettingActivity.class));
            return false;
        }

        public /* synthetic */ boolean F0(Preference preference, Preference preference2) {
            o8.i(getActivity(), new k5(this, preference));
            return true;
        }

        public static /* synthetic */ void G0(Preference preference, ColorOptionEnum colorOptionEnum) {
            if (colorOptionEnum != null) {
                w4.G0().o(z7.f.f55827a, colorOptionEnum.name());
            }
            preference.z0(z7.f.b(null).toString());
        }

        public /* synthetic */ boolean H0(Preference preference, Preference preference2) {
            x2.h(getActivity(), z7.f.b(null), new v5(preference));
            return true;
        }

        public /* synthetic */ boolean I0(Preference preference) {
            i4.m(getContext(), true, null);
            return false;
        }

        public /* synthetic */ boolean J0(String str, String[] strArr, Preference preference) {
            o1(preference, str, strArr);
            return false;
        }

        public /* synthetic */ boolean K0(boolean z10, SwitchPreference switchPreference, Preference preference) {
            if (z10) {
                w4.o1("analytics_setting");
            }
            if (!switchPreference.K0()) {
                w4.A1(getActivity(), q3.e(R.string.message), q3.e(R.string.analytics_disabling_message));
            }
            FirebaseAnalytics.getInstance(getContext()).b(switchPreference.K0());
            com.cv.lufick.common.helper.c.d().f().k("analytics_setting_key", switchPreference.K0());
            return false;
        }

        public /* synthetic */ boolean L0(boolean z10, Preference preference) {
            if (z10) {
                w4.o1("cloud_storage");
            }
            startActivity(new Intent(com.cv.lufick.common.helper.c.d(), CloudSyncSetting.class));
            return false;
        }

        public /* synthetic */ boolean M0(boolean z10, Preference preference) {
            if (z10) {
                w4.o1("import_export_option");
            }
            startActivity(new Intent(com.cv.lufick.common.helper.c.d(), ImportExportSettings.class));
            return false;
        }

        public /* synthetic */ boolean N0(Preference preference) {
            startActivity(new Intent(com.cv.lufick.common.helper.c.d(), LocalBackupSettings.class));
            return false;
        }

        public /* synthetic */ boolean O0(Preference preference) {
            w4.z1(getActivity(), q3.e(R.string.document_storage_location_desc));
            return false;
        }

        public /* synthetic */ boolean P0(Preference preference) {
            startActivity(new Intent(getActivity(), OCRSetting.class));
            return false;
        }

        public /* synthetic */ boolean R0(SwitchPreference switchPreference, Preference preference, Object obj) {
            if (j8.m() && h3.g(B0()) != null) {
                h3.g(B0()).f(new q5(this, switchPreference, obj));
                return true;
            }
            Q0(switchPreference, obj);
            return true;
        }

        public static /* synthetic */ boolean S0(SwitchPreference switchPreference, Preference preference) {
            com.cv.lufick.common.helper.c.d().f().k("SYSTEM_DEFAULT_GALLERY", switchPreference.K0());
            return false;
        }

        public static /* synthetic */ boolean T0(SwitchPreference switchPreference, Preference preference) {
            to.c.d().p(new r0());
            com.cv.lufick.common.helper.c.d().f().k("BREADCRUMB_IS_ENABLE_KEY", switchPreference.K0());
            return false;
        }

        public /* synthetic */ boolean U0(Preference preference) {
            l4.f(getActivity());
            return false;
        }

        public /* synthetic */ void V0(d6 d6Var, wb.d dVar) {
            if (dVar != null) {
                Toast.makeText(getActivity(), dVar.b(), 0).show();
            } else {
                com.cv.lufick.common.helper.f.g(d6Var);
            }
        }

        public /* synthetic */ boolean W0(d6 d6Var, Preference preference) {
            d6Var.l(getActivity(), new u5(this, d6Var));
            return false;
        }

        public static /* synthetic */ boolean X0(boolean z10, Preference preference, Object obj) {
            if (z10) {
                w4.o1("recent_item_key");
            }
            to.c.d().p(new r0().a());
            return true;
        }

        public static /* synthetic */ boolean Y0(boolean z10, Preference preference, Object obj) {
            if (z10) {
                w4.o1("favourite_item_key");
            }
            to.c.d().p(new r0().a());
            return true;
        }

        public /* synthetic */ boolean Z0(Preference preference) {
            q1(preference);
            return false;
        }

        public static /* synthetic */ boolean a1(boolean z10, Preference preference, Object obj) {
            if (z10) {
                w4.o1("tool_shortcut_key");
            }
            to.c.d().p(new r0().a());
            return true;
        }

        public /* synthetic */ boolean b1(boolean z10, Preference preference) {
            if (z10) {
                w4.o1("date_and_time_setting");
            }
            r1(getActivity());
            return false;
        }

        public static /* synthetic */ boolean c1(SwitchPreference switchPreference, Preference preference) {
            com.cv.lufick.common.helper.c.d().f().k("CAMERA_OPTION_KEY", switchPreference.K0());
            return false;
        }

        public /* synthetic */ void e1(r4 r4Var, EditText editText, Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
            r4Var.b(editText);
            materialDialog.dismiss();
            if (editText.getText().toString().equals("dev@123")) {
                activity.startActivity(new Intent(activity, InternalSettingsActivity.class));
            } else {
                v1(activity);
            }
        }

        public static /* synthetic */ void f1(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
            r4Var.b(editText);
            materialDialog.dismiss();
        }

        public static /* synthetic */ void g1(EditText editText, Preference preference, r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
            try {
                int parseInt = Integer.parseInt(editText.getText().toString());
                if (parseInt >= 10 && parseInt <= 100) {
                    com.cv.lufick.common.helper.c.d().f().l("RECENT_NUMBER", parseInt);
                    to.c.d().p(new r0());
                    preference.z0(String.valueOf(com.cv.lufick.common.helper.c.d().f().f("RECENT_NUMBER", 50)));
                    r4Var.b(editText);
                    materialDialog.dismiss();
                } else {
                    editText.setError(q3.e(R.string.input_value_error_msg));
                }
            } catch (NumberFormatException unused) {
                editText.setError(q3.e(R.string.invalid_value));
            } catch (Exception unused2) {
                editText.setError(q3.e(R.string.unable_to_process_request));
            }
        }

        public static /* synthetic */ void h1(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
            r4Var.b(editText);
            materialDialog.dismiss();
        }

        public static /* synthetic */ boolean i1(ug.a aVar, View view, sg.c cVar, s4.g gVar, int i10) {
            t1(i10, aVar);
            return false;
        }

        public static /* synthetic */ void j1(ug.a aVar, DateTimeFormatEnum[] dateTimeFormatEnumArr, MaterialDialog materialDialog, DialogAction dialogAction) {
            for (s4.g gVar : aVar.I0()) {
                if (gVar.g()) {
                    dateTimeFormatEnumArr[0] = gVar.f52230a;
                    w4.G0().o(s4.g.f52229c, gVar.f52230a.name());
                    to.c.d().p(new r0());
                    to.c.d().p(new y0());
                    return;
                }
            }
        }

        public static /* synthetic */ void k1(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
            Intent intent = new Intent(activity, ThemePreviewActivity.class);
            intent.putExtra("for_date_time_preview", true);
            activity.startActivity(intent);
        }

        public /* synthetic */ void n1(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
            p1(activity);
        }

        private void o1(Preference preference, String str, String[] strArr) {
            new MaterialDialog.e(getActivity()).S(R.string.language_settings).x(R.array.language_list).C(SettingsNativeActivity.N(str, strArr), new C0271a()).L(R.string.multi_select).K(new p5(this, strArr)).E(R.string.close).P();
        }

        private void p1(Activity activity) {
            View inflate = activity.getLayoutInflater().inflate(R.layout.password_input_layout, (ViewGroup) null);
            EditText editText = (EditText) inflate.findViewById(R.id.password_edittext);
            editText.requestFocus();
            r4 r4Var = new r4();
            new MaterialDialog.e(activity).S(R.string.enter_password).o(inflate, false).g(false).M(q3.e(R.string.f11025ok)).K(new w5(this, r4Var, editText, activity)).E(R.string.cancel).I(new x5(r4Var, editText)).P();
            r4Var.e(editText);
        }

        private void q1(Preference preference) {
            int f10 = com.cv.lufick.common.helper.c.d().f().f("RECENT_NUMBER", 50);
            View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.inflate_recent_document_layout, (ViewGroup) null);
            EditText editText = (EditText) inflate.findViewById(R.id.edittext);
            editText.setText(String.valueOf(f10));
            editText.setInputType(2);
            r4 r4Var = new r4();
            new MaterialDialog.e(getActivity()).T(q3.e(R.string.set_number_of_recent_items)).o(inflate, false).f(false).c(false).M(q3.e(R.string.f11025ok)).K(new s5(editText, preference, r4Var)).F(q3.e(R.string.cancel)).I(new t5(r4Var, editText)).P();
            r4Var.e(editText);
        }

        public static void r1(Activity activity) {
            try {
                DateTimeFormatEnum[] dateTimeFormatEnumArr = new DateTimeFormatEnum[1];
                try {
                    dateTimeFormatEnumArr[0] = DateTimeFormatEnum.valueOf(w4.H0(activity).j(s4.g.f52229c, DateTimeFormatEnum.SHORT.name()));
                } catch (Exception e10) {
                    o6.a.h(e10);
                    dateTimeFormatEnumArr[0] = DateTimeFormatEnum.SHORT;
                }
                View inflate = View.inflate(activity, R.layout.inflate_recycler_view_layout, null);
                ((TextView) inflate.findViewById(R.id.note_text)).setVisibility(0);
                ((TextView) inflate.findViewById(R.id.description_text)).setText(q3.e(R.string.note) + ": " + q3.e(R.string.date_time_setting_description));
                RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recycler_view);
                recyclerView.setLayoutManager(new LinearLayoutManager(activity));
                ug.a aVar = new ug.a();
                recyclerView.setAdapter(aVar);
                ArrayList arrayList = new ArrayList();
                y0(arrayList, dateTimeFormatEnumArr[0]);
                aVar.C0(arrayList);
                aVar.p0(false);
                aVar.y0(true);
                aVar.n0(new b(aVar));
                aVar.q0(new l5(aVar));
                new MaterialDialog.e(activity).o(inflate, true).S(R.string.date_and_time).L(R.string.apply).K(new m5(aVar, dateTimeFormatEnumArr)).G(R.string.preview).J(new n5(activity)).E(R.string.close).I(new o5()).P();
            } catch (Exception e11) {
                o6.a.h(e11);
            }
        }

        /* renamed from: s1 */
        public void d1(Preference preference) {
            ExportModeEnum b10 = com.cv.lufick.common.misc.i.b();
            preference.z0(getString(R.string.select_export_quality) + " : " + b10.getName());
        }

        public static void t1(int i10, ug.a<s4.g> aVar) {
            boolean z10;
            for (int i11 = 0; i11 < aVar.getItemCount(); i11++) {
                s4.g G0 = aVar.G0(i11);
                if (i11 == i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                G0.h(z10);
            }
            aVar.T();
        }

        public void u1(SwitchPreference switchPreference, SwitchPreference switchPreference2, Preference preference, boolean z10) {
            int i10;
            int i11;
            switchPreference.n0(z10);
            switchPreference2.n0(z10);
            preference.n0(z10);
            dh.c p10 = k2.p(CommunityMaterial.Icon2.cmd_history);
            int i12 = 160;
            if (z10) {
                i10 = 160;
            } else {
                i10 = 80;
            }
            switchPreference.q0(p10.b(i10));
            dh.c p11 = k2.p(CommunityMaterial.Icon2.cmd_heart);
            if (z10) {
                i11 = 160;
            } else {
                i11 = 80;
            }
            switchPreference2.q0(p11.b(i11));
            dh.c p12 = k2.p(CommunityMaterial.Icon2.cmd_file_document_multiple);
            if (!z10) {
                i12 = 80;
            }
            preference.q0(p12.b(i12));
        }

        private void v1(Activity activity) {
            new MaterialDialog.e(activity).S(R.string.error).m("The password you have entered is incorrect. \n \nPlease try again!").f(false).E(R.string.cancel).I(new y5()).L(R.string.retry).K(new z5(this, activity)).P();
        }

        public static void y0(ArrayList<s4.g> arrayList, DateTimeFormatEnum dateTimeFormatEnum) {
            boolean z10;
            s4.g gVar = new s4.g(DateTimeFormatEnum.SHORT);
            boolean z11 = true;
            if (dateTimeFormatEnum == gVar.f52230a) {
                z10 = true;
            } else {
                z10 = false;
            }
            gVar.h(z10);
            arrayList.add(gVar);
            s4.g gVar2 = new s4.g(DateTimeFormatEnum.LONG);
            if (dateTimeFormatEnum != gVar2.f52230a) {
                z11 = false;
            }
            gVar2.h(z11);
            arrayList.add(gVar2);
        }

        /* renamed from: z0 */
        public void Q0(SwitchPreference switchPreference, Object obj) {
            com.cv.lufick.common.helper.c.d().f().k("AUTO_ADD_GALLERY_SAVE", ((Boolean) obj).booleanValue());
            if (w3.j()) {
                switchPreference.z0(q3.e(R.string.save_the_document_into_gallery_automatically) + " (Storage/Pictures)");
                return;
            }
            switchPreference.z0(q3.e(R.string.save_the_document_into_gallery_automatically));
        }

        public String A0(String str, String[] strArr, String[] strArr2) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return q3.e(R.string.auto_select);
                }
                int N = SettingsNativeActivity.N(str, strArr);
                String e10 = q3.e(R.string.auto_select);
                if (w4.T0(strArr2, N)) {
                    e10 = strArr2[N];
                }
                return e10 + "--" + str;
            } catch (Exception unused) {
                return q3.e(R.string.auto_select);
            }
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            int i10;
            int i11;
            CharSequence E;
            SpannableString O;
            CharSequence E2;
            SpannableString O2;
            CharSequence E3;
            SpannableString O3;
            CharSequence E4;
            SpannableString O4;
            CharSequence E5;
            SpannableString O5;
            CharSequence E6;
            SpannableString O6;
            CharSequence E7;
            SpannableString O7;
            CharSequence E8;
            SpannableString O8;
            CharSequence E9;
            SpannableString O9;
            q(R.xml.preferences);
            if (getActivity() != null && getActivity().getIntent() != null) {
                this.f11357k = getActivity().getIntent().getStringExtra(ha.f43138c);
            }
            ((VersionNameLayout) i("version_name")).P = new v4(this);
            Preference i12 = i("pdf_setting_pref_key");
            i12.q0(k2.p(CommunityMaterial.Icon.cmd_cogs));
            i12.v0(new x4(this));
            Preference i13 = i("ocr_setting_key");
            i13.q0(k2.p(CommunityMaterial.Icon2.cmd_format_text));
            i13.v0(new b5(this));
            boolean d10 = com.cv.lufick.common.helper.c.d().f().d("tag_item_key", q3.a(R.bool.tab_visibility_dv).booleanValue());
            SwitchPreference switchPreference = (SwitchPreference) i("recent_item_key");
            boolean Y0 = w4.Y0("recent_item_key");
            dh.c p10 = k2.p(CommunityMaterial.Icon2.cmd_history);
            int i14 = 160;
            if (d10) {
                i10 = 160;
            } else {
                i10 = 80;
            }
            switchPreference.q0(p10.b(i10));
            switchPreference.n0(d10);
            if (Y0 && (E9 = switchPreference.E()) != null && (O9 = SettingsNativeActivity.O(E9.toString())) != null) {
                switchPreference.C0(O9);
            }
            switchPreference.u0(new c5(Y0));
            SwitchPreference switchPreference2 = (SwitchPreference) i("favourite_item_key");
            boolean Y02 = w4.Y0("favourite_item_key");
            dh.c p11 = k2.p(CommunityMaterial.Icon2.cmd_heart);
            if (d10) {
                i11 = 160;
            } else {
                i11 = 80;
            }
            switchPreference2.q0(p11.b(i11));
            switchPreference2.n0(d10);
            if (Y02 && (E8 = switchPreference2.E()) != null && (O8 = SettingsNativeActivity.O(E8.toString())) != null) {
                switchPreference2.C0(O8);
            }
            switchPreference2.u0(new d5(Y02));
            Preference i15 = i("recent_number");
            dh.c p12 = k2.p(CommunityMaterial.Icon2.cmd_file_document_multiple);
            if (!d10) {
                i14 = 80;
            }
            i15.q0(p12.b(i14));
            i15.n0(d10);
            i15.z0(String.valueOf(com.cv.lufick.common.helper.c.d().f().f("RECENT_NUMBER", 50)));
            i15.v0(new e5(this));
            SwitchPreference switchPreference3 = (SwitchPreference) i("tag_item_key");
            boolean Y03 = w4.Y0("tag_item_key");
            switchPreference3.q0(k2.p(CommunityMaterial.Icon3.cmd_tag_text_outline));
            if (Y03 && (E7 = switchPreference3.E()) != null && (O7 = SettingsNativeActivity.O(E7.toString())) != null) {
                switchPreference3.C0(O7);
            }
            switchPreference3.u0(new c(Y03, switchPreference, switchPreference2, i15));
            SwitchPreference switchPreference4 = (SwitchPreference) i("tool_shortcut_key");
            boolean Y04 = w4.Y0("tool_shortcut_key");
            switchPreference4.q0(k2.p(CommunityMaterial.Icon3.cmd_tooltip_plus_outline));
            if (Y04 && (E6 = switchPreference4.E()) != null && (O6 = SettingsNativeActivity.O(E6.toString())) != null) {
                switchPreference4.C0(O6);
            }
            switchPreference4.u0(new f5(Y04));
            Preference i16 = i("date_and_time_setting");
            boolean Y05 = w4.Y0("date_and_time_setting");
            i16.q0(k2.p(CommunityMaterial.Icon.cmd_calendar_month));
            if (Y05 && (E5 = i16.E()) != null && (O5 = SettingsNativeActivity.O(E5.toString())) != null) {
                i16.C0(O5);
            }
            i16.v0(new h5(this, Y05));
            SwitchPreference switchPreference5 = (SwitchPreference) i("start_screen");
            switchPreference5.q0(k2.p(CommunityMaterial.Icon2.cmd_home));
            switchPreference5.L0(k0.D());
            switchPreference5.v0(new d(switchPreference5));
            SwitchPreference switchPreference6 = (SwitchPreference) i("camera_option");
            switchPreference6.q0(k2.p(CommunityMaterial.Icon.cmd_camera_outline));
            switchPreference6.L0(k0.m());
            switchPreference6.v0(new i5(switchPreference6));
            SwitchPreference switchPreference7 = (SwitchPreference) i("camera_sound");
            switchPreference7.q0(k2.p(CommunityMaterial.Icon.cmd_cellphone_sound));
            switchPreference7.L0(k0.n());
            switchPreference7.v0(new e(switchPreference7));
            ((SwitchPreference) i(l4.f13517a)).q0(k2.p(CommunityMaterial.Icon.cmd_camera_iris));
            Preference i17 = i("pdf_quality");
            i17.q0(k2.p(CommunityMaterial.Icon3.cmd_quality_high));
            d1(i17);
            i17.v0(new j5(this, i17));
            Preference i18 = i("change_filter");
            i18.q0(k2.p(CommunityMaterial.Icon2.cmd_image_filter_black_white));
            i18.z0(z7.f.b(null).toString());
            i18.v0(new g5(this, i18));
            Preference i19 = i("feedback_via_email");
            i19.q0(k2.p(CommunityMaterial.Icon3.cmd_message_alert));
            boolean Y06 = w4.Y0("feedback_via_email");
            if (Y06 && (E4 = i19.E()) != null && (O4 = SettingsNativeActivity.O(E4.toString())) != null) {
                i19.C0(O4);
            }
            i19.v0(new f(Y06));
            Preference i20 = i("privacy_policy");
            i20.q0(k2.p(CommunityMaterial.Icon3.cmd_security));
            i20.v0(new g());
            Preference i21 = i("send_to_me");
            i21.q0(k2.p(CommunityMaterial.Icon3.cmd_send));
            i21.v0(new r5(this));
            String[] stringArray = getResources().getStringArray(R.array.language_code);
            String[] stringArray2 = getResources().getStringArray(R.array.language_list);
            String j10 = w4.H0(getActivity()).j("SELECTED_LANGUAGE_KEY", null);
            String A0 = A0(j10, stringArray, stringArray2);
            Preference i22 = i("language_settings");
            i22.q0(k2.p(CommunityMaterial.Icon3.cmd_translate));
            i22.z0(A0);
            i22.v0(new a6(this, j10, stringArray));
            SwitchPreference switchPreference8 = (SwitchPreference) i("analytics_setting");
            switchPreference8.L0(com.cv.lufick.common.helper.c.d().f().d("analytics_setting_key", true));
            switchPreference8.q0(k2.p(CommunityMaterial.Icon2.cmd_finance));
            boolean Y07 = w4.Y0("analytics_setting");
            if (Y07 && (E3 = switchPreference8.E()) != null && (O3 = SettingsNativeActivity.O(E3.toString())) != null) {
                switchPreference8.C0(O3);
            }
            switchPreference8.v0(new b6(this, Y07, switchPreference8));
            Preference i23 = i("create_filename");
            i23.q0(k2.p(CommunityMaterial.Icon2.cmd_file_document_edit));
            i23.v0(new h());
            Preference i24 = i("support_development_setting_link_key");
            i24.q0(k2.p(CommunityMaterial.Icon.cmd_cash_100));
            i24.v0(new i());
            Preference i25 = i("cloud_storage");
            i25.q0(k2.p(CommunityMaterial.Icon.cmd_cloud_upload));
            boolean Y08 = w4.Y0("cloud_storage");
            if (Y08 && (E2 = i25.E()) != null && (O2 = SettingsNativeActivity.O(E2.toString())) != null) {
                i25.C0(O2);
            }
            i25.v0(new c6(this, Y08));
            Preference i26 = i("import_export_option");
            CommunityMaterial.Icon3 icon3 = CommunityMaterial.Icon3.cmd_swap_vertical;
            i26.q0(k2.p(icon3));
            boolean Y09 = w4.Y0("import_export_option");
            if (Y09 && (E = i26.E()) != null && (O = SettingsNativeActivity.O(E.toString())) != null) {
                i26.C0(O);
            }
            i26.v0(new r4.d6(this, Y09));
            Preference i27 = i("dlp_backup_internal_option");
            i27.q0(k2.p(icon3));
            i27.v0(new e6(this));
            Preference i28 = i("custom_theme");
            i28.q0(k2.p(CommunityMaterial.Icon3.cmd_palette_swatch));
            i28.v0(new j());
            Preference i29 = i("protect_document");
            i29.q0(k2.p(CommunityMaterial.Icon2.cmd_lock));
            i29.v0(new k());
            Preference i30 = i("document_storage_location");
            i30.q0(k2.p(CommunityMaterial.Icon.cmd_content_save));
            i30.v0(new f6(this));
            SwitchPreference switchPreference9 = (SwitchPreference) i("auto_save_gallery");
            switchPreference9.q0(k2.p(CommunityMaterial.Icon.cmd_content_save_all));
            switchPreference9.L0(w3.j());
            if (w3.j()) {
                switchPreference9.z0(q3.e(R.string.save_the_document_into_gallery_automatically) + " (Storage/Pictures)");
            } else {
                switchPreference9.z0(q3.e(R.string.save_the_document_into_gallery_automatically));
            }
            switchPreference9.u0(new g6(this, switchPreference9));
            SwitchPreference switchPreference10 = (SwitchPreference) i("start_gallery_screen");
            switchPreference10.q0(k2.p(CommunityMaterial.Icon2.cmd_folder_multiple_image));
            switchPreference10.L0(w4.d1());
            switchPreference10.v0(new r4.w4(switchPreference10));
            SwitchPreference switchPreference11 = (SwitchPreference) i("show_breadcrumb");
            switchPreference11.q0(k2.p(CommunityMaterial.Icon.cmd_bread_slice));
            switchPreference11.L0(g5.p2.b());
            switchPreference11.v0(new y4(switchPreference11));
            Preference i31 = i("reset_setting");
            i31.q0(k2.p(CommunityMaterial.Icon.cmd_cursor_default));
            i31.v0(new z4(this));
            try {
                if (!TextUtils.isEmpty(this.f11357k)) {
                    E(this.f11357k);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            if (!l5.c.b()) {
                try {
                    Preference i32 = i("privacy_settings");
                    d6 f10 = d6.f(com.cv.lufick.common.helper.c.d());
                    i32.D0(f10.g());
                    i32.q0(k2.p(CommunityMaterial.Icon3.cmd_security));
                    i32.v0(new a5(this, f10));
                } catch (Exception e11) {
                    o6.a.h(e11);
                }
            }
        }
    }

    public static int N(String str, String[] strArr) {
        int indexOf;
        if (TextUtils.isEmpty(str) || (indexOf = Arrays.asList(strArr).indexOf(str)) < 0) {
            return 0;
        }
        return indexOf;
    }

    public static SpannableString O(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    SpannableString spannableString = new SpannableString(str + "   New ");
                    int length = str.length() + 2;
                    int length2 = str.length() + 7;
                    spannableString.setSpan(new w2(-65536, -1), length, length2, 33);
                    spannableString.setSpan(new StyleSpan(2), length, length2, 33);
                    return spannableString;
                }
                return null;
            } catch (Exception e10) {
                o6.a.h(e10);
                return new SpannableString(str);
            }
        }
        return null;
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public void P(String str) {
        Toolbar toolbar = this.f11355c;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.settings_native_layout);
        getSupportFragmentManager().q().s(R.id.content_setting_frame, new a()).i();
        this.f11354b = this;
        this.f11355c = (Toolbar) findViewById(R.id.toolbar);
        P("");
        setSupportActionBar(this.f11355c);
        P(q3.e(R.string.settings));
        getSupportActionBar().s(true);
        this.f11355c.setNavigationOnClickListener(new u4(this));
        LocalBackupDBSync.c0(true);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
