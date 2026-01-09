package com.cv.lufick.common.helper;

import android.app.Activity;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: BucketRenameHelper.java */
/* loaded from: classes2.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f13670a;

    /* renamed from: b  reason: collision with root package name */
    private final z0 f13671b;

    /* renamed from: c  reason: collision with root package name */
    private final long f13672c;

    /* renamed from: e  reason: collision with root package name */
    private String f13674e;

    /* renamed from: d  reason: collision with root package name */
    private String f13673d = null;

    /* renamed from: f  reason: collision with root package name */
    private boolean f13675f = false;

    /* renamed from: g  reason: collision with root package name */
    private boolean f13676g = false;

    /* renamed from: h  reason: collision with root package name */
    private final ug.a<com.cv.lufick.common.model.h> f13677h = new ug.a<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BucketRenameHelper.java */
    /* loaded from: classes2.dex */
    public class a implements o3 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f13678a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f13679b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ MaterialDialog f13680c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ r4 f13681d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ EditText f13682e;

        a(String str, String str2, MaterialDialog materialDialog, r4 r4Var, EditText editText) {
            this.f13678a = str;
            this.f13679b = str2;
            this.f13680c = materialDialog;
            this.f13681d = r4Var;
            this.f13682e = editText;
        }

        @Override // com.cv.lufick.common.helper.o3
        public void a() {
            this.f13681d.e(this.f13682e);
        }

        @Override // com.cv.lufick.common.helper.o3
        public void b() {
            z zVar = z.this;
            zVar.o(zVar.f13670a, z.this.f13672c, this.f13678a, z.this.f13671b, this.f13679b);
            this.f13680c.dismiss();
        }
    }

    public z(Activity activity, long j10, z0 z0Var) {
        this.f13670a = activity;
        this.f13672c = j10;
        this.f13671b = z0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(EditText editText, r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        s(materialDialog, editText, r4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(o3 o3Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        o3Var.a();
    }

    private void G(RecyclerView recyclerView, final r4 r4Var, final EditText editText) {
        this.f13677h.z0(true);
        this.f13677h.y0(true);
        this.f13677h.m0(false);
        this.f13677h.p0(false);
        for (Integer num : q()) {
            this.f13677h.D0(new com.cv.lufick.common.model.h(num.intValue()));
        }
        this.f13677h.I0().get(0).withSetSelected(true);
        this.f13677h.D0(new com.cv.lufick.common.model.h(com.lufick.globalappsmodule.theme.b.f30219c).i(true));
        this.f13677h.q0(new xg.h() { // from class: com.cv.lufick.common.helper.v
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean z10;
                z10 = z.this.z(r4Var, editText, view, cVar, (com.cv.lufick.common.model.h) lVar, i10);
                return z10;
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13670a, 0, false));
        recyclerView.setAdapter(this.f13677h);
    }

    public static void I(Activity activity, String str, final o3 o3Var) {
        String e10 = q3.e(R.string.name_already_exit_do_you_still_want_to_continue);
        if (TextUtils.isEmpty(str)) {
            str = e10;
        }
        new MaterialDialog.e(activity).T(q3.e(R.string.information)).m(str).f(false).M(q3.e(R.string.yes)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.s
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                o3.this.b();
            }
        }).F(q3.e(R.string.f11023no)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.t
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                z.D(o3.this, materialDialog, dialogAction);
            }
        }).P();
    }

    public static void n(EditText editText) {
        if (editText == null) {
            return;
        }
        try {
            final String[] x02 = w4.x0();
            editText.setFilters(new InputFilter[]{new InputFilter() { // from class: com.cv.lufick.common.helper.u
                @Override // android.text.InputFilter
                public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
                    CharSequence v10;
                    v10 = z.v(x02, charSequence, i10, i11, spanned, i12, i13);
                    return v10;
                }
            }});
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final Activity activity, final long j10, final String str, final z0 z0Var, final String str2) {
        final MaterialDialog B1 = w4.B1(activity);
        m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.w
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String w10;
                w10 = z.this.w(str, j10);
                return w10;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.common.helper.x
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object x10;
                x10 = z.x(MaterialDialog.this, activity, z0Var, str2, eVar);
                return x10;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public String w(String str, long j10) {
        int i10 = 0;
        String str2 = str;
        while (CVDatabaseHandler.c2().G1(str2, j10) != null) {
            i10++;
            str2 = str + "(" + i10 + ")";
        }
        return str2;
    }

    public static List<Integer> q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(com.lufick.globalappsmodule.theme.b.f30218b));
        arrayList.add(Integer.valueOf(q3.b(R.color.pink_900)));
        arrayList.add(Integer.valueOf(q3.b(R.color.teal_A700)));
        arrayList.add(Integer.valueOf(q3.b(R.color.cyan_700)));
        arrayList.add(Integer.valueOf(q3.b(R.color.green_400)));
        arrayList.add(Integer.valueOf(q3.b(R.color.light_blue_900)));
        arrayList.add(Integer.valueOf(q3.b(R.color.teal_800)));
        arrayList.add(Integer.valueOf(q3.b(R.color.yellow_900)));
        return arrayList;
    }

    private String r() {
        int d10 = com.lufick.globalappsmodule.theme.b.d();
        yg.a aVar = (yg.a) this.f13677h.A(yg.a.class);
        if (aVar != null && !aVar.v().isEmpty()) {
            com.cv.lufick.common.model.h hVar = (com.cv.lufick.common.model.h) new ArrayList(aVar.v()).get(0);
            if (this.f13677h.J0(hVar) == 0) {
                return null;
            }
            d10 = hVar.f13867a;
        }
        return String.valueOf(d10);
    }

    private void s(MaterialDialog materialDialog, EditText editText, r4 r4Var) {
        String str;
        if (TextUtils.isEmpty(editText.getText().toString().trim())) {
            Toast.makeText(this.f13670a, (int) R.string.folder_name_empty_error, 0).show();
            return;
        }
        String y02 = w4.y0(String.valueOf(editText.getText()));
        r4Var.b(editText);
        if (this.f13675f && !TextUtils.isEmpty(this.f13673d) && TextUtils.equals(y02, this.f13673d)) {
            materialDialog.dismiss();
            return;
        }
        String r10 = r();
        com.cv.lufick.common.model.e G1 = CVDatabaseHandler.c2().G1(y02, this.f13672c);
        if (G1 != null && G1.i() > 0) {
            if (G1.l() == 1) {
                str = q3.e(R.string.file_folder_with_same_name_already_exist_in_trash_are_rou_sure_want_to_continue);
            } else {
                str = "";
            }
            I(this.f13670a, str, new a(y02, r10, materialDialog, r4Var, editText));
            return;
        }
        this.f13671b.a(y02, String.valueOf(r10));
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CharSequence v(String[] strArr, CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        for (String str : strArr) {
            if (charSequence != null) {
                if (str.contains("" + ((Object) charSequence))) {
                    return "";
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object x(MaterialDialog materialDialog, Activity activity, z0 z0Var, String str, m2.e eVar) {
        w4.k(materialDialog);
        if (eVar.m()) {
            Toast.makeText(activity, o6.a.h(eVar.i()), 0).show();
            return null;
        } else if (eVar.l()) {
            String str2 = (String) eVar.j();
            if (z0Var != null) {
                z0Var.a(str2, str);
                return null;
            }
            return null;
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(com.cv.lufick.common.model.h hVar, int i10, int i11) {
        hVar.h(i11);
        this.f13677h.U(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean z(r4 r4Var, EditText editText, View view, sg.c cVar, final com.cv.lufick.common.model.h hVar, final int i10) {
        androidx.fragment.app.w wVar;
        if (hVar.f13868b) {
            try {
                r4Var.b(editText);
                Activity activity = this.f13670a;
                if (activity instanceof androidx.appcompat.app.d) {
                    wVar = ((androidx.appcompat.app.d) activity).getSupportFragmentManager();
                } else {
                    wVar = null;
                }
                v2.b(hVar.f(), wVar, new v2.b() { // from class: com.cv.lufick.common.helper.y
                    @Override // com.cv.lufick.common.helper.v2.b
                    public final void a(int i11) {
                        z.this.y(hVar, i10, i11);
                    }
                });
                return true;
            } catch (Exception e10) {
                o6.a.h(e10);
                return true;
            }
        }
        return true;
    }

    public z E(String str) {
        this.f13673d = str;
        return this;
    }

    public z F(String str) {
        this.f13674e = str;
        return this;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|2|(10:7|8|(1:10)(1:24)|11|(1:13)|14|15|16|17|19)|25|8|(0)(0)|11|(0)|14|15|16|17|19) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        o6.a.h(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: Exception -> 0x00bb, TryCatch #1 {Exception -> 0x00bb, blocks: (B:2:0x0000, B:4:0x0041, B:9:0x0049, B:13:0x0052, B:15:0x005d, B:16:0x0062, B:21:0x006f, B:20:0x006c, B:17:0x0067), top: B:28:0x0000, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void H() {
        /*
            r8 = this;
            android.app.Activity r0 = r8.f13670a     // Catch: java.lang.Exception -> Lbb
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)     // Catch: java.lang.Exception -> Lbb
            r1 = 2131558830(0x7f0d01ae, float:1.8742987E38)
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r2)     // Catch: java.lang.Exception -> Lbb
            r1 = 2131362657(0x7f0a0361, float:1.83451E38)
            android.view.View r1 = r0.findViewById(r1)     // Catch: java.lang.Exception -> Lbb
            android.widget.EditText r1 = (android.widget.EditText) r1     // Catch: java.lang.Exception -> Lbb
            r2 = 2131362354(0x7f0a0232, float:1.8344486E38)
            android.view.View r2 = r0.findViewById(r2)     // Catch: java.lang.Exception -> Lbb
            r3 = 2131363429(0x7f0a0665, float:1.8346667E38)
            android.view.View r3 = r0.findViewById(r3)     // Catch: java.lang.Exception -> Lbb
            android.widget.TextView r3 = (android.widget.TextView) r3     // Catch: java.lang.Exception -> Lbb
            r4 = 2131362356(0x7f0a0234, float:1.834449E38)
            android.view.View r4 = r0.findViewById(r4)     // Catch: java.lang.Exception -> Lbb
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4     // Catch: java.lang.Exception -> Lbb
            r5 = 2131953169(0x7f130611, float:1.9542801E38)
            java.lang.String r5 = com.cv.lufick.common.helper.q3.e(r5)     // Catch: java.lang.Exception -> Lbb
            r3.setText(r5)     // Catch: java.lang.Exception -> Lbb
            boolean r5 = r8.f13675f     // Catch: java.lang.Exception -> Lbb
            r6 = 8
            r7 = 0
            if (r5 != 0) goto L48
            boolean r5 = r8.f13676g     // Catch: java.lang.Exception -> Lbb
            if (r5 == 0) goto L46
            goto L48
        L46:
            r5 = r7
            goto L49
        L48:
            r5 = r6
        L49:
            r2.setVisibility(r5)     // Catch: java.lang.Exception -> Lbb
            boolean r2 = r8.f13676g     // Catch: java.lang.Exception -> Lbb
            if (r2 == 0) goto L51
            goto L52
        L51:
            r6 = r7
        L52:
            r3.setVisibility(r6)     // Catch: java.lang.Exception -> Lbb
            java.lang.String r2 = r8.f13673d     // Catch: java.lang.Exception -> Lbb
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> Lbb
            if (r2 != 0) goto L62
            java.lang.String r2 = r8.f13673d     // Catch: java.lang.Exception -> Lbb
            r1.setText(r2)     // Catch: java.lang.Exception -> Lbb
        L62:
            com.cv.lufick.common.helper.r4 r2 = new com.cv.lufick.common.helper.r4     // Catch: java.lang.Exception -> Lbb
            r2.<init>()     // Catch: java.lang.Exception -> Lbb
            r2.d(r1)     // Catch: java.lang.Exception -> L6b
            goto L6f
        L6b:
            r3 = move-exception
            o6.a.h(r3)     // Catch: java.lang.Exception -> Lbb
        L6f:
            r8.G(r4, r2, r1)     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r3 = new com.afollestad.materialdialogs.MaterialDialog$e     // Catch: java.lang.Exception -> Lbb
            android.app.Activity r4 = r8.f13670a     // Catch: java.lang.Exception -> Lbb
            r3.<init>(r4)     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r3.o(r0, r7)     // Catch: java.lang.Exception -> Lbb
            java.lang.String r3 = r8.f13674e     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.T(r3)     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.GravityEnum r3 = com.afollestad.materialdialogs.GravityEnum.CENTER     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.U(r3)     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.f(r7)     // Catch: java.lang.Exception -> Lbb
            r3 = 2131953292(0x7f13068c, float:1.954305E38)
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.L(r3)     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.c(r7)     // Catch: java.lang.Exception -> Lbb
            com.cv.lufick.common.helper.q r3 = new com.cv.lufick.common.helper.q     // Catch: java.lang.Exception -> Lbb
            r3.<init>()     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.K(r3)     // Catch: java.lang.Exception -> Lbb
            r3 = 2131951978(0x7f13016a, float:1.9540386E38)
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.E(r3)     // Catch: java.lang.Exception -> Lbb
            com.cv.lufick.common.helper.r r3 = new com.cv.lufick.common.helper.r     // Catch: java.lang.Exception -> Lbb
            r3.<init>()     // Catch: java.lang.Exception -> Lbb
            com.afollestad.materialdialogs.MaterialDialog$e r0 = r0.I(r3)     // Catch: java.lang.Exception -> Lbb
            r0.P()     // Catch: java.lang.Exception -> Lbb
            r2.e(r1)     // Catch: java.lang.Exception -> Lbb
            n(r1)     // Catch: java.lang.Exception -> Lbb
            goto Lbf
        Lbb:
            r0 = move-exception
            o6.a.h(r0)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.helper.z.H():void");
    }

    public z t(boolean z10) {
        this.f13676g = z10;
        return this;
    }

    public z u(boolean z10) {
        this.f13675f = z10;
        return this;
    }
}
