package u4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureActivity;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.SignatureImportActivity;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.PostFinishData;
import com.cv.docscanner.scanner.NativeScanner;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.t0;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.s9;
import h6.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import u4.j;
/* compiled from: SignatureCaptureMode.java */
/* loaded from: classes2.dex */
public class k0 extends j implements p.b {

    /* renamed from: i */
    RelativeLayout f53392i;

    /* renamed from: j */
    IconicsImageView f53393j;

    /* renamed from: k */
    ArrayList<a> f53394k;

    /* compiled from: SignatureCaptureMode.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a */
        File f53395a;

        /* renamed from: b */
        File f53396b;

        public a(String str) {
            this.f53395a = new File(str);
        }
    }

    public k0(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53392i = (RelativeLayout) this.f53380a.findViewById(R.id.signature_layout);
        this.f53393j = (IconicsImageView) this.f53380a.findViewById(R.id.gallery_icon);
        this.f53394k = new ArrayList<>();
    }

    private void J(a aVar) {
        File file = aVar.f53395a;
        if (file != null && file.exists()) {
            aVar.f53395a.delete();
        }
        File file2 = aVar.f53396b;
        if (file2 != null && file2.exists()) {
            aVar.f53396b.delete();
        }
    }

    public /* synthetic */ File K(Bitmap bitmap, String str) {
        try {
            if (bitmap != null) {
                File K = s9.K(this.f53380a, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.c.g(bitmap), true);
                NativeScanner.applySignEffect(K.getPath(), K.getPath());
                File Z = SignatureImportActivity.Z(this.f53380a, K.getPath());
                Q(str, Z);
                return Z;
            }
            throw new DSException(q3.e(R.string.unable_to_process_request), false);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object L(MaterialDialog materialDialog, m2.e eVar) {
        materialDialog.dismiss();
        if (!eVar.m() && eVar.j() != null && ((File) eVar.j()).exists()) {
            Toast.makeText(this.f53380a, q3.e(R.string.signature_saved_successfully), 0).show();
            this.f53380a.f11504u.M();
            if (!w4.s(this.f53380a.getCallingActivity().toString(), AppMainActivity.class.getSimpleName())) {
                to.c.d().p(new t0());
                Intent intent = new Intent();
                intent.putExtra("SIGNATURE_PROCESS_COMPLETE", true);
                intent.putExtra("SIGNATURE_SELECTION", ((File) eVar.j()).getPath());
                this.f53380a.setResult(-1, intent);
                this.f53380a.finish();
                return null;
            }
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this.f53380a, o6.a.h(eVar.i()), 0).show();
            return null;
        } else {
            return null;
        }
    }

    public /* synthetic */ void M(View view) {
        Intent intent = new Intent(this.f53380a.getApplicationContext(), NewGalleryActivity.class);
        intent.putExtra("MAX_IMAGE_SELECTION", 1);
        this.f53380a.startActivityForResult(intent, 4);
    }

    private void N() {
        this.f53393j.setOnClickListener(new h0(this));
    }

    public static void P(androidx.appcompat.app.d dVar, File file, boolean z10) {
        h6.p pVar = new h6.p();
        Bundle bundle = new Bundle();
        bundle.putString("PATH", file.getPath());
        bundle.putBoolean("IS_IMPORT_FROM_GALLERY", z10);
        pVar.setArguments(bundle);
        pVar.show(dVar.getSupportFragmentManager().q(), "SignatureCroping");
    }

    @Override // u4.j
    public boolean B() {
        return false;
    }

    @Override // u4.j
    public void D(t4.a aVar) {
        F();
        N();
        super.D(aVar);
    }

    @Override // u4.j
    public void E() {
        ArrayList<a> arrayList = this.f53394k;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<a> it2 = this.f53394k.iterator();
            while (it2.hasNext()) {
                J(it2.next());
            }
            this.f53394k.clear();
        }
        super.E();
        this.f53392i.setVisibility(8);
        this.f53393j.setVisibility(8);
    }

    @Override // u4.j
    public void F() {
        this.f53392i.setVisibility(0);
        this.f53380a.f11504u.f11765n.setVisibility(0);
        this.f53393j.setVisibility(0);
    }

    public void O() {
        ArrayList<a> arrayList = this.f53394k;
        if (arrayList != null && arrayList.size() > 0) {
            int size = this.f53394k.size() - 1;
            J(this.f53394k.get(size));
            this.f53394k.remove(size);
            if (w4.S0(e(), size)) {
                e().remove(size);
            }
        }
        this.f53380a.f11504u.M();
    }

    public void Q(String str, File file) {
        Iterator<a> it2 = this.f53394k.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (TextUtils.equals(next.f53395a.getPath(), str)) {
                next.f53396b = file;
                return;
            }
        }
    }

    @Override // u4.j
    public int d() {
        if (this.f53380a.K) {
            return 1;
        }
        return Integer.MAX_VALUE;
    }

    @Override // u4.j
    public File f() {
        if (this.f53394k.size() == 0) {
            return null;
        }
        ArrayList<a> arrayList = this.f53394k;
        a aVar = arrayList.get(arrayList.size() - 1);
        File file = aVar.f53396b;
        if (file != null) {
            return file;
        }
        File file2 = aVar.f53395a;
        if (file2 == null) {
            return null;
        }
        return file2;
    }

    @Override // u4.j
    public j.a i() {
        j.a aVar = new j.a();
        aVar.f53389b = w4.R(w4.I0());
        aVar.f53388a = -1L;
        return aVar;
    }

    @Override // u4.j
    public boolean j() {
        return true;
    }

    @Override // u4.j
    public boolean k() {
        return true;
    }

    @Override // u4.j
    public void m(com.cv.lufick.common.model.p pVar) {
        super.m(pVar);
        P(this.f53380a, new File(pVar.f13933k), false);
    }

    @Override // u4.j
    public synchronized com.cv.lufick.common.model.p n(File file, j.a aVar) {
        com.cv.lufick.common.model.p d10;
        String path = aVar.f53389b.getPath();
        long j10 = aVar.f53388a;
        d10 = h6.a.d();
        d10.j0(j10);
        d10.f13933k = path;
        d10.v0("");
        d10.b0(w4.T());
        d10.n0(0);
        d10.Y(0);
        d10.Z(0L);
        this.f53386g.add(d10);
        this.f53394k.add(new a(path));
        return d10;
    }

    @Override // h6.p.b
    public void p(Bitmap bitmap, String str) {
        r2.j("Signature image size:" + com.cv.lufick.common.helper.e0.a(bitmap), 3);
        m2.e.d(new i0(this, bitmap, str)).g(new j0(this, w4.B1(this.f53380a)), m2.e.f48664k);
    }

    @Override // u4.j
    public void x(PostFinishData postFinishData) {
        if (e().size() == 0) {
            Toast.makeText(this.f53380a, q3.e(R.string.no_items_found), 1).show();
            return;
        }
        if (this.f53380a.K) {
            Intent intent = new Intent();
            intent.putExtra("SIGNATURE_SELECTION", e().get(0).f13933k);
            this.f53380a.setResult(-1, intent);
        } else {
            Intent intent2 = new Intent(this.f53380a, SignatureActivity.class);
            if (e().size() == 1) {
                intent2.putExtra("SHOW_SIGNATURE_PREVIEW_VIEW", true);
            }
            this.f53380a.startActivity(intent2);
        }
        this.f53380a.finish();
    }

    @Override // u4.j
    public void C() {
    }

    @Override // u4.j
    public void u() {
    }

    @Override // u4.j
    public void t(int i10) {
    }
}
