package com.cv.lufick.common.helper;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.gson.Gson;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: SendToMe.java */
/* loaded from: classes2.dex */
public class i4 {

    /* renamed from: a  reason: collision with root package name */
    u4 f13425a = new u4(com.cv.lufick.common.helper.c.d());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {
        a() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.i {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f13427a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f13428b;

        b(g gVar, Activity activity) {
            this.f13427a = gVar;
            this.f13428b = activity;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.i
        public boolean a(MaterialDialog materialDialog, Integer[] numArr, CharSequence[] charSequenceArr) {
            try {
                int length = charSequenceArr.length;
                String[] strArr = new String[length];
                if (numArr.length > 0) {
                    i4.this.f13425a.l("primary_email_ac", numArr[0].intValue());
                }
                for (int i10 = 0; i10 < charSequenceArr.length; i10++) {
                    strArr[i10] = String.valueOf(charSequenceArr[i10]);
                }
                if (length > 0 && this.f13427a != null && !TextUtils.equals(strArr[0], "")) {
                    materialDialog.dismiss();
                    this.f13427a.a(strArr);
                } else {
                    Toast.makeText(this.f13428b, (int) R.string.select_mail, 1).show();
                }
                return true;
            } catch (Exception e10) {
                Log.e("mytag", "onSelection: Exception occured" + e10);
                o6.a.h(e10);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ r4 f13430a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextInputEditText f13431b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.c f13432c;

        c(r4 r4Var, TextInputEditText textInputEditText, androidx.appcompat.app.c cVar) {
            this.f13430a = r4Var;
            this.f13431b = textInputEditText;
            this.f13432c = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13430a.b(this.f13431b);
            this.f13432c.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public class d implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ChipGroup f13433a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Chip f13434b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f13435c;

        d(ChipGroup chipGroup, Chip chip, boolean z10) {
            this.f13433a = chipGroup;
            this.f13434b = chip;
            this.f13435c = z10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13433a.removeView(this.f13434b);
            try {
                f k10 = i4.k(com.cv.lufick.common.helper.c.d());
                Iterator<String> it2 = k10.f13438a.iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (TextUtils.equals(next, this.f13434b.getText())) {
                        k10.f13438a.remove(next);
                        i4.v(k10);
                        Toast.makeText(com.cv.lufick.common.helper.c.d(), (int) R.string.email_removed, 0).show();
                    }
                }
                i4.u(k10, this.f13433a, this.f13435c);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f13436a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Chip f13437b;

        e(Context context, Chip chip) {
            this.f13436a = context;
            this.f13437b = chip;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i4.t(this.f13436a, this.f13437b);
        }
    }

    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public ArrayList<String> f13438a = new ArrayList<>();

        public void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f13438a.add(str);
            }
        }
    }

    /* compiled from: SendToMe.java */
    /* loaded from: classes2.dex */
    public interface g {
        void a(String[] strArr);
    }

    private static void g(Context context, String str, ChipGroup chipGroup, boolean z10) {
        Chip chip = new Chip(context);
        chip.setText(str);
        chip.setCloseIconEnabled(true);
        chip.setOnCloseIconClickListener(new d(chipGroup, chip, z10));
        chipGroup.addView(chip);
        chip.setOnClickListener(new e(context, chip));
    }

    private static boolean h(f fVar, String str, Context context, ChipGroup chipGroup, boolean z10) {
        try {
            fVar.a(str);
            u4 u4Var = new u4(context);
            String y10 = new Gson().y(fVar, f.class);
            if (!TextUtils.isEmpty(y10)) {
                u4Var.o("SEND_TO_ME_V2", "");
                u4Var.o("SEND_TO_ME_V2", y10);
                u4Var.l("primary_email_ac", fVar.f13438a.size() - 1);
                g(context, str, chipGroup, z10);
                u(fVar, chipGroup, z10);
                return true;
            }
            return false;
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    private static boolean i(Context context, f fVar, TextInputEditText textInputEditText, ChipGroup chipGroup, boolean z10) {
        boolean h10;
        try {
            String valueOf = String.valueOf(textInputEditText.getText());
            if (TextUtils.isEmpty(valueOf)) {
                Toast.makeText(context, (int) R.string.please_enter_email_to_proceed, 1).show();
                return false;
            } else if (n(valueOf)) {
                ArrayList<String> arrayList = fVar.f13438a;
                if (arrayList == null) {
                    h10 = h(fVar, valueOf, context, chipGroup, z10);
                } else if (!arrayList.contains(valueOf)) {
                    h10 = h(fVar, valueOf, context, chipGroup, z10);
                } else {
                    Toast.makeText(context, (int) R.string.email_already_exist, 0).show();
                    return false;
                }
                return h10;
            } else {
                Toast.makeText(context, (int) R.string.enter_valid_mail, 0).show();
                return false;
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public static f k(Context context) {
        f fVar = new f();
        try {
            Gson gson = new Gson();
            String j10 = com.cv.lufick.common.helper.c.d().f().j("SEND_TO_ME_V2", "");
            if (!TextUtils.isEmpty(j10)) {
                Iterator<String> it2 = ((f) gson.o(j10, f.class)).f13438a.iterator();
                while (it2.hasNext()) {
                    fVar.a(it2.next());
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        l(fVar);
        return fVar;
    }

    private static void l(f fVar) {
        try {
            String i10 = com.cv.lufick.common.helper.c.d().f().i("SEND_TO_ME");
            if (TextUtils.isEmpty(i10)) {
                return;
            }
            for (String str : i10.split(SchemaConstants.SEPARATOR_COMMA)) {
                fVar.a(str);
            }
            com.cv.lufick.common.helper.c.d().f().o("SEND_TO_ME", "");
            v(fVar);
        } catch (Exception unused) {
        }
    }

    public static void m(final Context context, boolean z10, final g gVar) {
        f k10 = k(context);
        if (k10.f13438a == null) {
            k10.f13438a = new ArrayList<>();
        }
        View inflate = LayoutInflater.from(context).inflate(R.layout.multiline_edittext, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.info_box);
        final TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.multi_line_edittext);
        TextView textView = (TextView) inflate.findViewById(R.id.multi_line_textfield);
        MaterialCardView materialCardView = (MaterialCardView) inflate.findViewById(R.id.chip_group_layout);
        Button button = (Button) inflate.findViewById(R.id.email_add_btn);
        Button button2 = (Button) inflate.findViewById(R.id.email_cancel_btn);
        ((IconicsImageView) inflate.findViewById(R.id.send_to_me_info_icon)).setIcon(k2.h(CommunityMaterial.Icon2.cmd_information_outline).k(q3.b(R.color.gnt_gray)));
        final ChipGroup chipGroup = (ChipGroup) inflate.findViewById(R.id.chipGroup);
        if (!z10) {
            textView.setText(R.string.info_about_email_list);
            materialCardView.setVisibility(8);
            button.setText(R.string.send);
            final androidx.appcompat.app.c s10 = s(context, inflate, textInputEditText);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.common.helper.e4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i4.p(context, textInputEditText, chipGroup, gVar, s10, view);
                }
            });
            return;
        }
        textView.setText(R.string.info_for_chips);
        button.setText(R.string.add_button_text);
        s(context, inflate, textInputEditText);
        ArrayList<String> arrayList = k10.f13438a;
        if (arrayList != null && arrayList.size() != 0) {
            materialCardView.setVisibility(0);
            if (k10.f13438a.size() > 0) {
                Iterator<String> it2 = k10.f13438a.iterator();
                while (it2.hasNext()) {
                    g(context, it2.next(), chipGroup, z10);
                }
            }
        } else {
            materialCardView.setVisibility(8);
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.common.helper.f4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                i4.q(context, textInputEditText, chipGroup, view);
            }
        });
    }

    public static boolean n(String str) {
        if (!TextUtils.isEmpty(str) && Patterns.EMAIL_ADDRESS.matcher(str).matches()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Activity activity, MaterialDialog materialDialog, DialogAction dialogAction) {
        materialDialog.dismiss();
        m(activity, true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p(Context context, TextInputEditText textInputEditText, ChipGroup chipGroup, g gVar, androidx.appcompat.app.c cVar, View view) {
        if (i(context, k(context), textInputEditText, chipGroup, false) && gVar != null) {
            String valueOf = String.valueOf(textInputEditText.getText());
            String[] strArr = {valueOf};
            if (!TextUtils.equals(valueOf, "")) {
                gVar.a(strArr);
                cVar.dismiss();
                return;
            }
            Toast.makeText(context, (int) R.string.please_enter_email, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(Context context, TextInputEditText textInputEditText, ChipGroup chipGroup, View view) {
        if (i(context, k(context), textInputEditText, chipGroup, true)) {
            textInputEditText.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(EditText editText, Chip chip, r4 r4Var, Context context, DialogInterface dialogInterface, int i10) {
        int i11 = 0;
        if (!TextUtils.isEmpty(editText.getText())) {
            if (n(String.valueOf(editText.getText()))) {
                f k10 = k(com.cv.lufick.common.helper.c.d());
                Iterator<String> it2 = k10.f13438a.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (TextUtils.equals(it2.next(), String.valueOf(chip.getText()))) {
                        k10.f13438a.set(i11, String.valueOf(editText.getText()));
                        chip.setText(String.valueOf(editText.getText()));
                        break;
                    } else {
                        i11++;
                    }
                }
                v(k10);
                r4Var.b(editText);
                return;
            }
            r4Var.b(editText);
            Toast.makeText(com.cv.lufick.common.helper.c.d(), (int) R.string.enter_valid_mail, 0).show();
            return;
        }
        r4Var.b(editText);
        Toast.makeText(context, (int) R.string.please_enter_email_to_proceed, 0).show();
    }

    private static androidx.appcompat.app.c s(Context context, View view, TextInputEditText textInputEditText) {
        bb.b bVar = new bb.b(context, R.style.RoundShapeAppearance);
        bVar.v(view);
        bVar.d(false);
        bVar.t(R.string.send_to_email);
        androidx.appcompat.app.c w10 = bVar.w();
        r4 r4Var = new r4();
        r4Var.e(textInputEditText);
        ((Button) view.findViewById(R.id.email_cancel_btn)).setOnClickListener(new c(r4Var, textInputEditText, w10));
        return w10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void t(final Context context, final Chip chip) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.input_dialog, (ViewGroup) null);
        final EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        editText.setHint(R.string.enter_correct_mail);
        editText.setText(chip.getText());
        final r4 r4Var = new r4();
        new bb.b(context).t(R.string.edit_mail).d(true).v(inflate).p(R.string.f11025ok, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.common.helper.g4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                i4.r(editText, chip, r4Var, context, dialogInterface, i10);
            }
        }).w();
        r4Var.e(editText);
    }

    public static void u(f fVar, ChipGroup chipGroup, boolean z10) {
        MaterialCardView materialCardView = (MaterialCardView) chipGroup.getRootView().findViewById(R.id.chip_group_layout);
        if (fVar.f13438a.size() != 0 && fVar.f13438a != null && z10) {
            materialCardView.setVisibility(0);
        } else {
            materialCardView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void v(f fVar) {
        try {
            new u4(com.cv.lufick.common.helper.c.d()).o("SEND_TO_ME_V2", new Gson().y(fVar, f.class));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void j(final Activity activity, g gVar) {
        f k10 = k(activity);
        ArrayList<String> arrayList = k10.f13438a;
        if (arrayList != null && arrayList.size() != 0) {
            w4.Y(activity, q3.e(R.string.send_me), q3.e(R.string.info_about_email_list)).y(k10.f13438a).f(false).c(false).B(new Integer[]{Integer.valueOf(this.f13425a.f("primary_email_ac", 0))}, new b(gVar, activity)).E(R.string.cancel).I(new a()).L(R.string.send).G(R.string.settings).J(new MaterialDialog.k() { // from class: com.cv.lufick.common.helper.h4
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    i4.o(activity, materialDialog, dialogAction);
                }
            }).P();
            return;
        }
        m(activity, false, gVar);
    }
}
