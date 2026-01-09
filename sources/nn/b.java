package nn;

import java.security.Key;
import mn.d;
/* loaded from: classes5.dex */
public class b extends d {
    public b(km.a aVar, Key key) {
        super(aVar, b(key));
    }

    private static Object b(Key key) {
        byte[] encoded = key.getEncoded();
        if (encoded != null) {
            return encoded;
        }
        return key;
    }
}
