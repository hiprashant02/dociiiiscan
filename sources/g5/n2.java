package g5;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: BatchPositionMoveHelper.java */
/* loaded from: classes2.dex */
public class n2 {

    /* renamed from: a */
    ImageActivity f43259a;

    /* renamed from: b */
    ug.a<com.mikepenz.fastadapter.items.a> f43260b;

    public n2(ImageActivity imageActivity, ug.a<com.mikepenz.fastadapter.items.a> aVar) {
        this.f43259a = imageActivity;
        this.f43260b = aVar;
    }

    private int g(ArrayList<com.cv.lufick.common.model.p> arrayList, com.cv.lufick.common.model.p pVar) {
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).B() == pVar.B()) {
                return i10;
            }
        }
        return -1;
    }

    public /* synthetic */ Object h(int i10, ArrayList arrayList, boolean z10) {
        boolean z11;
        ArrayList<com.cv.lufick.common.model.p> h02 = ImageActivity.h0(this.f43260b.I0());
        boolean z12 = true;
        int i11 = 0;
        if (i10 < 0) {
            i10 = 0;
            z11 = false;
        } else if (i10 >= h02.size()) {
            i10 = h02.size() - 1;
            z11 = true;
            z12 = false;
        } else {
            z12 = false;
            z11 = false;
        }
        com.cv.lufick.common.model.p pVar = h02.get(i10);
        Iterator<com.cv.lufick.common.model.p> it2 = h02.iterator();
        while (it2.hasNext()) {
            if (g(arrayList, it2.next()) >= 0) {
                it2.remove();
            }
        }
        int g10 = g(h02, pVar);
        if (g10 >= 0) {
            if (!z12) {
                if (z11) {
                    i11 = h02.size();
                } else if (z10) {
                    i11 = g10 + 1;
                } else {
                    i11 = g10;
                }
            }
            h02.addAll(i11, arrayList);
            CVDatabaseHandler.c2().j3(h02);
            CVDatabaseHandler.c2().R0(pVar.z(), "manual_sorting");
            return null;
        }
        throw new DSException("Destination position can not be in selected items.", false);
    }

    public /* synthetic */ Object i(MaterialDialog materialDialog, m2.e eVar) {
        com.cv.lufick.common.helper.w4.k(materialDialog);
        if (eVar.m()) {
            com.cv.lufick.common.helper.w4.z1(this.f43259a, o6.a.h(eVar.i()));
        }
        this.f43259a.B0();
        return null;
    }

    public /* synthetic */ void j(EditText editText, com.cv.lufick.common.helper.r4 r4Var, RadioButton radioButton, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
        o(com.cv.lufick.common.helper.e0.M(String.valueOf(editText.getText())) - 1, this.f43259a.f11182i.b(com.cv.lufick.common.model.p.class, this.f43260b), radioButton.isChecked());
        this.f43259a.f0();
    }

    public static /* synthetic */ void k(com.cv.lufick.common.helper.r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public /* synthetic */ void l(EditText editText, EditText editText2, EditText editText3, RadioButton radioButton, com.cv.lufick.common.helper.r4 r4Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        n(com.cv.lufick.common.helper.e0.M(String.valueOf(editText2.getText())), com.cv.lufick.common.helper.e0.M(String.valueOf(editText3.getText())), com.cv.lufick.common.helper.e0.M(String.valueOf(editText.getText())) - 1, radioButton.isChecked());
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    public static /* synthetic */ void m(com.cv.lufick.common.helper.r4 r4Var, EditText editText, MaterialDialog materialDialog, DialogAction dialogAction) {
        r4Var.b(editText);
        materialDialog.dismiss();
    }

    private void n(int i10, int i11, int i12, boolean z10) {
        int min = Math.min(i10, i11);
        int max = Math.max(min, i11);
        ArrayList<com.cv.lufick.common.model.p> h02 = ImageActivity.h0(this.f43260b.I0());
        ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
        for (int i13 = min - 1; i13 <= max - 1; i13++) {
            if (com.cv.lufick.common.helper.w4.S0(h02, i13)) {
                arrayList.add(h02.get(i13));
            }
        }
        if (arrayList.size() == 0) {
            Toast.makeText(this.f43259a, com.cv.lufick.common.helper.q3.e(R.string.no_items_found_in_selected_range), 1).show();
        } else {
            o(i12, arrayList, z10);
        }
    }

    private void o(int i10, ArrayList<com.cv.lufick.common.model.p> arrayList, boolean z10) {
        m2.e.d(new l2(this, i10, arrayList, z10)).g(new m2(this, com.cv.lufick.common.helper.w4.B1(this.f43259a)), m2.e.f48664k);
    }

    public void p() {
        ArrayList<com.cv.lufick.common.model.p> h02 = ImageActivity.h0(this.f43260b.I0());
        View inflate = LayoutInflater.from(this.f43259a).inflate(R.layout.move_to_position_layout, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        ((TextView) inflate.findViewById(R.id.number_page_txt)).setText(com.cv.lufick.common.helper.q3.e(R.string.total_number_of_page) + TokenAuthenticationScheme.SCHEME_DELIMITER + h02.size());
        com.cv.lufick.common.helper.r4 r4Var = new com.cv.lufick.common.helper.r4();
        new MaterialDialog.e(this.f43259a).T(com.cv.lufick.common.helper.q3.e(R.string.move_to_position)).o(inflate, false).f(false).c(false).M(com.cv.lufick.common.helper.q3.e(R.string.f11025ok)).K(new h2(this, editText, r4Var, (RadioButton) inflate.findViewById(R.id.after_radio))).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new i2(r4Var, editText)).P();
        r4Var.e(editText);
    }

    public void q() {
        ArrayList<com.cv.lufick.common.model.p> h02 = ImageActivity.h0(this.f43260b.I0());
        View inflate = LayoutInflater.from(this.f43259a).inflate(R.layout.move_range_to_position, (ViewGroup) null);
        EditText editText = (EditText) inflate.findViewById(R.id.edittext);
        EditText editText2 = (EditText) inflate.findViewById(R.id.start_pos);
        EditText editText3 = (EditText) inflate.findViewById(R.id.end_pos);
        RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.after_radio);
        ((TextView) inflate.findViewById(R.id.number_page_txt)).setText(com.cv.lufick.common.helper.q3.e(R.string.total_number_of_page) + TokenAuthenticationScheme.SCHEME_DELIMITER + h02.size());
        com.cv.lufick.common.helper.r4 r4Var = new com.cv.lufick.common.helper.r4();
        new MaterialDialog.e(this.f43259a).T(com.cv.lufick.common.helper.q3.e(R.string.move_to_position)).o(inflate, false).f(false).c(false).M(com.cv.lufick.common.helper.q3.e(R.string.f11025ok)).K(new j2(this, editText, editText2, editText3, radioButton, r4Var)).F(com.cv.lufick.common.helper.q3.e(R.string.cancel)).I(new k2(r4Var, editText)).P();
        r4Var.e(editText);
    }
}
