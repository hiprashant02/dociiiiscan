package u4;

import android.content.Intent;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.PostFinishData;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.misc.w0;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.editor.activity.PESEditActivity;
import g5.p6;
/* compiled from: DocumentCaptureMode.java */
/* loaded from: classes2.dex */
public class k extends f {
    public k(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
    }

    @Override // u4.j
    public boolean B() {
        if (com.cv.docscanner.cameraX.j.k() == CameraCropOptionItems.DISPLAY_DIALOG) {
            return true;
        }
        return false;
    }

    @Override // u4.f, u4.j
    public void D(t4.a aVar) {
        super.D(aVar);
    }

    @Override // u4.f, u4.j
    public void E() {
        super.E();
    }

    @Override // u4.j
    public boolean j() {
        return true;
    }

    @Override // u4.j
    public void x(PostFinishData postFinishData) {
        if (e().size() == 0) {
            Toast.makeText(this.f53380a, q3.e(R.string.no_items_found), 1).show();
            return;
        }
        if (e().size() > 1) {
            super.x(postFinishData.setAllowPostProcess(true));
            to.c.d().p(new w0());
            com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
            cVar.i(this.f53382c);
            cVar.j(e().get(0));
            cVar.f13797i = h();
            cVar.f13799k = "NewCameraXActivity";
            p6.a(this.f53380a, cVar);
        } else {
            super.x(postFinishData.setAllowPostProcess(false));
            com.cv.lufick.common.model.o oVar = new com.cv.lufick.common.model.o();
            oVar.f(com.cv.lufick.common.model.p.o(e()));
            oVar.f13913e = EDITING_MODE.DOCUMENT_PHOTO_EDITING;
            oVar.f13920l = this.f53380a.P;
            oVar.f13921m = com.cv.docscanner.cameraX.j.k();
            oVar.f13918j = true;
            Intent intent = new Intent(this.f53380a, PESEditActivity.class);
            intent.putExtra("SOURCE_IMAGE_SETTINGS", oVar);
            this.f53380a.startActivity(intent);
        }
        this.f53380a.finish();
    }

    @Override // u4.j
    public void C() {
    }

    @Override // u4.j
    public void F() {
    }
}
