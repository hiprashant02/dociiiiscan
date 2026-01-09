package m8;

import android.widget.CompoundButton;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PDFShareSaveModel.b f48783a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PDFShareSaveModel f48784b;

    public /* synthetic */ e(PDFShareSaveModel.b bVar, PDFShareSaveModel pDFShareSaveModel) {
        this.f48783a = bVar;
        this.f48784b = pDFShareSaveModel;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        PDFShareSaveModel.b.k(this.f48783a, this.f48784b, compoundButton, z10);
    }
}
