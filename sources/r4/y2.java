package r4;

import android.webkit.ValueCallback;
import com.cv.docscanner.activity.NotesOnDocumentActivity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y2 implements ValueCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NotesOnDocumentActivity f51663a;

    public /* synthetic */ y2(NotesOnDocumentActivity notesOnDocumentActivity) {
        this.f51663a = notesOnDocumentActivity;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        this.f51663a.n0((String) obj);
    }
}
