package s8;

import com.dropbox.core.DbxApiException;
import java.io.InputStream;
import n8.g;
/* compiled from: DbxUploadStyleBuilder.java */
/* loaded from: classes2.dex */
public abstract class d<R, E, X extends DbxApiException> {
    public abstract g<R, E, X> a();

    public R b(InputStream inputStream) {
        return a().f(inputStream);
    }
}
