package javax.activation;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
/* loaded from: classes5.dex */
public class URLDataSource implements DataSource {
    private URL url;
    private URLConnection url_conn = null;

    public URLDataSource(URL url) {
        this.url = url;
    }

    @Override // javax.activation.DataSource
    public String getContentType() {
        String str;
        try {
            if (this.url_conn == null) {
                this.url_conn = this.url.openConnection();
            }
        } catch (IOException unused) {
        }
        URLConnection uRLConnection = this.url_conn;
        if (uRLConnection != null) {
            str = uRLConnection.getContentType();
        } else {
            str = null;
        }
        if (str == null) {
            return "application/octet-stream";
        }
        return str;
    }

    @Override // javax.activation.DataSource
    public InputStream getInputStream() {
        return this.url.openStream();
    }

    @Override // javax.activation.DataSource
    public String getName() {
        return this.url.getFile();
    }

    @Override // javax.activation.DataSource
    public OutputStream getOutputStream() {
        URLConnection openConnection = this.url.openConnection();
        this.url_conn = openConnection;
        if (openConnection != null) {
            openConnection.setDoOutput(true);
            return this.url_conn.getOutputStream();
        }
        return null;
    }

    public URL getURL() {
        return this.url;
    }
}
