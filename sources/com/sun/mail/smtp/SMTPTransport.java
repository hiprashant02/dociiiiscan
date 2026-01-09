package com.sun.mail.smtp;

import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.net.HttpConstants;
import com.sun.mail.util.ASCIIUtility;
import com.sun.mail.util.LineInputStream;
import com.sun.mail.util.SocketFetcher;
import com.sun.mail.util.TraceInputStream;
import com.sun.mail.util.TraceOutputStream;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.StringReader;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.Vector;
import javax.mail.Address;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.URLName;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimePart;
import javax.mail.internet.ParseException;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes3.dex */
public class SMTPTransport extends Transport {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String UNKNOWN = "UNKNOWN";
    private Address[] addresses;
    private SMTPOutputStream dataStream;
    private int defaultPort;
    private MessagingException exception;
    private Hashtable extMap;
    private Address[] invalidAddr;
    private boolean isSSL;
    private int lastReturnCode;
    private String lastServerResponse;
    private LineInputStream lineInputStream;
    private String localHostName;
    private DigestMD5 md5support;
    private MimeMessage message;
    private String name;
    private PrintStream out;
    private boolean quitWait;
    private boolean reportSuccess;
    private String saslRealm;
    private boolean sendPartiallyFailed;
    private BufferedInputStream serverInput;
    private OutputStream serverOutput;
    private Socket serverSocket;
    private boolean useRset;
    private boolean useStartTLS;
    private Address[] validSentAddr;
    private Address[] validUnsentAddr;
    private static final String[] ignoreList = {"Bcc", HttpConstants.HeaderField.CONTENT_LENGTH};
    private static final byte[] CRLF = {13, 10};
    private static char[] hexchar = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public SMTPTransport(Session session, URLName uRLName) {
        this(session, uRLName, "smtp", 25, false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.OutputStream, java.net.Socket, java.io.BufferedInputStream, com.sun.mail.util.LineInputStream] */
    private void closeConnection() {
        try {
            try {
                Socket socket = this.serverSocket;
                if (socket != null) {
                    socket.close();
                }
            } catch (IOException e10) {
                throw new MessagingException("Server Close Failed", e10);
            }
        } finally {
            this.serverSocket = null;
            this.serverOutput = null;
            this.serverInput = null;
            this.lineInputStream = null;
            if (super.isConnected()) {
                super.close();
            }
        }
    }

    private boolean convertTo8Bit(MimePart mimePart) {
        boolean z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        try {
            if (mimePart.isMimeType("text/*")) {
                String encoding = mimePart.getEncoding();
                if (encoding != null && ((encoding.equalsIgnoreCase("quoted-printable") || encoding.equalsIgnoreCase("base64")) && is8Bit(mimePart.getInputStream()))) {
                    mimePart.setContent(mimePart.getContent(), mimePart.getContentType());
                    mimePart.setHeader("Content-Transfer-Encoding", "8bit");
                    z10 = true;
                }
            } else if (mimePart.isMimeType("multipart/*")) {
                MimeMultipart mimeMultipart = (MimeMultipart) mimePart.getContent();
                int count = mimeMultipart.getCount();
                boolean z11 = false;
                for (int i10 = 0; i10 < count; i10++) {
                    try {
                        if (convertTo8Bit((MimePart) mimeMultipart.getBodyPart(i10))) {
                            z11 = true;
                        }
                    } catch (IOException | MessagingException unused) {
                    }
                }
                z10 = z11;
            }
        } catch (IOException | MessagingException unused2) {
        }
        return z10;
    }

    private void expandGroups() {
        Vector vector = null;
        int i10 = 0;
        while (true) {
            Address[] addressArr = this.addresses;
            if (i10 >= addressArr.length) {
                break;
            }
            InternetAddress internetAddress = (InternetAddress) addressArr[i10];
            if (internetAddress.isGroup()) {
                if (vector == null) {
                    Vector vector2 = new Vector();
                    for (int i11 = 0; i11 < i10; i11++) {
                        vector2.addElement(this.addresses[i11]);
                    }
                    vector = vector2;
                }
                try {
                    InternetAddress[] group = internetAddress.getGroup(true);
                    if (group != null) {
                        for (InternetAddress internetAddress2 : group) {
                            vector.addElement(internetAddress2);
                        }
                    } else {
                        vector.addElement(internetAddress);
                    }
                } catch (ParseException unused) {
                    vector.addElement(internetAddress);
                }
            } else if (vector != null) {
                vector.addElement(internetAddress);
            }
            i10++;
        }
        if (vector != null) {
            InternetAddress[] internetAddressArr = new InternetAddress[vector.size()];
            vector.copyInto(internetAddressArr);
            this.addresses = internetAddressArr;
        }
    }

    private synchronized DigestMD5 getMD5() {
        PrintStream printStream;
        if (this.md5support == null) {
            if (this.debug) {
                printStream = this.out;
            } else {
                printStream = null;
            }
            this.md5support = new DigestMD5(printStream);
        }
        return this.md5support;
    }

    private void initStreams() {
        boolean z10;
        Properties properties = this.session.getProperties();
        PrintStream debugOut = this.session.getDebugOut();
        boolean debug = this.session.getDebug();
        String property = properties.getProperty("mail.debug.quote");
        if (property != null && property.equalsIgnoreCase("true")) {
            z10 = true;
        } else {
            z10 = false;
        }
        TraceInputStream traceInputStream = new TraceInputStream(this.serverSocket.getInputStream(), debugOut);
        traceInputStream.setTrace(debug);
        traceInputStream.setQuote(z10);
        TraceOutputStream traceOutputStream = new TraceOutputStream(this.serverSocket.getOutputStream(), debugOut);
        traceOutputStream.setTrace(debug);
        traceOutputStream.setQuote(z10);
        this.serverOutput = new BufferedOutputStream(traceOutputStream);
        this.serverInput = new BufferedInputStream(traceInputStream);
        this.lineInputStream = new LineInputStream(this.serverInput);
    }

    private boolean is8Bit(InputStream inputStream) {
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            try {
                int read = inputStream.read();
                if (read < 0) {
                    if (this.debug && z10) {
                        this.out.println("DEBUG SMTP: found an 8bit part");
                    }
                    return z10;
                }
                int i11 = read & LoaderCallbackInterface.INIT_FAILED;
                if (i11 != 13 && i11 != 10) {
                    if (i11 == 0 || (i10 = i10 + 1) > 998) {
                        return false;
                    }
                } else {
                    i10 = 0;
                }
                if (i11 > 127) {
                    z10 = true;
                }
            } catch (IOException unused) {
                return false;
            }
        }
    }

    private boolean isNotLastLine(String str) {
        if (str != null && str.length() >= 4 && str.charAt(3) == '-') {
            return true;
        }
        return false;
    }

    private void issueSendCommand(String str, int i10) {
        int length;
        int length2;
        sendCommand(str);
        int readServerResponse = readServerResponse();
        if (readServerResponse != i10) {
            Address[] addressArr = this.validSentAddr;
            if (addressArr == null) {
                length = 0;
            } else {
                length = addressArr.length;
            }
            Address[] addressArr2 = this.validUnsentAddr;
            if (addressArr2 == null) {
                length2 = 0;
            } else {
                length2 = addressArr2.length;
            }
            Address[] addressArr3 = new Address[length + length2];
            if (length > 0) {
                System.arraycopy(addressArr, 0, addressArr3, 0, length);
            }
            if (length2 > 0) {
                System.arraycopy(this.validUnsentAddr, 0, addressArr3, length, length2);
            }
            this.validSentAddr = null;
            this.validUnsentAddr = addressArr3;
            if (this.debug) {
                this.out.println("DEBUG SMTP: got response code " + readServerResponse + ", with response: " + this.lastServerResponse);
            }
            String str2 = this.lastServerResponse;
            int i11 = this.lastReturnCode;
            if (this.serverSocket != null) {
                issueCommand("RSET", IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
            }
            this.lastServerResponse = str2;
            this.lastReturnCode = i11;
            throw new SMTPSendFailedException(str, readServerResponse, this.lastServerResponse, this.exception, this.validSentAddr, this.validUnsentAddr, this.invalidAddr);
        }
    }

    private String normalizeAddress(String str) {
        if (!str.startsWith("<") && !str.endsWith(">")) {
            return "<" + str + ">";
        }
        return str;
    }

    private void openServer(String str, int i10) {
        if (this.debug) {
            PrintStream printStream = this.out;
            printStream.println("DEBUG SMTP: trying to connect to host \"" + str + "\", port " + i10 + ", isSSL " + this.isSSL);
        }
        try {
            Properties properties = this.session.getProperties();
            Socket socket = SocketFetcher.getSocket(str, i10, properties, "mail." + this.name, this.isSSL);
            this.serverSocket = socket;
            int port = socket.getPort();
            initStreams();
            int readServerResponse = readServerResponse();
            if (readServerResponse != 220) {
                this.serverSocket.close();
                this.serverSocket = null;
                this.serverOutput = null;
                this.serverInput = null;
                this.lineInputStream = null;
                if (this.debug) {
                    PrintStream printStream2 = this.out;
                    printStream2.println("DEBUG SMTP: could not connect to host \"" + str + "\", port: " + port + ", response: " + readServerResponse + "\n");
                }
                throw new MessagingException("Could not connect to SMTP host: " + str + ", port: " + port + ", response: " + readServerResponse);
            } else if (this.debug) {
                PrintStream printStream3 = this.out;
                printStream3.println("DEBUG SMTP: connected to host \"" + str + "\", port: " + port + "\n");
            }
        } catch (UnknownHostException e10) {
            throw new MessagingException("Unknown SMTP host: " + str, e10);
        } catch (IOException e11) {
            throw new MessagingException("Could not connect to SMTP host: " + str + ", port: " + i10, e11);
        }
    }

    protected static String xtext(String str) {
        StringBuffer stringBuffer = null;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            if (charAt < 128) {
                if (charAt >= '!' && charAt <= '~' && charAt != '+' && charAt != '=') {
                    if (stringBuffer != null) {
                        stringBuffer.append(charAt);
                    }
                } else {
                    if (stringBuffer == null) {
                        stringBuffer = new StringBuffer(str.length() + 4);
                        stringBuffer.append(str.substring(0, i10));
                    }
                    stringBuffer.append('+');
                    stringBuffer.append(hexchar[(charAt & 240) >> 4]);
                    stringBuffer.append(hexchar[charAt & 15]);
                }
            } else {
                throw new IllegalArgumentException("Non-ASCII character in SMTP submitter: " + str);
            }
        }
        if (stringBuffer != null) {
            return stringBuffer.toString();
        }
        return str;
    }

    protected void checkConnected() {
        if (super.isConnected()) {
            return;
        }
        throw new IllegalStateException("Not connected");
    }

    @Override // javax.mail.Service
    public synchronized void close() {
        int readServerResponse;
        if (!super.isConnected()) {
            return;
        }
        if (this.serverSocket != null) {
            sendCommand("QUIT");
            if (this.quitWait && (readServerResponse = readServerResponse()) != 221 && readServerResponse != -1) {
                PrintStream printStream = this.out;
                printStream.println("DEBUG SMTP: QUIT failed with " + readServerResponse);
            }
        }
        closeConnection();
    }

    public synchronized void connect(Socket socket) {
        this.serverSocket = socket;
        super.connect();
    }

    protected OutputStream data() {
        issueSendCommand("DATA", 354);
        SMTPOutputStream sMTPOutputStream = new SMTPOutputStream(this.serverOutput);
        this.dataStream = sMTPOutputStream;
        return sMTPOutputStream;
    }

    protected boolean ehlo(String str) {
        String str2;
        if (str != null) {
            str2 = "EHLO " + str;
        } else {
            str2 = "EHLO";
        }
        sendCommand(str2);
        int readServerResponse = readServerResponse();
        if (readServerResponse == 250) {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(this.lastServerResponse));
            this.extMap = new Hashtable();
            boolean z10 = true;
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else if (z10) {
                        z10 = false;
                    } else if (readLine.length() >= 5) {
                        String substring = readLine.substring(4);
                        int indexOf = substring.indexOf(32);
                        String str3 = "";
                        if (indexOf > 0) {
                            str3 = substring.substring(indexOf + 1);
                            substring = substring.substring(0, indexOf);
                        }
                        if (this.debug) {
                            this.out.println("DEBUG SMTP: Found extension \"" + substring + "\", arg \"" + str3 + "\"");
                        }
                        this.extMap.put(substring.toUpperCase(Locale.ENGLISH), str3);
                    }
                } catch (IOException unused) {
                }
            }
        }
        if (readServerResponse == 250) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // javax.mail.Service
    public void finalize() {
        super.finalize();
        try {
            closeConnection();
        } catch (MessagingException unused) {
        }
    }

    protected void finishData() {
        this.dataStream.ensureAtBOL();
        issueSendCommand(".", IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
    }

    public String getExtensionParameter(String str) {
        Hashtable hashtable = this.extMap;
        if (hashtable == null) {
            return null;
        }
        return (String) hashtable.get(str.toUpperCase(Locale.ENGLISH));
    }

    public synchronized int getLastReturnCode() {
        return this.lastReturnCode;
    }

    public synchronized String getLastServerResponse() {
        return this.lastServerResponse;
    }

    public synchronized String getLocalHost() {
        try {
            String str = this.localHostName;
            if (str == null || str.length() <= 0) {
                Session session = this.session;
                this.localHostName = session.getProperty("mail." + this.name + ".localhost");
            }
            String str2 = this.localHostName;
            if (str2 == null || str2.length() <= 0) {
                Session session2 = this.session;
                this.localHostName = session2.getProperty("mail." + this.name + ".localaddress");
            }
            String str3 = this.localHostName;
            if (str3 == null || str3.length() <= 0) {
                InetAddress localHost = InetAddress.getLocalHost();
                String hostName = localHost.getHostName();
                this.localHostName = hostName;
                if (hostName == null) {
                    this.localHostName = b9.i.f23666d + localHost.getHostAddress() + b9.i.f23668e;
                }
            }
        } catch (UnknownHostException unused) {
        }
        return this.localHostName;
    }

    public synchronized boolean getReportSuccess() {
        return this.reportSuccess;
    }

    public synchronized String getSASLRealm() {
        if (this.saslRealm == UNKNOWN) {
            Session session = this.session;
            String property = session.getProperty("mail." + this.name + ".sasl.realm");
            this.saslRealm = property;
            if (property == null) {
                Session session2 = this.session;
                this.saslRealm = session2.getProperty("mail." + this.name + ".saslrealm");
            }
        }
        return this.saslRealm;
    }

    public synchronized boolean getStartTLS() {
        return this.useStartTLS;
    }

    public synchronized boolean getUseRset() {
        return this.useRset;
    }

    protected void helo(String str) {
        if (str != null) {
            issueCommand("HELO " + str, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
            return;
        }
        issueCommand("HELO", IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
    }

    @Override // javax.mail.Service
    public synchronized boolean isConnected() {
        if (!super.isConnected()) {
            return false;
        }
        try {
            try {
                if (this.useRset) {
                    sendCommand("RSET");
                } else {
                    sendCommand("NOOP");
                }
                int readServerResponse = readServerResponse();
                if (readServerResponse >= 0 && readServerResponse != 421) {
                    return true;
                }
                try {
                    closeConnection();
                } catch (MessagingException unused) {
                }
                return false;
            } catch (Exception unused2) {
                closeConnection();
                return false;
            }
        } catch (MessagingException unused3) {
            return false;
        }
    }

    public synchronized void issueCommand(String str, int i10) {
        sendCommand(str);
        if (readServerResponse() != i10) {
            throw new MessagingException(this.lastServerResponse);
        }
    }

    protected void mailFrom() {
        String str;
        InternetAddress localAddress;
        Address[] from;
        String str2;
        String str3;
        MimeMessage mimeMessage = this.message;
        String str4 = null;
        if (mimeMessage instanceof SMTPMessage) {
            str = ((SMTPMessage) mimeMessage).getEnvelopeFrom();
        } else {
            str = null;
        }
        if (str == null || str.length() <= 0) {
            str = this.session.getProperty("mail." + this.name + ".from");
        }
        if (str == null || str.length() <= 0) {
            MimeMessage mimeMessage2 = this.message;
            if (mimeMessage2 != null && (from = mimeMessage2.getFrom()) != null && from.length > 0) {
                localAddress = from[0];
            } else {
                localAddress = InternetAddress.getLocalAddress(this.session);
            }
            if (localAddress != null) {
                str = localAddress.getAddress();
            } else {
                throw new MessagingException("can't determine local email address");
            }
        }
        String str5 = "MAIL FROM:" + normalizeAddress(str);
        if (supportsExtension("DSN")) {
            MimeMessage mimeMessage3 = this.message;
            if (mimeMessage3 instanceof SMTPMessage) {
                str3 = ((SMTPMessage) mimeMessage3).getDSNRet();
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str3 = this.session.getProperty("mail." + this.name + ".dsn.ret");
            }
            if (str3 != null) {
                str5 = String.valueOf(str5) + " RET=" + str3;
            }
        }
        if (supportsExtension("AUTH")) {
            MimeMessage mimeMessage4 = this.message;
            if (mimeMessage4 instanceof SMTPMessage) {
                str2 = ((SMTPMessage) mimeMessage4).getSubmitter();
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = this.session.getProperty("mail." + this.name + ".submitter");
            }
            if (str2 != null) {
                try {
                    str5 = String.valueOf(str5) + " AUTH=" + xtext(str2);
                } catch (IllegalArgumentException e10) {
                    if (this.debug) {
                        this.out.println("DEBUG SMTP: ignoring invalid submitter: " + str2 + ", Exception: " + e10);
                    }
                }
            }
        }
        MimeMessage mimeMessage5 = this.message;
        if (mimeMessage5 instanceof SMTPMessage) {
            str4 = ((SMTPMessage) mimeMessage5).getMailExtension();
        }
        if (str4 == null) {
            str4 = this.session.getProperty("mail." + this.name + ".mailextension");
        }
        if (str4 != null && str4.length() > 0) {
            str5 = String.valueOf(str5) + TokenAuthenticationScheme.SCHEME_DELIMITER + str4;
        }
        issueSendCommand(str5, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01e1  */
    @Override // javax.mail.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean protocolConnect(java.lang.String r15, int r16, java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.smtp.SMTPTransport.protocolConnect(java.lang.String, int, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00a1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void rcptTo() {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.smtp.SMTPTransport.rcptTo():void");
    }

    protected int readServerResponse() {
        String readLine;
        int i10;
        StringBuffer stringBuffer = new StringBuffer(100);
        do {
            try {
                readLine = this.lineInputStream.readLine();
                if (readLine == null) {
                    String stringBuffer2 = stringBuffer.toString();
                    if (stringBuffer2.length() == 0) {
                        stringBuffer2 = "[EOF]";
                    }
                    this.lastServerResponse = stringBuffer2;
                    this.lastReturnCode = -1;
                    if (this.debug) {
                        this.out.println("DEBUG SMTP: EOF: " + stringBuffer2);
                    }
                    return -1;
                }
                stringBuffer.append(readLine);
                stringBuffer.append("\n");
            } catch (IOException e10) {
                if (this.debug) {
                    this.out.println("DEBUG SMTP: exception reading response: " + e10);
                }
                this.lastServerResponse = "";
                this.lastReturnCode = 0;
                throw new MessagingException("Exception reading response", e10);
            }
        } while (isNotLastLine(readLine));
        String stringBuffer3 = stringBuffer.toString();
        if (stringBuffer3 != null && stringBuffer3.length() >= 3) {
            try {
                try {
                    try {
                        i10 = Integer.parseInt(stringBuffer3.substring(0, 3));
                    } catch (MessagingException e11) {
                        if (this.debug) {
                            e11.printStackTrace(this.out);
                        }
                    }
                } catch (MessagingException e12) {
                    if (this.debug) {
                        e12.printStackTrace(this.out);
                    }
                }
            } catch (NumberFormatException unused) {
                close();
            } catch (StringIndexOutOfBoundsException unused2) {
                close();
            }
            if (i10 == -1 && this.debug) {
                this.out.println("DEBUG SMTP: bad server response: " + stringBuffer3);
            }
            this.lastServerResponse = stringBuffer3;
            this.lastReturnCode = i10;
            return i10;
        }
        i10 = -1;
        if (i10 == -1) {
            this.out.println("DEBUG SMTP: bad server response: " + stringBuffer3);
        }
        this.lastServerResponse = stringBuffer3;
        this.lastReturnCode = i10;
        return i10;
    }

    protected void sendCommand(String str) {
        sendCommand(ASCIIUtility.getBytes(str));
    }

    @Override // javax.mail.Transport
    public synchronized void sendMessage(Message message, Address[] addressArr) {
        boolean z10;
        checkConnected();
        if (!(message instanceof MimeMessage)) {
            if (this.debug) {
                this.out.println("DEBUG SMTP: Can only send RFC822 msgs");
            }
            throw new MessagingException("SMTP can only send RFC822 messages");
        }
        for (int i10 = 0; i10 < addressArr.length; i10++) {
            if (!(addressArr[i10] instanceof InternetAddress)) {
                throw new MessagingException(addressArr[i10] + " is not an InternetAddress");
            }
        }
        this.message = (MimeMessage) message;
        this.addresses = addressArr;
        this.validUnsentAddr = addressArr;
        expandGroups();
        if (message instanceof SMTPMessage) {
            z10 = ((SMTPMessage) message).getAllow8bitMIME();
        } else {
            z10 = false;
        }
        if (!z10) {
            String property = this.session.getProperty("mail." + this.name + ".allow8bitmime");
            if (property != null && property.equalsIgnoreCase("true")) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (this.debug) {
            this.out.println("DEBUG SMTP: use8bit " + z10);
        }
        if (z10 && supportsExtension("8BITMIME") && convertTo8Bit(this.message)) {
            try {
                this.message.saveChanges();
            } catch (MessagingException unused) {
            }
        }
        try {
            mailFrom();
            rcptTo();
            this.message.writeTo(data(), ignoreList);
            finishData();
            if (this.sendPartiallyFailed) {
                if (this.debug) {
                    this.out.println("DEBUG SMTP: Sending partially failed because of invalid destination addresses");
                }
                notifyTransportListeners(3, this.validSentAddr, this.validUnsentAddr, this.invalidAddr, this.message);
                throw new SMTPSendFailedException(".", this.lastReturnCode, this.lastServerResponse, this.exception, this.validSentAddr, this.validUnsentAddr, this.invalidAddr);
            }
            notifyTransportListeners(1, this.validSentAddr, this.validUnsentAddr, this.invalidAddr, this.message);
            this.invalidAddr = null;
            this.validUnsentAddr = null;
            this.validSentAddr = null;
            this.addresses = null;
            this.message = null;
            this.exception = null;
            this.sendPartiallyFailed = false;
        } catch (IOException e10) {
            if (this.debug) {
                e10.printStackTrace(this.out);
            }
            try {
                closeConnection();
            } catch (MessagingException unused2) {
            }
            notifyTransportListeners(2, this.validSentAddr, this.validUnsentAddr, this.invalidAddr, this.message);
            throw new MessagingException("IOException while sending message", e10);
        } catch (MessagingException e11) {
            if (this.debug) {
                e11.printStackTrace(this.out);
            }
            notifyTransportListeners(2, this.validSentAddr, this.validUnsentAddr, this.invalidAddr, this.message);
            throw e11;
        }
    }

    public synchronized void setLocalHost(String str) {
        this.localHostName = str;
    }

    public synchronized void setReportSuccess(boolean z10) {
        this.reportSuccess = z10;
    }

    public synchronized void setSASLRealm(String str) {
        this.saslRealm = str;
    }

    public synchronized void setStartTLS(boolean z10) {
        this.useStartTLS = z10;
    }

    public synchronized void setUseRset(boolean z10) {
        this.useRset = z10;
    }

    public synchronized int simpleCommand(String str) {
        sendCommand(str);
        return readServerResponse();
    }

    protected void startTLS() {
        issueCommand("STARTTLS", Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE);
        try {
            Socket socket = this.serverSocket;
            Properties properties = this.session.getProperties();
            this.serverSocket = SocketFetcher.startTLS(socket, properties, "mail." + this.name);
            initStreams();
        } catch (IOException e10) {
            closeConnection();
            throw new MessagingException("Could not convert socket to TLS", e10);
        }
    }

    protected boolean supportsAuthentication(String str) {
        String str2;
        Hashtable hashtable = this.extMap;
        if (hashtable == null || (str2 = (String) hashtable.get("AUTH")) == null) {
            return false;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str2);
        while (stringTokenizer.hasMoreTokens()) {
            if (stringTokenizer.nextToken().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean supportsExtension(String str) {
        Hashtable hashtable = this.extMap;
        if (hashtable != null && hashtable.get(str.toUpperCase(Locale.ENGLISH)) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SMTPTransport(Session session, URLName uRLName, String str, int i10, boolean z10) {
        super(session, uRLName);
        this.name = "smtp";
        this.defaultPort = 25;
        boolean z11 = false;
        this.isSSL = false;
        this.sendPartiallyFailed = false;
        this.quitWait = false;
        this.saslRealm = UNKNOWN;
        str = uRLName != null ? uRLName.getProtocol() : str;
        this.name = str;
        this.defaultPort = i10;
        this.isSSL = z10;
        this.out = session.getDebugOut();
        String property = session.getProperty("mail." + str + ".quitwait");
        this.quitWait = property == null || property.equalsIgnoreCase("true");
        String property2 = session.getProperty("mail." + str + ".reportsuccess");
        this.reportSuccess = property2 != null && property2.equalsIgnoreCase("true");
        String property3 = session.getProperty("mail." + str + ".starttls.enable");
        this.useStartTLS = property3 != null && property3.equalsIgnoreCase("true");
        String property4 = session.getProperty("mail." + str + ".userset");
        if (property4 != null && property4.equalsIgnoreCase("true")) {
            z11 = true;
        }
        this.useRset = z11;
    }

    private void sendCommand(byte[] bArr) {
        try {
            this.serverOutput.write(bArr);
            this.serverOutput.write(CRLF);
            this.serverOutput.flush();
        } catch (IOException e10) {
            throw new MessagingException("Can't send command to SMTP host", e10);
        }
    }

    protected int simpleCommand(byte[] bArr) {
        sendCommand(bArr);
        return readServerResponse();
    }

    private void openServer() {
        try {
            int port = this.serverSocket.getPort();
            String hostName = this.serverSocket.getInetAddress().getHostName();
            if (this.debug) {
                PrintStream printStream = this.out;
                printStream.println("DEBUG SMTP: starting protocol to host \"" + hostName + "\", port " + port);
            }
            initStreams();
            int readServerResponse = readServerResponse();
            if (readServerResponse != 220) {
                this.serverSocket.close();
                this.serverSocket = null;
                this.serverOutput = null;
                this.serverInput = null;
                this.lineInputStream = null;
                if (this.debug) {
                    PrintStream printStream2 = this.out;
                    printStream2.println("DEBUG SMTP: got bad greeting from host \"" + hostName + "\", port: " + port + ", response: " + readServerResponse + "\n");
                }
                throw new MessagingException("Got bad greeting from SMTP host: " + hostName + ", port: " + port + ", response: " + readServerResponse);
            } else if (this.debug) {
                PrintStream printStream3 = this.out;
                printStream3.println("DEBUG SMTP: protocol started to host \"" + hostName + "\", port: " + port + "\n");
            }
        } catch (IOException e10) {
            throw new MessagingException("Could not start protocol to SMTP host: " + UNKNOWN + ", port: -1", e10);
        }
    }
}
