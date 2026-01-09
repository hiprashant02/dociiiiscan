package q6;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Security;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
/* compiled from: GM.java */
/* loaded from: classes2.dex */
public class c extends Authenticator {

    /* renamed from: a  reason: collision with root package name */
    private String f50948a = "smtp.gmail.com";

    /* renamed from: b  reason: collision with root package name */
    private String f50949b;

    /* renamed from: c  reason: collision with root package name */
    private String f50950c;

    /* renamed from: d  reason: collision with root package name */
    private Session f50951d;

    /* compiled from: GM.java */
    /* loaded from: classes2.dex */
    public class a implements DataSource {

        /* renamed from: a  reason: collision with root package name */
        private byte[] f50952a;

        /* renamed from: b  reason: collision with root package name */
        private String f50953b;

        public a(byte[] bArr, String str) {
            this.f50952a = bArr;
            this.f50953b = str;
        }

        @Override // javax.activation.DataSource
        public String getContentType() {
            String str = this.f50953b;
            if (str == null) {
                return "application/octet-stream";
            }
            return str;
        }

        @Override // javax.activation.DataSource
        public InputStream getInputStream() {
            return new ByteArrayInputStream(this.f50952a);
        }

        @Override // javax.activation.DataSource
        public String getName() {
            return "ByteArrayDataSource";
        }

        @Override // javax.activation.DataSource
        public OutputStream getOutputStream() {
            throw new IOException("Not Supported");
        }
    }

    static {
        Security.addProvider(new d());
    }

    public c(String str, String str2) {
        this.f50949b = str;
        this.f50950c = str2;
        Properties properties = new Properties();
        properties.setProperty("mail.transport.protocol", "smtp");
        properties.setProperty("mail.host", this.f50948a);
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.socketFactory.port", "465");
        properties.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        properties.put("mail.smtp.socketFactory.fallback", TelemetryEventStrings.Value.FALSE);
        properties.setProperty("mail.smtp.quitwait", TelemetryEventStrings.Value.FALSE);
        this.f50951d = Session.getDefaultInstance(properties, this);
    }

    public synchronized void a(String str, String str2, String str3, String str4) {
        try {
            MimeMessage mimeMessage = new MimeMessage(this.f50951d);
            DataHandler dataHandler = new DataHandler(new a(str2.getBytes(), "text/plain"));
            mimeMessage.setSender(new InternetAddress(str3));
            mimeMessage.setSubject(str);
            mimeMessage.setDataHandler(dataHandler);
            if (str4.indexOf(44) > 0) {
                mimeMessage.setRecipients(Message.RecipientType.TO, InternetAddress.parse(str4));
            } else {
                mimeMessage.setRecipient(Message.RecipientType.TO, new InternetAddress(str4));
            }
            Transport.send(mimeMessage);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // javax.mail.Authenticator
    protected PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication(this.f50949b, this.f50950c);
    }
}
