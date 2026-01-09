package com.cv.lufick.common.activity;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;
import androidx.preference.Preference;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.android.billingclient.api.Purchase;
import com.cv.docscanner.R;
import com.cv.lufick.common.activity.InternalSettingsActivity;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.b1;
import com.cv.lufick.common.misc.k0;
import com.cv.lufick.common.misc.r0;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.messaging.FirebaseMessaging;
import com.lufick.globalappsmodule.exception.GlobalException;
import java.util.concurrent.Callable;
import wf.b0;
/* loaded from: classes2.dex */
public class InternalSettingsActivity extends com.lufick.globalappsmodule.theme.a {

    /* renamed from: a  reason: collision with root package name */
    wf.m f13198a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements yf.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f13200a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.common.activity.c f13201b;

        b(String str, com.cv.lufick.common.activity.c cVar) {
            this.f13200a = str;
            this.f13201b = cVar;
        }

        @Override // yf.d
        public void onError(Exception exc) {
            InternalSettingsActivity internalSettingsActivity = InternalSettingsActivity.this;
            b0.u(internalSettingsActivity, "Error in consume \n\n SKU:" + this.f13200a + "\n\n\n" + exc.getMessage());
            com.cv.lufick.common.activity.c cVar = this.f13201b;
            if (cVar != null) {
                cVar.a();
            }
        }

        @Override // yf.d
        public void onSuccess() {
            InternalSettingsActivity internalSettingsActivity = InternalSettingsActivity.this;
            b0.u(internalSettingsActivity, "Successfully Consumed \n\n SKU:" + this.f13200a);
            com.cv.lufick.common.activity.c cVar = this.f13201b;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends androidx.preference.h {

        /* loaded from: classes2.dex */
        class a implements Preference.d {
            a() {
            }

            @Override // androidx.preference.Preference.d
            public boolean a(Preference preference, Object obj) {
                w4.z1(c.this.c0(), "Changes any settings from cloud sync to apply changes.");
                return true;
            }
        }

        /* loaded from: classes2.dex */
        class b implements Preference.e {
            b() {
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                c.this.getActivity().startActivity(new Intent(c.this.getActivity(), com.cv.lufick.common.helper.c.f13331h));
                return false;
            }
        }

        /* renamed from: com.cv.lufick.common.activity.InternalSettingsActivity$c$c  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class C0282c implements Preference.e {
            C0282c() {
            }

            @Override // androidx.preference.Preference.e
            public boolean a(Preference preference) {
                c.this.getActivity().startActivity(new Intent(c.this.getActivity(), com.cv.lufick.common.helper.c.f13333j));
                return false;
            }
        }

        /* loaded from: classes2.dex */
        class d implements Preference.d {
            d() {
            }

            @Override // androidx.preference.Preference.d
            public boolean a(Preference preference, Object obj) {
                to.c.d().p(new k0());
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class e implements MaterialDialog.j {
            e() {
            }

            @Override // com.afollestad.materialdialogs.MaterialDialog.j
            public boolean a(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class f implements OnCompleteListener<String> {
            f() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(String str, MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
                try {
                    ((ClipboardManager) c.this.getActivity().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("TextScanner", str));
                    Toast.makeText(c.this.getActivity(), q3.e(R.string.text_copied_to_clipboard), 1).show();
                } catch (Exception e10) {
                    o6.a.h(e10);
                }
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<String> task) {
                final String result = task.getResult();
                new MaterialDialog.e(c.this.getActivity()).m(result).f(true).M(q3.e(R.string.copy)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.t
                    @Override // com.afollestad.materialdialogs.MaterialDialog.k
                    public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                        InternalSettingsActivity.c.f.this.b(result, materialDialog, dialogAction);
                    }
                }).P();
            }
        }

        private void b0(final Activity activity, final int i10, final int i11, final int i12, final String str) {
            if (i10 <= 0) {
                v0(activity);
                return;
            }
            String str2 = "Total " + i10 + " folders ";
            if (!TextUtils.equals(str, "TXT") && i11 > 0 && i12 > 0) {
                str2 = str2 + (i11 * i10) + " documents and " + (i12 * i11 * i10) + " pages ";
            } else if (TextUtils.equals(str, "TXT") && i11 > 0) {
                str2 = str2 + (i11 * i10) + " documents ";
            }
            x0(activity, str2 + "will be created. Do you want to continue?", new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.g
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    InternalSettingsActivity.c.f0(activity, str, i10, i11, i12, materialDialog, dialogAction);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object d0(String str, int i10, int i11, int i12) {
            if (TextUtils.equals(str, "IMG")) {
                w4.y(i10, i11, i12);
                return null;
            }
            w4.x(i10, i11, i12, str);
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object e0(k3 k3Var, Activity activity, m2.e eVar) {
            String str;
            k3Var.e();
            if (eVar.m()) {
                str = o6.a.h(eVar.i());
            } else {
                str = "Data created successfully";
            }
            Toast.makeText(activity, str, 1).show();
            to.c.d().p(new r0().a());
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f0(final Activity activity, final String str, final int i10, final int i11, final int i12, MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
            final k3 j10 = new k3(activity).j();
            m2.e.d(new Callable() { // from class: com.cv.lufick.common.activity.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object d02;
                    d02 = InternalSettingsActivity.c.d0(str, i10, i11, i12);
                    return d02;
                }
            }).g(new m2.d() { // from class: com.cv.lufick.common.activity.i
                @Override // m2.d
                public final Object a(m2.e eVar) {
                    Object e02;
                    e02 = InternalSettingsActivity.c.e0(k3.this, activity, eVar);
                    return e02;
                }
            }, m2.e.f48664k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean g0(Preference preference, Object obj) {
            w4.p1();
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                to.c.d().p(new b1());
                return true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h0() {
            c0().L("com.cv.proversion", null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean i0(Preference preference) {
            c0().L("com.cv.large_amount", new com.cv.lufick.common.activity.c() { // from class: com.cv.lufick.common.activity.q
                @Override // com.cv.lufick.common.activity.c
                public final void a() {
                    InternalSettingsActivity.c.this.h0();
                }
            });
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean j0(Preference preference) {
            c0().L("com.cv.docscanner.premium_theme", null);
            return false;
        }

        /*  JADX ERROR: IndexOutOfBoundsException in pass: MarkMethodsForInline
            java.lang.IndexOutOfBoundsException: Index: 0
            	at java.base/java.util.Collections$EmptyList.get(Collections.java:4587)
            	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:104)
            	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:117)
            	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
            	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
            	at jadx.core.dex.visitors.MarkMethodsForInline.visit(MarkMethodsForInline.java:37)
            */
        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean k0(androidx.preference.Preference r0) {
            /*
                com.cv.lufick.common.helper.e0.V()
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.activity.InternalSettingsActivity.c.k0(androidx.preference.Preference):boolean");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean l0(Preference preference) {
            w0();
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean m0(Preference preference) {
            t0(getActivity(), "IMG");
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean n0(Preference preference) {
            u0(getActivity());
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o0(EditText editText, Activity activity, String str, r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
            String obj = editText.getText().toString();
            if (!TextUtils.isEmpty(obj) && obj.contains("_")) {
                try {
                    String[] split = obj.split("_");
                    if (!TextUtils.equals(str, "TXT") && split.length >= 3) {
                        b0(activity, Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), str);
                    } else if (TextUtils.equals(str, "TXT") && split.length >= 2) {
                        b0(activity, Integer.parseInt(split[0]), Integer.parseInt(split[1]), 0, str);
                    } else {
                        v0(activity);
                        return;
                    }
                    r4Var.b(editText);
                    materialDialog.dismiss();
                    return;
                } catch (Throwable unused) {
                    v0(activity);
                    return;
                }
            }
            v0(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void p0(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
            r4Var.b(editText);
            materialDialog.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q0(String[] strArr, Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
            try {
                int n10 = materialDialog.n();
                if (w4.T0(strArr, n10)) {
                    t0(activity, strArr[n10]);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        private void t0(final Activity activity, final String str) {
            View inflate = activity.getLayoutInflater().inflate(R.layout.password_input_layout, (ViewGroup) null);
            ((TextInputLayout) inflate.findViewById(R.id.text_input_layout)).setHint("Enter Folder_Document_Page Count");
            final EditText editText = (EditText) inflate.findViewById(R.id.password_edittext);
            editText.setInputType(1);
            editText.requestFocus();
            final r4 r4Var = new r4();
            new MaterialDialog.e(activity).S(R.string.files_count).o(inflate, false).g(false).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.r
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    InternalSettingsActivity.c.this.o0(editText, activity, str, r4Var, materialDialog, dialogAction);
                }
            }).E(R.string.cancel).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.s
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    InternalSettingsActivity.c.p0(r4.this, editText, materialDialog, dialogAction);
                }
            }).P();
            r4Var.e(editText);
        }

        private void u0(final Activity activity) {
            final String[] strArr = {"PDF", "TXT"};
            new MaterialDialog.e(activity).S(R.string.doc).z(strArr).C(0, new e()).L(R.string.multi_select).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.e
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    InternalSettingsActivity.c.this.q0(strArr, activity, materialDialog, dialogAction);
                }
            }).E(R.string.close).P();
        }

        private void v0(Activity activity) {
            x0(activity, "Please enter count in this format (folder_Document_Page:2_3_5)", new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.f
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    materialDialog.dismiss();
                }
            });
        }

        private void w0() {
            FirebaseMessaging.m().p().addOnCompleteListener(new f());
        }

        private void x0(Activity activity, String str, MaterialDialog.k kVar) {
            new MaterialDialog.e(activity).m(str).f(true).L(R.string.continu).K(kVar).E(R.string.cancel).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.activity.j
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    materialDialog.dismiss();
                }
            }).P();
        }

        public InternalSettingsActivity c0() {
            return (InternalSettingsActivity) getActivity();
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            J(R.xml.root_preferences, str);
            i("PRE_ACC_KEY").u0(new Preference.d() { // from class: com.cv.lufick.common.activity.d
                @Override // androidx.preference.Preference.d
                public final boolean a(Preference preference, Object obj) {
                    boolean g02;
                    g02 = InternalSettingsActivity.c.g0(preference, obj);
                    return g02;
                }
            });
            i("DEBUG_SYNC_INTERVAL_TIME").u0(new a());
            i("START_PREM_ACTIVITY").v0(new b());
            i("START_SUPPORT_DEVELOPMENT_ACTIVITY").v0(new C0282c());
            i("CONSUME_MAIN_PURCHASE").v0(new Preference.e() { // from class: com.cv.lufick.common.activity.k
                @Override // androidx.preference.Preference.e
                public final boolean a(Preference preference) {
                    boolean i02;
                    i02 = InternalSettingsActivity.c.this.i0(preference);
                    return i02;
                }
            });
            i("CONSUME_THEME_PURCHASE").v0(new Preference.e() { // from class: com.cv.lufick.common.activity.l
                @Override // androidx.preference.Preference.e
                public final boolean a(Preference preference) {
                    boolean j02;
                    j02 = InternalSettingsActivity.c.this.j0(preference);
                    return j02;
                }
            });
            i("SEND_CRASHLITICS_CRASH").v0(new Preference.e() { // from class: com.cv.lufick.common.activity.m
                @Override // androidx.preference.Preference.e
                public final boolean a(Preference preference) {
                    return InternalSettingsActivity.c.k0(preference);
                }
            });
            i("START_FIREBASE_NOTIFICATION_KEY_DIALOG").v0(new Preference.e() { // from class: com.cv.lufick.common.activity.n
                @Override // androidx.preference.Preference.e
                public final boolean a(Preference preference) {
                    boolean l02;
                    l02 = InternalSettingsActivity.c.this.l0(preference);
                    return l02;
                }
            });
            i("CREATE_IMAGE_DOCUMENTS_WITH_FOLDERS").v0(new Preference.e() { // from class: com.cv.lufick.common.activity.o
                @Override // androidx.preference.Preference.e
                public final boolean a(Preference preference) {
                    boolean m02;
                    m02 = InternalSettingsActivity.c.this.m0(preference);
                    return m02;
                }
            });
            i("CREATE_DOCUMENTS_WITH_FOLDERS").v0(new Preference.e() { // from class: com.cv.lufick.common.activity.p
                @Override // androidx.preference.Preference.e
                public final boolean a(Preference preference) {
                    boolean n02;
                    n02 = InternalSettingsActivity.c.this.n0(preference);
                    return n02;
                }
            });
            i("SHOW_INTERNAL_SETTINGS_IN_DRAWER_MENU").u0(new d());
        }
    }

    public void L(String str, com.cv.lufick.common.activity.c cVar) {
        this.f13198a.t(str, new b(str, cVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.settings_activity);
        getSupportFragmentManager().q().s(R.id.settings, new c()).i();
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(true);
        }
        this.f13198a = new wf.m(this, new a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        wf.m mVar = this.f13198a;
        if (mVar != null) {
            mVar.v();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    /* loaded from: classes2.dex */
    class a implements yf.i {
        a() {
        }

        @Override // yf.i
        public void a(Purchase purchase) {
            if (purchase == null) {
                return;
            }
            b0.v(InternalSettingsActivity.this, "Processed Successfully", "Thank you for purchasing the premium service. Your account has been activated.");
        }

        @Override // yf.i
        public void b(GlobalException globalException) {
            b0.t(InternalSettingsActivity.this, globalException);
        }

        @Override // yf.i
        public void c(com.android.billingclient.api.f fVar, GlobalException globalException) {
        }
    }
}
