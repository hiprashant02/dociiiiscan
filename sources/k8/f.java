package k8;

import android.widget.Toast;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.r;
/* compiled from: SaveFileToInternals.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.appcompat.app.d f47492a;

    public f(androidx.appcompat.app.d activity) {
        r.g(activity, "activity");
        this.f47492a = activity;
    }

    public static /* synthetic */ void b(f fVar, OutputStream outputStream, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        fVar.a(outputStream, str, z10);
    }

    public final void a(OutputStream outputStream, String filePath, boolean z10) {
        r.g(outputStream, "outputStream");
        r.g(filePath, "filePath");
        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                outputStream.write(bArr, 0, read);
            }
            fileInputStream.close();
            outputStream.flush();
            outputStream.close();
            if (z10) {
                Toast.makeText(this.f47492a, "Document Saved Successfully", 0).show();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }
}
