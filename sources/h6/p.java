package h6;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.CropActionEnum;
import com.cv.docscanner.model.SignatureCropBottomModel;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.io.File;
import java.util.ArrayList;
import u4.k0;
/* compiled from: SimpleCropDialog.java */
/* loaded from: classes2.dex */
public class p extends androidx.fragment.app.e {

    /* renamed from: a */
    b f44281a;

    /* renamed from: b */
    CropImageView f44282b;

    /* renamed from: c */
    String f44283c;

    /* renamed from: d */
    Activity f44284d;

    /* renamed from: e */
    RecyclerView f44285e;

    /* renamed from: f */
    ArrayList<SignatureCropBottomModel> f44286f;

    /* renamed from: g */
    private Dialog f44287g;

    /* renamed from: h */
    public boolean f44288h = false;

    /* compiled from: SimpleCropDialog.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f44289a;

        static {
            int[] iArr = new int[CropActionEnum.values().length];
            f44289a = iArr;
            try {
                iArr[CropActionEnum.CANCEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44289a[CropActionEnum.NEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44289a[CropActionEnum.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44289a[CropActionEnum.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44289a[CropActionEnum.FLIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44289a[CropActionEnum.RETAKE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: SimpleCropDialog.java */
    /* loaded from: classes2.dex */
    public interface b {
        void p(Bitmap bitmap, String str);
    }

    private void s() {
        ArrayList<SignatureCropBottomModel> arrayList = new ArrayList<>();
        this.f44286f = arrayList;
        arrayList.add(new SignatureCropBottomModel(CommunityMaterial.Icon.cmd_arrow_left, CropActionEnum.CANCEL));
        this.f44286f.add(new SignatureCropBottomModel(CommunityMaterial.Icon3.cmd_rotate_left, CropActionEnum.LEFT));
        this.f44286f.add(new SignatureCropBottomModel(CommunityMaterial.Icon3.cmd_rotate_right, CropActionEnum.RIGHT));
        if (!this.f44288h) {
            this.f44286f.add(new SignatureCropBottomModel(CommunityMaterial.Icon.cmd_camera_retake, CropActionEnum.RETAKE));
        }
        this.f44286f.add(new SignatureCropBottomModel(CommunityMaterial.Icon2.cmd_flip_horizontal, CropActionEnum.FLIP));
        this.f44286f.add(new SignatureCropBottomModel(CommunityMaterial.Icon.cmd_arrow_right, CropActionEnum.NEXT));
    }

    public /* synthetic */ void t(SignatureCropBottomModel signatureCropBottomModel, CropImageView cropImageView, CropImageView.b bVar) {
        signatureCropBottomModel.disableClickForProcessing = false;
        new Handler(Looper.getMainLooper()).postDelayed(new o(this), 500L);
        b bVar2 = this.f44281a;
        if (bVar2 != null) {
            bVar2.p(bVar.a(), this.f44283c);
        }
    }

    public /* synthetic */ boolean u(View view, sg.c cVar, SignatureCropBottomModel signatureCropBottomModel, int i10) {
        switch (a.f44289a[signatureCropBottomModel.actionEnum.ordinal()]) {
            case 1:
                v();
                dismiss();
                break;
            case 2:
                if (!signatureCropBottomModel.disableClickForProcessing) {
                    this.f44282b.setOnCropImageCompleteListener(new n(this, signatureCropBottomModel));
                    this.f44282b.h(1200, 1200);
                    signatureCropBottomModel.disableClickForProcessing = true;
                    break;
                }
                break;
            case 3:
                this.f44282b.o(-90);
                break;
            case 4:
                this.f44282b.o(90);
                break;
            case 5:
                this.f44282b.f();
                break;
            case 6:
                v();
                if (this.f44284d instanceof CompressedPDFActivity) {
                    w();
                }
                dismiss();
                break;
        }
        return true;
    }

    private void v() {
        Activity activity = this.f44284d;
        if (activity instanceof NewCameraXActivity) {
            u4.j jVar = ((NewCameraXActivity) activity).f11503t;
            if (jVar instanceof k0) {
                ((k0) jVar).O();
            }
        }
    }

    private void x() {
        s();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f44284d.getApplicationContext(), this.f44286f.size());
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        this.f44285e.setAdapter(l02);
        this.f44285e.setLayoutManager(gridLayoutManager);
        aVar.r(this.f44286f);
        l02.y0(true);
        l02.z0(true);
        l02.m0(false);
        l02.q0(new m(this));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewGroup.LayoutParams layoutParams = this.f44282b.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.f44282b.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, com.lufick.globalappsmodule.theme.a.getThemeIntSafe());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.crop_image_dialog_layout, viewGroup, false);
        this.f44282b = (CropImageView) inflate.findViewById(R.id.crop_ImageView);
        this.f44285e = (RecyclerView) inflate.findViewById(R.id.crop_actions_recyclerView);
        androidx.fragment.app.j activity = getActivity();
        this.f44284d = activity;
        if ((activity instanceof NewCameraXActivity) && (((NewCameraXActivity) activity).f11503t instanceof k0)) {
            this.f44281a = (b) ((NewCameraXActivity) activity).f11503t;
        } else {
            this.f44281a = (b) activity;
        }
        this.f44283c = getArguments().getString("PATH");
        this.f44288h = getArguments().getBoolean("IS_IMPORT_FROM_GALLERY");
        x();
        y(this.f44283c);
        return inflate;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f44287g = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        w4.x1(this.f44287g.getWindow(), -16777216);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public void w() {
        Intent intent = new Intent(this.f44284d, NewGalleryActivity.class);
        intent.putExtra("MAX_IMAGE_SELECTION", 1);
        this.f44284d.startActivityForResult(intent, 5);
    }

    void y(String str) {
        this.f44282b.setImageUriAsync(Uri.fromFile(new File(str)));
    }
}
