package com.cv.docscanner.activity;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.SwitchPreference;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.views.InflateFolderNamePreview;
import com.cv.lufick.common.enums.DateFormatEnum;
import com.cv.lufick.common.enums.TimeFormatEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.p3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class RenameSettings extends com.cv.lufick.common.activity.b {

    /* renamed from: a  reason: collision with root package name */
    Context f11324a;

    /* renamed from: b  reason: collision with root package name */
    Toolbar f11325b;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RenameSettings.this.finish();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends androidx.preference.h {

        /* renamed from: j  reason: collision with root package name */
        EditText f11327j;

        /* renamed from: k  reason: collision with root package name */
        r4 f11328k;

        /* renamed from: l  reason: collision with root package name */
        View f11329l;

        /* loaded from: classes.dex */
        class a implements Preference.e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Preference f11330a;

            /* renamed from: com.cv.docscanner.activity.RenameSettings$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0267a implements MaterialDialog.k {
                C0267a() {
                }

                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    b.this.Q();
                    materialDialog.dismiss();
                }
            }

            /* renamed from: com.cv.docscanner.activity.RenameSettings$b$a$b  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0268b implements MaterialDialog.k {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Preference f11333a;

                C0268b(Preference preference) {
                    this.f11333a = preference;
                }

                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    b.this.Q();
                    com.cv.lufick.common.helper.c.d().f().o("PREFIX_FOLDER_NAME", "");
                    this.f11333a.z0("");
                    a.this.f11330a.z0("");
                    b.this.R();
                }
            }

            /* loaded from: classes.dex */
            class c implements MaterialDialog.k {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Preference f11335a;

                c(Preference preference) {
                    this.f11335a = preference;
                }

                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    try {
                        b.this.Q();
                        if (!TextUtils.isEmpty(b.this.f11327j.getText())) {
                            String valueOf = String.valueOf(b.this.f11327j.getText());
                            com.cv.lufick.common.helper.c.d().f().o("PREFIX_FOLDER_NAME", valueOf);
                            this.f11335a.z0(valueOf);
                            b.this.R();
                        }
                    } catch (NumberFormatException unused) {
                        Toast.makeText(b.this.getActivity(), q3.e(R.string.invalid_value), 1).show();
                    } catch (Exception unused2) {
                        Toast.makeText(b.this.getActivity(), q3.e(R.string.unable_to_process_request), 1).show();
                    }
                }
            }

            a(Preference preference) {
                this.f11330a = preference;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                b.this.S(p3.g());
                new MaterialDialog.e(b.this.getActivity()).S(R.string.prefix_name).o(b.this.f11329l, false).f(false).E(R.string.action_clear).L(R.string.f11025ok).K(new c(preference)).I(new C0268b(preference)).G(R.string.close).J(new C0267a()).P();
                b bVar = b.this;
                bVar.f11328k.e(bVar.f11327j);
                return false;
            }
        }

        /* renamed from: com.cv.docscanner.activity.RenameSettings$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0269b implements Preference.e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SwitchPreference f11337a;

            C0269b(SwitchPreference switchPreference) {
                this.f11337a = switchPreference;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                com.cv.lufick.common.helper.c.d().f().k("CURRENT_DATE", this.f11337a.K0());
                b.this.R();
                return false;
            }
        }

        /* loaded from: classes.dex */
        class c implements Preference.e {
            c() {
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                b bVar = b.this;
                bVar.T(bVar.getActivity());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class d implements Preference.e {
            d() {
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                b bVar = b.this;
                bVar.U(bVar.getActivity());
                return false;
            }
        }

        /* loaded from: classes.dex */
        class e implements Preference.e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SwitchPreference f11341a;

            e(SwitchPreference switchPreference) {
                this.f11341a = switchPreference;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                com.cv.lufick.common.helper.c.d().f().k("CURRENT_TIME", this.f11341a.K0());
                b.this.R();
                return false;
            }
        }

        /* loaded from: classes.dex */
        class f implements Preference.e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Preference f11343a;

            /* loaded from: classes.dex */
            class a implements MaterialDialog.k {
                a() {
                }

                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    b.this.Q();
                    materialDialog.dismiss();
                }
            }

            /* renamed from: com.cv.docscanner.activity.RenameSettings$b$f$b  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0270b implements MaterialDialog.k {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Preference f11346a;

                C0270b(Preference preference) {
                    this.f11346a = preference;
                }

                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    b.this.Q();
                    com.cv.lufick.common.helper.c.d().f().o("POSTFIX_FOLDER_NAME", "");
                    this.f11346a.z0("");
                    f.this.f11343a.z0("");
                    b.this.R();
                }
            }

            /* loaded from: classes.dex */
            class c implements MaterialDialog.k {
                c() {
                }

                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    try {
                        b.this.Q();
                        if (!TextUtils.isEmpty(b.this.f11327j.getText())) {
                            String valueOf = String.valueOf(b.this.f11327j.getText());
                            com.cv.lufick.common.helper.c.d().f().o("POSTFIX_FOLDER_NAME", valueOf);
                            f.this.f11343a.z0(valueOf);
                            b.this.R();
                        }
                    } catch (NumberFormatException unused) {
                        Toast.makeText(b.this.getActivity(), q3.e(R.string.invalid_value), 1).show();
                    } catch (Exception unused2) {
                        Toast.makeText(b.this.getActivity(), q3.e(R.string.unable_to_process_request), 1).show();
                    }
                }
            }

            f(Preference preference) {
                this.f11343a = preference;
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                b.this.S(p3.f());
                new MaterialDialog.e(b.this.getActivity()).S(R.string.postfix_name).o(b.this.f11329l, false).L(R.string.f11025ok).K(new c()).E(R.string.action_clear).I(new C0270b(preference)).G(R.string.close).J(new a()).P();
                b.this.Q();
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class g implements MaterialDialog.j {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List f11349a;

            g(List list) {
                this.f11349a = list;
            }

            @Override // com.afollestad.materialdialogs.MaterialDialog.j
            public boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
                com.cv.lufick.common.helper.c.d().f().o("CURRENT_TIME_FORMAT", ((TimeFormatEnum) this.f11349a.get(i10)).name());
                b bVar = b.this;
                bVar.startActivity(bVar.getActivity().getIntent());
                b.this.getActivity().finish();
                b.this.getActivity().overridePendingTransition(0, 0);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class h implements MaterialDialog.j {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List f11351a;

            h(List list) {
                this.f11351a = list;
            }

            @Override // com.afollestad.materialdialogs.MaterialDialog.j
            public boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
                com.cv.lufick.common.helper.c.d().f().o("CURRENT_DATE_FORMAT", ((DateFormatEnum) this.f11351a.get(i10)).name());
                b bVar = b.this;
                bVar.startActivity(bVar.getActivity().getIntent());
                b.this.getActivity().finish();
                b.this.getActivity().overridePendingTransition(0, 0);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void Q() {
            EditText editText;
            try {
                r4 r4Var = this.f11328k;
                if (r4Var != null && (editText = this.f11327j) != null) {
                    r4Var.b(editText);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void R() {
            InflateFolderNamePreview inflateFolderNamePreview = (InflateFolderNamePreview) i("preview_folder_name");
            String e10 = p3.e();
            if (!e10.equals("")) {
                inflateFolderNamePreview.S0(e10);
            } else {
                inflateFolderNamePreview.S0(q3.e(R.string.doc_scanner));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void S(String str) {
            if (this.f11329l == null) {
                View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.inflate_simple_input_dialog, (ViewGroup) null);
                this.f11329l = inflate;
                EditText editText = (EditText) inflate.findViewById(R.id.simple_edittext);
                this.f11327j = editText;
                editText.setInputType(1);
            }
            if (!TextUtils.isEmpty(str)) {
                this.f11327j.setText("");
                this.f11327j.setText(str);
            } else {
                this.f11327j.setText("");
            }
            if (this.f11328k == null) {
                this.f11328k = new r4();
            }
            this.f11328k.d(this.f11327j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void T(Context context) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(DateFormatEnum.SHORT);
            arrayList.add(DateFormatEnum.MEDIUM);
            arrayList.add(DateFormatEnum.LONG);
            arrayList.add(DateFormatEnum.DD_MM_YYYY);
            arrayList.add(DateFormatEnum.YYYY_MM_DD);
            arrayList.add(DateFormatEnum.MM_DD_YYYY);
            new MaterialDialog.e(context).S(R.string.date_format).y(arrayList).C(p3.d(getActivity()), new h(arrayList)).L(R.string.select).P();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void U(Context context) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(TimeFormatEnum.DEFAULT);
            arrayList.add(TimeFormatEnum.HH_MM_SS);
            arrayList.add(TimeFormatEnum.MM_HH_SS);
            new MaterialDialog.e(context).S(R.string.time_format).y(arrayList).C(p3.k(getActivity()), new g(arrayList)).L(R.string.select).P();
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            q(R.xml.file_rename_preferences);
            R();
            Preference i10 = i("prefix_name");
            CommunityMaterial.Icon icon = CommunityMaterial.Icon.cmd_alpha_p_box;
            i10.q0(k2.p(icon));
            i10.z0(p3.g());
            i10.v0(new a(i10));
            SwitchPreference switchPreference = (SwitchPreference) i("current_date");
            switchPreference.q0(k2.p(CommunityMaterial.Icon.cmd_calendar));
            switchPreference.L0(p3.l());
            switchPreference.v0(new C0269b(switchPreference));
            Preference i11 = i("date_format");
            i11.q0(k2.p(CommunityMaterial.Icon.cmd_calendar_edit));
            if (!TextUtils.isEmpty(p3.h())) {
                i11.z0(p3.h());
            }
            i11.v0(new c());
            Preference i12 = i("time_format");
            i12.q0(k2.p(CommunityMaterial.Icon.cmd_camera_timer));
            if (!TextUtils.isEmpty(p3.i())) {
                i12.z0(p3.i());
            }
            i12.v0(new d());
            SwitchPreference switchPreference2 = (SwitchPreference) i("current_time");
            switchPreference2.q0(k2.p(CommunityMaterial.Icon.cmd_clock));
            switchPreference2.L0(p3.m());
            switchPreference2.v0(new e(switchPreference2));
            Preference i13 = i("postfix_name");
            i13.q0(k2.p(icon));
            i13.z0(p3.f());
            i13.v0(new f(i13));
        }
    }

    public void M(String str) {
        Toolbar toolbar = this.f11325b;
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
        setContentView(R.layout.activity_file_name_provider);
        getSupportFragmentManager().q().s(R.id.content_rename_setting_frame, new b()).i();
        this.f11324a = this;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f11325b = toolbar;
        setSupportActionBar(toolbar);
        M(q3.e(R.string.rename_setting));
        getSupportActionBar().s(true);
        this.f11325b.setNavigationOnClickListener(new a());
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
