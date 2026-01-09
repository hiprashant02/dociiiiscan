package cz.msebera.android.httpclient;

import java.io.IOException;
/* loaded from: classes5.dex */
public class ConnectionClosedException extends IOException {
    public ConnectionClosedException() {
        super("Connection is closed");
    }
}
