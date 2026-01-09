package u4;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.i2;
import com.cv.docscanner.model.PostFinishData;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.enums.COLUMN_OCR_MODE;
import com.cv.lufick.common.enums.OCREngine;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.z3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.io.File;
/* compiled from: OCRMode.java */
/* loaded from: classes2.dex */
public class v extends j {

    /* renamed from: i */
    NewCameraXActivity f53422i;

    /* renamed from: j */
    ScrollView f53423j;

    /* renamed from: k */
    LinearLayout f53424k;

    /* renamed from: l */
    TextView f53425l;

    /* renamed from: m */
    TextView f53426m;

    /* renamed from: n */
    Button f53427n;

    public v(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53422i = newCameraXActivity;
        this.f53424k = (LinearLayout) newCameraXActivity.findViewById(R.id.change_language_layout);
        this.f53425l = (TextView) newCameraXActivity.findViewById(R.id.change_language_code);
        this.f53426m = (TextView) newCameraXActivity.findViewById(R.id.ocr_selected_language);
        this.f53423j = (ScrollView) newCameraXActivity.findViewById(R.id.parent_id_ocr_layout);
        this.f53427n = (Button) newCameraXActivity.findViewById(R.id.continue_btn);
    }

    private void L(t4.a aVar) {
        this.f53423j.setVisibility(0);
        TextView textView = this.f53426m;
        textView.setText(q3.e(R.string.selected_langauge) + " : " + com.cv.lufick.common.helper.c.d().f().j("CURRENT_OCR_LANGUAGE", "English"));
        this.f53424k.setOnClickListener(new s(this, aVar));
        this.f53427n.setOnClickListener(new t(this, aVar));
    }

    private void M(com.cv.lufick.common.model.p pVar) {
        File Q = pVar.Q();
        if (!Q.exists()) {
            return;
        }
        k3 j10 = new k3(this.f53422i).j();
        j10.k(q3.e(R.string.recognizing_text), false);
        m2.e.d(new q(Q, pVar)).g(new r(this, j10, pVar), m2.e.f48664k);
    }

    public /* synthetic */ void O(t4.a aVar, View view) {
        new com.cv.docscanner.views.x(new u(aVar)).show(this.f53422i.getSupportFragmentManager().q(), "OCRLanguage");
        this.f53423j.setVisibility(8);
    }

    public /* synthetic */ void P(t4.a aVar, View view) {
        this.f53423j.setVisibility(8);
        aVar.a();
    }

    public static /* synthetic */ Object Q(File file, com.cv.lufick.common.model.p pVar) {
        try {
            w2.k(pVar, z3.d(file.getPath(), COLUMN_OCR_MODE.SINGLE_COLUMN, OCREngine.ALL), true);
            return null;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object R(k3 k3Var, com.cv.lufick.common.model.p pVar, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            S(pVar);
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f53422i, o6.a.h(eVar.i()), 0).show();
            return null;
        } else {
            return null;
        }
    }

    @Override // u4.j
    public boolean B() {
        return false;
    }

    @Override // u4.j
    public void D(t4.a aVar) {
        this.f53422i.a1(CommunityMaterial.Icon3.cmd_ocr);
        if (this.f53387h) {
            L(aVar);
        } else {
            super.D(aVar);
        }
    }

    @Override // u4.j
    public void E() {
        super.E();
        this.f53423j.setVisibility(8);
        this.f53422i.a1(CommunityMaterial.Icon.cmd_camera);
    }

    public void S(com.cv.lufick.common.model.p pVar) {
        w4.v("CameraX: starting OCR dialog");
        i2 i2Var = new i2();
        Bundle bundle = new Bundle();
        bundle.putLong("DIALOG_FRAGMENT_IMAGE_DATA_MODAL_IDs", pVar.B());
        i2Var.setArguments(bundle);
        i2Var.show(this.f53422i.getSupportFragmentManager().q(), "MagnifierImageCropHelper");
    }

    @Override // u4.j
    public boolean j() {
        return true;
    }

    @Override // u4.j
    public void m(com.cv.lufick.common.model.p pVar) {
        super.m(pVar);
        M(pVar);
    }

    @Override // u4.j
    public void x(PostFinishData postFinishData) {
        if (e().size() == 0) {
            Toast.makeText(this.f53422i, q3.e(R.string.no_items_found), 1).show();
            return;
        }
        super.x(postFinishData);
        w4.v("Click camerax save done button : " + e().size());
        OcrActivity.g0(this.f53422i, e());
        this.f53422i.finish();
    }

    @Override // u4.j
    public void C() {
    }

    @Override // u4.j
    public void F() {
    }

    @Override // u4.j
    public void q() {
    }
}
