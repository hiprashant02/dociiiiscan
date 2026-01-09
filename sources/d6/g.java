package d6;

import android.net.Uri;
import com.cv.docscanner.activity.ImportExportSettings;
import com.cv.docscanner.model.SAFImportModel;
import g5.j8;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements j8.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SAFImportModel f41331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImportExportSettings f41332b;

    public /* synthetic */ g(SAFImportModel sAFImportModel, ImportExportSettings importExportSettings) {
        this.f41331a = sAFImportModel;
        this.f41332b = importExportSettings;
    }

    @Override // g5.j8.e
    public final void a(Uri uri) {
        v.F(this.f41331a, this.f41332b, uri);
    }
}
