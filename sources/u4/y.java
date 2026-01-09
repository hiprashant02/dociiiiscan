package u4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.PostFinishData;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.j2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.editor.activity.PESEditActivity;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
/* compiled from: PhotoCaptureMode.java */
/* loaded from: classes2.dex */
public class y extends j {

    /* renamed from: i */
    j2 f53431i;

    /* renamed from: j */
    private IconicsImageView f53432j;

    /* renamed from: k */
    RelativeLayout f53433k;

    /* renamed from: l */
    NewCameraXActivity f53434l;

    public y(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53434l = newCameraXActivity;
        this.f53431i = new j2(newCameraXActivity);
        this.f53432j = (IconicsImageView) newCameraXActivity.findViewById(R.id.gallery_icon);
        this.f53433k = (RelativeLayout) newCameraXActivity.findViewById(R.id.passport_view_layout);
    }

    public /* synthetic */ void I(View view) {
        NewCameraXActivity newCameraXActivity = this.f53380a;
        if (newCameraXActivity.f11503t.f53384e) {
            i5.c.c(newCameraXActivity);
        }
    }

    public /* synthetic */ void J(t4.a aVar, boolean z10) {
        super.D(aVar);
    }

    private void K() {
        this.f53432j.setOnClickListener(new x(this));
    }

    @Override // u4.j
    public boolean B() {
        return false;
    }

    @Override // u4.j
    public void D(t4.a aVar) {
        F();
        if (this.f53387h) {
            View view = this.f53431i.f13463m;
            if (view != null) {
                this.f53433k.addView(view);
                this.f53431i.B(new w(this, aVar));
                return;
            }
            return;
        }
        super.D(aVar);
    }

    @Override // u4.j
    public void E() {
        super.E();
        this.f53432j.setVisibility(8);
        RelativeLayout relativeLayout = this.f53433k;
        if (relativeLayout != null) {
            relativeLayout.removeView(this.f53431i.f13463m);
        }
    }

    @Override // u4.j
    public void F() {
        if (this.f53434l.z0()) {
            this.f53432j.setVisibility(8);
        } else {
            this.f53432j.setVisibility(0);
        }
        K();
    }

    @Override // u4.j
    public boolean j() {
        return true;
    }

    @Override // u4.j
    public void w(Bundle bundle) {
        super.w(bundle);
        this.f53431i.f13452b = bundle.getFloat("PHOTO_SELECTED_WIDTH");
        this.f53431i.f13453c = bundle.getFloat("PHOTO_SELECTED_HEIGHT");
    }

    @Override // u4.j
    public void x(PostFinishData postFinishData) {
        if (e().size() == 0) {
            Toast.makeText(this.f53380a, q3.e(R.string.no_items_found), 1).show();
            return;
        }
        super.x(postFinishData.setAllowPostProcess(false));
        com.cv.lufick.common.model.o oVar = new com.cv.lufick.common.model.o();
        oVar.f(com.cv.lufick.common.model.p.o(e()));
        oVar.f13913e = EDITING_MODE.PASSPORT_PHOTO_EDITING;
        oVar.j((int) this.f53431i.f13452b);
        oVar.g((int) this.f53431i.f13453c);
        oVar.f13918j = true;
        Intent intent = new Intent(this.f53380a, PESEditActivity.class);
        intent.putExtra("SOURCE_IMAGE_SETTINGS", oVar);
        this.f53380a.startActivity(intent);
        this.f53380a.finish();
    }

    @Override // u4.j
    public void y(Bundle bundle) {
        super.y(bundle);
        bundle.putFloat("PHOTO_SELECTED_WIDTH", this.f53431i.f13452b);
        bundle.putFloat("PHOTO_SELECTED_HEIGHT", this.f53431i.f13453c);
    }

    @Override // u4.j
    public void C() {
    }

    @Override // u4.j
    public void b(File file, com.cv.lufick.common.model.p pVar, CameraCropOptionItems cameraCropOptionItems) {
    }
}
