package javax.mail.internet;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.sun.mail.util.ASCIIUtility;
import com.sun.mail.util.LineOutputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.activation.DataSource;
import javax.mail.BodyPart;
import javax.mail.MessageAware;
import javax.mail.Multipart;
import javax.mail.MultipartDataSource;
/* loaded from: classes5.dex */
public class MimeMultipart extends Multipart {
    private static boolean bmparse = true;
    private static boolean ignoreMissingBoundaryParameter = true;
    private static boolean ignoreMissingEndBoundary = true;
    private boolean complete;
    protected DataSource ds;
    protected boolean parsed;
    private String preamble;

    static {
        boolean z10;
        boolean z11;
        try {
            String property = System.getProperty("mail.mime.multipart.ignoremissingendboundary");
            boolean z12 = false;
            if (property != null && property.equalsIgnoreCase(TelemetryEventStrings.Value.FALSE)) {
                z10 = false;
            } else {
                z10 = true;
            }
            ignoreMissingEndBoundary = z10;
            String property2 = System.getProperty("mail.mime.multipart.ignoremissingboundaryparameter");
            if (property2 != null && property2.equalsIgnoreCase(TelemetryEventStrings.Value.FALSE)) {
                z11 = false;
            } else {
                z11 = true;
            }
            ignoreMissingBoundaryParameter = z11;
            String property3 = System.getProperty("mail.mime.multipart.bmparse");
            if (property3 == null || !property3.equalsIgnoreCase(TelemetryEventStrings.Value.FALSE)) {
                z12 = true;
            }
            bmparse = z12;
        } catch (SecurityException unused) {
        }
    }

    public MimeMultipart() {
        this("mixed");
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0178, code lost:
        r12 = r7;
        r28 = r8;
        r17 = (r0.getPosition() - r6) - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d1, code lost:
        r2.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0191 A[Catch: all -> 0x032e, IOException -> 0x0330, TryCatch #2 {IOException -> 0x0330, blocks: (B:27:0x004f, B:28:0x0056, B:48:0x0093, B:49:0x0099, B:51:0x00a5, B:53:0x00aa, B:57:0x00b9, B:58:0x00bd, B:60:0x00c3, B:63:0x00cb, B:65:0x00cf, B:70:0x00d8, B:71:0x00df, B:74:0x00ec, B:77:0x00f4, B:79:0x0101, B:80:0x0108, B:82:0x0115, B:85:0x011b, B:86:0x011f, B:138:0x01c8, B:148:0x01fa, B:139:0x01d7, B:141:0x01df, B:143:0x01e8, B:146:0x01ee, B:147:0x01f2, B:88:0x012e, B:89:0x0135, B:98:0x014b, B:107:0x015d, B:153:0x0227, B:158:0x023e, B:159:0x0244, B:161:0x024f, B:162:0x025c, B:166:0x0268, B:168:0x026e, B:117:0x0178, B:119:0x0189, B:121:0x0191, B:123:0x019b, B:134:0x01b7, B:136:0x01c1, B:151:0x0215, B:93:0x013d, B:170:0x0287, B:78:0x00fc, B:171:0x0294, B:172:0x029b, B:73:0x00e4, B:173:0x029c, B:181:0x02bf, B:177:0x02ab, B:178:0x02b0, B:180:0x02b8, B:182:0x02d0, B:183:0x02e9, B:184:0x02f0, B:31:0x0063, B:37:0x0073, B:39:0x007b, B:185:0x02f1, B:188:0x02f9, B:193:0x0307, B:194:0x0313, B:43:0x0086, B:34:0x006b), top: B:218:0x004f, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void parsebm() {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.MimeMultipart.parsebm():void");
    }

    private static int readFully(InputStream inputStream, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        if (i11 == 0) {
            return 0;
        }
        while (i11 > 0) {
            int read = inputStream.read(bArr, i10, i11);
            if (read <= 0) {
                break;
            }
            i10 += read;
            i12 += read;
            i11 -= read;
        }
        if (i12 <= 0) {
            return -1;
        }
        return i12;
    }

    private void skipFully(InputStream inputStream, long j10) {
        while (j10 > 0) {
            long skip = inputStream.skip(j10);
            if (skip > 0) {
                j10 -= skip;
            } else {
                throw new EOFException("can't skip");
            }
        }
    }

    @Override // javax.mail.Multipart
    public synchronized void addBodyPart(BodyPart bodyPart) {
        parse();
        super.addBodyPart(bodyPart);
    }

    protected InternetHeaders createInternetHeaders(InputStream inputStream) {
        return new InternetHeaders(inputStream);
    }

    protected MimeBodyPart createMimeBodyPart(InternetHeaders internetHeaders, byte[] bArr) {
        return new MimeBodyPart(internetHeaders, bArr);
    }

    @Override // javax.mail.Multipart
    public synchronized BodyPart getBodyPart(int i10) {
        parse();
        return super.getBodyPart(i10);
    }

    @Override // javax.mail.Multipart
    public synchronized int getCount() {
        parse();
        return super.getCount();
    }

    public synchronized String getPreamble() {
        parse();
        return this.preamble;
    }

    public synchronized boolean isComplete() {
        parse();
        return this.complete;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0141, code lost:
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c4, code lost:
        r2.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x005f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0180 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void parse() {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.mail.internet.MimeMultipart.parse():void");
    }

    @Override // javax.mail.Multipart
    public boolean removeBodyPart(BodyPart bodyPart) {
        parse();
        return super.removeBodyPart(bodyPart);
    }

    public synchronized void setPreamble(String str) {
        this.preamble = str;
    }

    public synchronized void setSubType(String str) {
        ContentType contentType = new ContentType(this.contentType);
        contentType.setSubType(str);
        this.contentType = contentType.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateHeaders() {
        for (int i10 = 0; i10 < this.parts.size(); i10++) {
            ((MimeBodyPart) this.parts.elementAt(i10)).updateHeaders();
        }
    }

    @Override // javax.mail.Multipart
    public synchronized void writeTo(OutputStream outputStream) {
        parse();
        String str = "--" + new ContentType(this.contentType).getParameter("boundary");
        LineOutputStream lineOutputStream = new LineOutputStream(outputStream);
        String str2 = this.preamble;
        if (str2 != null) {
            byte[] bytes = ASCIIUtility.getBytes(str2);
            lineOutputStream.write(bytes);
            if (bytes.length > 0 && bytes[bytes.length - 1] != 13 && bytes[bytes.length - 1] != 10) {
                lineOutputStream.writeln();
            }
        }
        for (int i10 = 0; i10 < this.parts.size(); i10++) {
            lineOutputStream.writeln(str);
            ((MimeBodyPart) this.parts.elementAt(i10)).writeTo(outputStream);
            lineOutputStream.writeln();
        }
        lineOutputStream.writeln(String.valueOf(str) + "--");
    }

    public MimeMultipart(String str) {
        this.ds = null;
        this.parsed = true;
        this.complete = true;
        this.preamble = null;
        String uniqueBoundaryValue = UniqueValue.getUniqueBoundaryValue();
        ContentType contentType = new ContentType("multipart", str, null);
        contentType.setParameter("boundary", uniqueBoundaryValue);
        this.contentType = contentType.toString();
    }

    protected MimeBodyPart createMimeBodyPart(InputStream inputStream) {
        return new MimeBodyPart(inputStream);
    }

    public synchronized BodyPart getBodyPart(String str) {
        parse();
        int count = getCount();
        for (int i10 = 0; i10 < count; i10++) {
            MimeBodyPart mimeBodyPart = (MimeBodyPart) getBodyPart(i10);
            String contentID = mimeBodyPart.getContentID();
            if (contentID != null && contentID.equals(str)) {
                return mimeBodyPart;
            }
        }
        return null;
    }

    @Override // javax.mail.Multipart
    public void removeBodyPart(int i10) {
        parse();
        super.removeBodyPart(i10);
    }

    @Override // javax.mail.Multipart
    public synchronized void addBodyPart(BodyPart bodyPart, int i10) {
        parse();
        super.addBodyPart(bodyPart, i10);
    }

    public MimeMultipart(DataSource dataSource) {
        this.ds = null;
        this.parsed = true;
        this.complete = true;
        this.preamble = null;
        if (dataSource instanceof MessageAware) {
            setParent(((MessageAware) dataSource).getMessageContext().getPart());
        }
        if (dataSource instanceof MultipartDataSource) {
            setMultipartDataSource((MultipartDataSource) dataSource);
            return;
        }
        this.parsed = false;
        this.ds = dataSource;
        this.contentType = dataSource.getContentType();
    }
}
