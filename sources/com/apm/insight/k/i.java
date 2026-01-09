package com.apm.insight.k;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
/* compiled from: MultipartUtility.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final String f9069a;

    /* renamed from: b  reason: collision with root package name */
    private HttpURLConnection f9070b;

    /* renamed from: c  reason: collision with root package name */
    private String f9071c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9072d;

    /* renamed from: e  reason: collision with root package name */
    private f f9073e;

    /* renamed from: f  reason: collision with root package name */
    private k f9074f;

    public i(String str, String str2, boolean z10) {
        this.f9071c = str2;
        this.f9072d = z10;
        String str3 = "AAA" + System.currentTimeMillis() + "AAA";
        this.f9069a = str3;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f9070b = httpURLConnection;
        httpURLConnection.setUseCaches(false);
        this.f9070b.setDoOutput(true);
        this.f9070b.setDoInput(true);
        this.f9070b.setRequestMethod("POST");
        this.f9070b.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str3);
        if (z10) {
            this.f9070b.setRequestProperty("Content-Encoding", "gzip");
            this.f9074f = new k(this.f9070b.getOutputStream());
            return;
        }
        this.f9073e = new f(this.f9070b.getOutputStream());
    }

    public final void a(String str, String str2) {
        b(str, str2);
    }

    public final void b(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--");
        sb2.append(this.f9069a);
        sb2.append("\r\nContent-Disposition: form-data; name=\"");
        sb2.append(str);
        sb2.append("\"\r\nContent-Type: text/plain; charset=");
        sb2.append(this.f9071c);
        sb2.append("\r\n\r\n");
        try {
            if (this.f9072d) {
                this.f9074f.write(sb2.toString().getBytes());
            } else {
                this.f9073e.write(sb2.toString().getBytes());
            }
        } catch (IOException unused) {
        }
        byte[] bytes = str2.getBytes();
        try {
            if (this.f9072d) {
                this.f9074f.write(bytes);
                this.f9074f.write("\r\n".getBytes());
                return;
            }
            this.f9073e.write(bytes);
            this.f9073e.write("\r\n".getBytes());
        } catch (IOException unused2) {
        }
    }

    public final void a(String str, File... fileArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--");
        sb2.append(this.f9069a);
        sb2.append("\r\nContent-Disposition: form-data; name=\"");
        sb2.append(str);
        sb2.append("\"; filename=\"");
        sb2.append(str);
        sb2.append("\"\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f9072d) {
            this.f9074f.write(sb2.toString().getBytes());
        } else {
            this.f9073e.write(sb2.toString().getBytes());
        }
        if (this.f9072d) {
            com.apm.insight.l.f.a(this.f9074f, fileArr);
        } else {
            com.apm.insight.l.f.a(this.f9073e, fileArr);
        }
        if (this.f9072d) {
            this.f9074f.write("\r\n".getBytes());
            return;
        }
        this.f9073e.write("\r\n".getBytes());
        this.f9073e.flush();
    }

    public final void a(String str, File file, Map<String, String> map) {
        String name = file.getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--");
        sb2.append(this.f9069a);
        sb2.append("\r\nContent-Disposition: form-data; name=\"");
        sb2.append(str);
        sb2.append("\"; filename=\"");
        sb2.append(name);
        sb2.append("\"");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append("; ");
            sb2.append(entry.getKey());
            sb2.append("=\"");
            sb2.append(entry.getValue());
            sb2.append("\"");
        }
        sb2.append("\r\nContent-Transfer-Encoding: binary\r\n\r\n");
        if (this.f9072d) {
            this.f9074f.write(sb2.toString().getBytes());
        } else {
            this.f9073e.write(sb2.toString().getBytes());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        while (true) {
            int read = fileInputStream.read(bArr);
            if (read == -1) {
                break;
            } else if (this.f9072d) {
                this.f9074f.write(bArr, 0, read);
            } else {
                this.f9073e.write(bArr, 0, read);
            }
        }
        fileInputStream.close();
        if (this.f9072d) {
            this.f9074f.write("\r\n".getBytes());
            return;
        }
        this.f9073e.write("\r\n".getBytes());
        this.f9073e.flush();
    }

    public final String a() {
        ArrayList<String> arrayList = new ArrayList();
        byte[] bytes = ("\r\n--" + this.f9069a + "--\r\n").getBytes();
        if (this.f9072d) {
            this.f9074f.write(bytes);
            this.f9074f.b();
            this.f9074f.a();
        } else {
            this.f9073e.write(bytes);
            this.f9073e.flush();
            this.f9073e.a();
        }
        int responseCode = this.f9070b.getResponseCode();
        if (responseCode == 200) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f9070b.getInputStream()));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(readLine);
            }
            bufferedReader.close();
            this.f9070b.disconnect();
            StringBuilder sb2 = new StringBuilder();
            for (String str : arrayList) {
                sb2.append(str);
            }
            return sb2.toString();
        }
        throw new IOException("Server returned non-OK status: ".concat(String.valueOf(responseCode)));
    }
}
