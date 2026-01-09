package u4;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.AutoCropAndFilterEnum;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.PostFinishData;
import com.cv.lufick.common.enums.CameraCropOptionItems;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.button.MaterialButton;
import g5.p6;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import u4.j;
/* compiled from: BookCaptureMode.java */
/* loaded from: classes2.dex */
public class i extends f {

    /* renamed from: v */
    private RelativeLayout f53370v;

    /* renamed from: w */
    private RelativeLayout f53371w;

    /* renamed from: x */
    private LinearLayout f53372x;

    /* compiled from: BookCaptureMode.java */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View.OnClickListener f53373a;

        a(View.OnClickListener onClickListener) {
            i.this = r1;
            this.f53373a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f53373a.onClick(view);
            i.this.f53372x.setVisibility(8);
        }
    }

    /* compiled from: BookCaptureMode.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View.OnClickListener f53375a;

        b(View.OnClickListener onClickListener) {
            i.this = r1;
            this.f53375a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f53375a.onClick(view);
            i.this.f53372x.setVisibility(8);
        }
    }

    public i(NewCameraXActivity newCameraXActivity) {
        super(newCameraXActivity);
        this.f53370v = (RelativeLayout) this.f53380a.findViewById(R.id.book_layout);
        this.f53371w = (RelativeLayout) this.f53380a.findViewById(R.id.info_book_relative_layout);
        this.f53372x = (LinearLayout) this.f53380a.findViewById(R.id.parent_book_layout);
    }

    private com.cv.lufick.common.model.p r0(Bitmap bitmap, com.cv.lufick.common.model.q qVar, int i10) {
        FileOutputStream fileOutputStream;
        long L0 = w4.L0();
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(com.cv.lufick.common.helper.e0.o(qVar.A(), L0));
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, com.cv.lufick.common.misc.i.i(), fileOutputStream);
            fileOutputStream.flush();
            w4.q(fileOutputStream);
            FileOutputStream fileOutputStream3 = new FileOutputStream(com.cv.lufick.common.helper.e0.F(qVar.A(), L0));
            if (com.cv.docscanner.cameraX.k0.p() == AutoCropAndFilterEnum.AUTO_CROP_WITH_FILTER) {
                com.cv.docscanner.cameraX.k0.g(bitmap, fileOutputStream3, this.f53380a.P, i10);
            } else if (com.cv.docscanner.cameraX.k0.p() == AutoCropAndFilterEnum.APPLY_COLOR_FILTER_ONLY) {
                com.cv.docscanner.cameraX.k0.f(bitmap, fileOutputStream3, this.f53380a.P);
            } else {
                com.cv.lufick.common.helper.i0.d(bitmap, com.facebook.spectrum.a.c(fileOutputStream3));
            }
            com.cv.lufick.common.model.p i11 = com.cv.lufick.common.helper.j.i(CaptureTypeMenuEnum.BOOK.name(), qVar.A(), L0, 1);
            com.cv.lufick.common.helper.e0.T(bitmap);
            fileOutputStream3.flush();
            w4.q(fileOutputStream3);
            return i11;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            w4.q(fileOutputStream2);
            throw th;
        }
    }

    private void s0(View.OnClickListener onClickListener) {
        this.f53372x.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        AutoCropAndFilterEnum autoCropAndFilterEnum = AutoCropAndFilterEnum.AUTO_CROP_WITH_FILTER;
        arrayList.add(autoCropAndFilterEnum);
        AutoCropAndFilterEnum autoCropAndFilterEnum2 = AutoCropAndFilterEnum.APPLY_COLOR_FILTER_ONLY;
        arrayList.add(autoCropAndFilterEnum2);
        AutoCropAndFilterEnum autoCropAndFilterEnum3 = AutoCropAndFilterEnum.SAVE_AS_ORIGINAL;
        arrayList.add(autoCropAndFilterEnum3);
        RadioGroup radioGroup = (RadioGroup) this.f53380a.findViewById(R.id.radio_group);
        RadioButton radioButton = (RadioButton) this.f53380a.findViewById(R.id.with_filter_radio);
        RadioButton radioButton2 = (RadioButton) this.f53380a.findViewById(R.id.with_color_filter_only);
        RadioButton radioButton3 = (RadioButton) this.f53380a.findViewById(R.id.with_out_filter_radio);
        MaterialButton materialButton = (MaterialButton) this.f53380a.findViewById(R.id.close_btn);
        MaterialButton materialButton2 = (MaterialButton) this.f53380a.findViewById(R.id.ok_btn);
        radioButton.setText(autoCropAndFilterEnum.getName());
        radioButton2.setText(autoCropAndFilterEnum2.getName());
        radioButton3.setText(autoCropAndFilterEnum3.getName());
        if (com.cv.docscanner.cameraX.k0.p() == autoCropAndFilterEnum) {
            radioButton.setChecked(true);
        } else if (com.cv.docscanner.cameraX.k0.p() == autoCropAndFilterEnum2) {
            radioButton2.setChecked(true);
        } else if (com.cv.docscanner.cameraX.k0.p() == autoCropAndFilterEnum3) {
            radioButton3.setChecked(true);
        }
        radioGroup.setOnCheckedChangeListener(new h());
        materialButton.setOnClickListener(new a(onClickListener));
        materialButton2.setOnClickListener(new b(onClickListener));
    }

    private int t0() {
        com.cv.docscanner.cameraX.k0 k0Var = this.f53380a.f11500q;
        if (com.cv.docscanner.cameraX.k0.k()) {
            return 0;
        }
        return -90;
    }

    public static /* synthetic */ void u0(RadioGroup radioGroup, int i10) {
        if (i10 == R.id.with_filter_radio) {
            w4.G0().o("AUTO_CROP_AND_FILTER", AutoCropAndFilterEnum.AUTO_CROP_WITH_FILTER.name());
        } else if (i10 == R.id.with_color_filter_only) {
            w4.G0().o("AUTO_CROP_AND_FILTER", AutoCropAndFilterEnum.APPLY_COLOR_FILTER_ONLY.name());
        } else if (i10 == R.id.with_out_filter_radio) {
            w4.G0().o("AUTO_CROP_AND_FILTER", AutoCropAndFilterEnum.SAVE_AS_ORIGINAL.name());
        }
    }

    public /* synthetic */ void v0(t4.a aVar, View view) {
        super.D(aVar);
    }

    @Override // u4.j
    public boolean B() {
        return false;
    }

    @Override // u4.f, u4.j
    public void D(t4.a aVar) {
        F();
        if (this.f53387h) {
            s0(new g(this, aVar));
        } else {
            super.D(aVar);
        }
    }

    @Override // u4.f, u4.j
    public void E() {
        super.E();
        this.f53370v.setVisibility(8);
        this.f53371w.setVisibility(8);
        this.f53372x.setVisibility(8);
    }

    @Override // u4.j
    public void F() {
        this.f53370v.setVisibility(0);
    }

    @Override // u4.j
    public j.a i() {
        j.a aVar = new j.a();
        aVar.f53389b = w4.R(w4.I0());
        return aVar;
    }

    @Override // u4.j
    public boolean j() {
        return true;
    }

    @Override // u4.j
    public com.cv.lufick.common.model.p n(File file, j.a aVar) {
        Bitmap createBitmap;
        Bitmap createBitmap2;
        com.cv.lufick.common.model.p pVar;
        Bitmap d10 = com.cv.lufick.common.helper.k.d(file.getAbsolutePath(), com.cv.lufick.common.misc.i.b());
        if (file.exists()) {
            file.delete();
        }
        System.gc();
        if (d10.getWidth() > d10.getHeight()) {
            createBitmap = Bitmap.createBitmap(d10, 0, 0, d10.getWidth() / 2, d10.getHeight());
            createBitmap2 = Bitmap.createBitmap(d10, d10.getWidth() / 2, 0, d10.getWidth() / 2, d10.getHeight());
        } else {
            createBitmap = Bitmap.createBitmap(d10, 0, 0, d10.getWidth(), d10.getHeight() / 2);
            createBitmap2 = Bitmap.createBitmap(d10, 0, d10.getHeight() / 2, d10.getWidth(), d10.getHeight() / 2);
        }
        com.cv.lufick.common.helper.e0.T(d10);
        System.gc();
        if (createBitmap != null) {
            Bitmap g10 = com.cv.lufick.common.helper.k.g(createBitmap, t0());
            pVar = r0(g10, this.f53382c, 101);
            if (pVar != null) {
                a(pVar);
            }
            com.cv.lufick.common.helper.e0.T(createBitmap);
            com.cv.lufick.common.helper.e0.T(g10);
        } else {
            pVar = null;
        }
        if (createBitmap2 != null) {
            Bitmap g11 = com.cv.lufick.common.helper.k.g(createBitmap2, t0());
            pVar = r0(g11, this.f53382c, 102);
            if (pVar != null) {
                a(pVar);
            }
            com.cv.lufick.common.helper.e0.T(createBitmap2);
            com.cv.lufick.common.helper.e0.T(g11);
        }
        return pVar;
    }

    @Override // u4.j
    public void t(int i10) {
        try {
            RelativeLayout relativeLayout = this.f53371w;
            if (relativeLayout == null) {
                return;
            }
            if (i10 != 0 && i10 != 180) {
                relativeLayout.setVisibility(8);
            }
            relativeLayout.setVisibility(0);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // u4.j
    public void x(PostFinishData postFinishData) {
        if (e().size() == 0) {
            Toast.makeText(this.f53380a, q3.e(R.string.no_items_found), 1).show();
            return;
        }
        super.x(postFinishData);
        com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
        cVar.i(this.f53382c);
        cVar.j(e().get(0));
        cVar.f13797i = h();
        cVar.f13799k = "NewCameraXActivity";
        p6.a(this.f53380a, cVar);
        this.f53380a.finish();
    }

    @Override // u4.j
    public void C() {
    }

    @Override // u4.j
    public void b(File file, com.cv.lufick.common.model.p pVar, CameraCropOptionItems cameraCropOptionItems) {
    }
}
