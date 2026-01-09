package d6;

import android.content.DialogInterface;
import com.cv.docscanner.activity.ImportExportSettings;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImportExportSettings f41323a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f41324b;

    public /* synthetic */ b(ImportExportSettings importExportSettings, boolean z10) {
        this.f41323a = importExportSettings;
        this.f41324b = z10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        v.O(this.f41323a, this.f41324b, dialogInterface, i10);
    }
}
