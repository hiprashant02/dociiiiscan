package mm;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
class a {

    /* renamed from: a  reason: collision with root package name */
    private static Set f48950a = Collections.unmodifiableSet(new HashSet());

    /* renamed from: b  reason: collision with root package name */
    private static List f48951b = Collections.unmodifiableList(new ArrayList());

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t a(byte[] bArr) {
        t o10 = t.o(bArr);
        if (o10 != null) {
            return o10;
        }
        throw new IOException("no content found");
    }
}
