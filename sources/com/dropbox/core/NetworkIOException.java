package com.dropbox.core;

import com.ironsource.b9;
import java.io.IOException;
import java.security.cert.CertPathValidatorException;
import javax.net.ssl.SSLHandshakeException;
/* loaded from: classes2.dex */
public class NetworkIOException extends DbxException {
    public NetworkIOException(IOException iOException) {
        super(a(iOException), iOException);
    }

    private static String a(IOException iOException) {
        String message = iOException.getMessage();
        if (iOException instanceof SSLHandshakeException) {
            Throwable cause = iOException.getCause();
            if (cause instanceof CertPathValidatorException) {
                return message + "[CERT PATH: " + ((CertPathValidatorException) cause).getCertPath() + b9.i.f23668e;
            }
            return message;
        }
        return message;
    }

    @Override // java.lang.Throwable
    /* renamed from: b */
    public IOException getCause() {
        return (IOException) super.getCause();
    }
}
