package h6;

import com.cv.docscanner.model.SignatureCropBottomModel;
import com.theartofdev.edmodo.cropper.CropImageView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements CropImageView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f44278a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SignatureCropBottomModel f44279b;

    public /* synthetic */ n(p pVar, SignatureCropBottomModel signatureCropBottomModel) {
        this.f44278a = pVar;
        this.f44279b = signatureCropBottomModel;
    }

    @Override // com.theartofdev.edmodo.cropper.CropImageView.c
    public final void a(CropImageView cropImageView, CropImageView.b bVar) {
        this.f44278a.t(this.f44279b, cropImageView, bVar);
    }
}
