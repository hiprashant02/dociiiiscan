package r9;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.github.barteksc.pdfviewer.PDFView;
/* compiled from: DefaultLinkHandler.java */
/* loaded from: classes2.dex */
public class a implements b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f51852b = "a";

    /* renamed from: a  reason: collision with root package name */
    private PDFView f51853a;

    public a(PDFView pDFView) {
        this.f51853a = pDFView;
    }

    private void b(int i10) {
        this.f51853a.R(i10);
    }

    private void c(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        Context context = this.f51853a.getContext();
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
            return;
        }
        String str2 = f51852b;
        Log.w(str2, "No activity found for URI: " + str);
    }

    @Override // r9.b
    public void a(t9.a aVar) {
        String uri = aVar.a().getUri();
        Integer destPageIdx = aVar.a().getDestPageIdx();
        if (uri != null && !uri.isEmpty()) {
            c(uri);
        } else if (destPageIdx != null) {
            b(destPageIdx.intValue());
        }
    }
}
