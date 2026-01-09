package d6;

import android.content.DialogInterface;
import com.cv.docscanner.activity.ImportExportSettings;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImportExportSettings f41343a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f41344b;

    public /* synthetic */ q(ImportExportSettings importExportSettings, boolean z10) {
        this.f41343a = importExportSettings;
        this.f41344b = z10;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        v.L(this.f41343a, this.f41344b, dialogInterface, i10);
    }
}
