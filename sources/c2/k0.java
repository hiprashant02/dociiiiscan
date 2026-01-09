package c2;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
/* compiled from: WebMessageAdapter.java */
/* loaded from: classes.dex */
public class k0 implements WebMessageBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f7836a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static b2.h[] a(InvocationHandler[] invocationHandlerArr) {
        b2.h[] hVarArr = new b2.h[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            hVarArr[i10] = new m0(invocationHandlerArr[i10]);
        }
        return hVarArr;
    }

    public static b2.g b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        b2.h[] a10 = a(webMessageBoundaryInterface.getPorts());
        if (o0.C.c()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) so.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type != 0) {
                if (type != 1) {
                    return null;
                }
                return new b2.g(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), a10);
            }
            return new b2.g(webMessagePayloadBoundaryInterface.getAsString(), a10);
        }
        return new b2.g(webMessageBoundaryInterface.getData(), a10);
    }
}
