package com.box.androidsdk.content.requests;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.auth.BlockedIPErrorActivity;
import com.box.androidsdk.content.auth.c;
import com.box.androidsdk.content.models.BoxArray;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxObject;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxSharedLinkSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.sdk.android.R$string;
import com.google.api.client.http.UrlEncodedParser;
import com.ironsource.b9;
import com.ironsource.cc;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.Socket;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import zendesk.core.Constants;
/* loaded from: classes.dex */
public abstract class BoxRequest<T extends BoxObject, R extends BoxRequest<T, R>> implements Serializable {
    public static final String JSON_OBJECT = "json_object";
    protected LinkedHashMap<String, Object> mBodyMap;
    Class<T> mClazz;
    protected ContentTypes mContentType;
    protected LinkedHashMap<String, String> mHeaderMap;
    private String mIfMatchEtag;
    private String mIfNoneMatchEtag;
    protected transient v2.a mListener;
    protected HashMap<String, String> mQueryMap;
    transient b mRequestHandler;
    protected Methods mRequestMethod;
    protected String mRequestUrlString;
    protected boolean mRequiresSocket;
    protected BoxSession mSession;
    private transient WeakReference<c> mSocketFactoryRef;
    private String mStringBody;
    protected int mTimeout;

    /* loaded from: classes.dex */
    public enum ContentTypes {
        JSON("application/json"),
        URL_ENCODED(UrlEncodedParser.CONTENT_TYPE),
        JSON_PATCH("application/json-patch+json"),
        APPLICATION_OCTET_STREAM("application/octet-stream");
        
        private String mName;

        ContentTypes(String str) {
            this.mName = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.mName;
        }
    }

    /* loaded from: classes.dex */
    public enum Methods {
        GET,
        POST,
        PUT,
        DELETE,
        OPTIONS
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9387a;

        static {
            int[] iArr = new int[ContentTypes.values().length];
            f9387a = iArr;
            try {
                iArr[ContentTypes.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9387a[ContentTypes.URL_ENCODED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9387a[ContentTypes.JSON_PATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b<R extends BoxRequest> {

        /* renamed from: a  reason: collision with root package name */
        protected R f9388a;

        /* renamed from: b  reason: collision with root package name */
        protected int f9389b = 0;

        /* renamed from: c  reason: collision with root package name */
        private int f9390c = 0;

        public b(R r10) {
            this.f9388a = r10;
        }

        private boolean a(com.box.androidsdk.content.requests.b bVar) {
            if (bVar == null || bVar.c() != 401) {
                return false;
            }
            return true;
        }

        protected static int c(com.box.androidsdk.content.requests.b bVar, int i10) {
            String headerField = bVar.b().getHeaderField("Retry-After");
            if (!w2.g.f(headerField)) {
                try {
                    i10 = Integer.parseInt(headerField);
                } catch (NumberFormatException unused) {
                }
                if (i10 <= 0) {
                    i10 = 1;
                }
            }
            return i10 * 1000;
        }

        private boolean d(String str) {
            String str2;
            String[] split = str.split(b9.i.f23662b);
            if (split.length != 2 || (str2 = split[0]) == null || split[1] == null || !"error".equalsIgnoreCase(str2.trim()) || !"invalid_token".equalsIgnoreCase(split[1].replace("\"", "").trim())) {
                return false;
            }
            return true;
        }

        private boolean f(com.box.androidsdk.content.requests.b bVar) {
            if (bVar == null || 401 != bVar.c()) {
                return false;
            }
            String headerField = bVar.f9395a.getHeaderField("WWW-Authenticate");
            if (!w2.g.g(headerField)) {
                for (String str : headerField.split(SchemaConstants.SEPARATOR_COMMA)) {
                    if (d(str)) {
                        return true;
                    }
                }
            }
            return false;
        }

        protected void b(com.box.androidsdk.content.requests.b bVar) {
            try {
                bVar.b().disconnect();
            } catch (Exception e10) {
                w2.b.c("Interrupt disconnect", e10);
            }
            throw new BoxException("Thread interrupted request cancelled ", new InterruptedException());
        }

        public boolean e(com.box.androidsdk.content.requests.b bVar) {
            int c10 = bVar.c();
            if ((c10 >= 200 && c10 < 300) || c10 == 429) {
                return true;
            }
            return false;
        }

        public boolean g(BoxRequest boxRequest, com.box.androidsdk.content.requests.b bVar, BoxException boxException) {
            BoxException.ErrorType c10;
            BoxSession session = boxRequest.getSession();
            if (f(bVar)) {
                try {
                    q qVar = session.refresh().get();
                    if (qVar.c()) {
                        return true;
                    }
                    if (qVar.a() == null || !(qVar.a() instanceof BoxException.RefreshFailure)) {
                        return false;
                    }
                    throw ((BoxException.RefreshFailure) qVar.a());
                } catch (InterruptedException e10) {
                    w2.b.b("oauthRefresh", "Interrupted Exception", e10);
                } catch (ExecutionException e11) {
                    w2.b.b("oauthRefresh", "Interrupted Exception", e11);
                }
            } else if (a(bVar)) {
                BoxException.ErrorType c11 = boxException.c();
                if (!session.suppressesAuthErrorUIAfterLogin()) {
                    Context applicationContext = session.getApplicationContext();
                    if (c11 != BoxException.ErrorType.IP_BLOCKED && c11 != BoxException.ErrorType.LOCATION_BLOCKED) {
                        if (c11 == BoxException.ErrorType.TERMS_OF_SERVICE_REQUIRED) {
                            w2.g.o(applicationContext, R$string.boxsdk_error_terms_of_service, 1);
                        }
                        try {
                            if (this.f9390c > 4) {
                                String str = " Exceeded max refresh retries for " + boxRequest.getClass().getName() + " response code" + boxException.e() + " response " + bVar;
                                if (boxException.b() != null) {
                                    str = str + boxException.b().toJson();
                                }
                                w2.b.f("authFailed", str, boxException);
                                return false;
                            }
                            q qVar2 = session.refresh().get();
                            if (qVar2.c()) {
                                this.f9390c++;
                                return true;
                            } else if (qVar2.a() == null || !(qVar2.a() instanceof BoxException.RefreshFailure)) {
                                return false;
                            } else {
                                throw ((BoxException.RefreshFailure) qVar2.a());
                            }
                        } catch (InterruptedException e12) {
                            w2.b.b("oauthRefresh", "Interrupted Exception", e12);
                        } catch (ExecutionException e13) {
                            w2.b.b("oauthRefresh", "Interrupted Exception", e13);
                        }
                    } else {
                        Intent intent = new Intent(session.getApplicationContext(), BlockedIPErrorActivity.class);
                        intent.addFlags(268435456);
                        applicationContext.startActivity(intent);
                        return false;
                    }
                }
            } else if (bVar != null && bVar.c() == 403 && ((c10 = boxException.c()) == BoxException.ErrorType.IP_BLOCKED || c10 == BoxException.ErrorType.LOCATION_BLOCKED)) {
                Context applicationContext2 = session.getApplicationContext();
                Intent intent2 = new Intent(session.getApplicationContext(), BlockedIPErrorActivity.class);
                intent2.addFlags(268435456);
                applicationContext2.startActivity(intent2);
            }
            return false;
        }

        public <T extends BoxObject> T h(Class<T> cls, com.box.androidsdk.content.requests.b bVar) {
            if (bVar.c() == 429) {
                return (T) i(bVar);
            }
            if (Thread.currentThread().isInterrupted()) {
                b(bVar);
            }
            String a10 = bVar.a();
            T newInstance = cls.newInstance();
            if ((newInstance instanceof BoxJsonObject) && a10.contains(ContentTypes.JSON.toString())) {
                ((BoxJsonObject) newInstance).createFromJson(bVar.d());
            }
            return newInstance;
        }

        protected <T extends BoxObject> T i(com.box.androidsdk.content.requests.b bVar) {
            int i10 = this.f9389b;
            if (i10 < 1) {
                this.f9389b = i10 + 1;
                try {
                    Thread.sleep(c(bVar, ((int) (Math.random() * 10.0d)) + 20));
                    return (T) this.f9388a.send();
                } catch (InterruptedException e10) {
                    throw new BoxException(e10.getMessage(), e10);
                }
            }
            throw new BoxException.RateLimitAttemptsExceeded("Max attempts exceeded", this.f9389b, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends SSLSocketFactory {

        /* renamed from: a  reason: collision with root package name */
        public SSLSocketFactory f9391a;

        /* renamed from: b  reason: collision with root package name */
        private WeakReference<Socket> f9392b;

        public c(SSLSocketFactory sSLSocketFactory) {
            this.f9391a = sSLSocketFactory;
        }

        public Socket a() {
            WeakReference<Socket> weakReference = this.f9392b;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        Socket b(Socket socket) {
            this.f9392b = new WeakReference<>(socket);
            return socket;
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i10, boolean z10) {
            return b(this.f9391a.createSocket(socket, str, i10, z10));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.f9391a.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.f9391a.getDefaultCipherSuites();
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i10) {
            return b(this.f9391a.createSocket(str, i10));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
            return b(this.f9391a.createSocket(str, i10, inetAddress, i11));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i10) {
            return b(this.f9391a.createSocket(inetAddress, i10));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
            return b(this.f9391a.createSocket(inetAddress, i10, inetAddress2, i11));
        }
    }

    /* loaded from: classes.dex */
    public static class d extends c {

        /* renamed from: c  reason: collision with root package name */
        private final String[] f9393c;

        public d() {
            super(BoxRequest.access$000());
            this.f9393c = new String[]{"TLSv1.1", "TLSv1.2"};
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c
        public /* bridge */ /* synthetic */ Socket a() {
            return super.a();
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c
        Socket b(Socket socket) {
            if (socket instanceof SSLSocket) {
                ((SSLSocket) socket).setEnabledProtocols(this.f9393c);
            }
            return super.b(socket);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.SocketFactory
        public /* bridge */ /* synthetic */ Socket createSocket(String str, int i10) {
            return super.createSocket(str, i10);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.ssl.SSLSocketFactory
        public /* bridge */ /* synthetic */ String[] getDefaultCipherSuites() {
            return super.getDefaultCipherSuites();
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.ssl.SSLSocketFactory
        public /* bridge */ /* synthetic */ String[] getSupportedCipherSuites() {
            return super.getSupportedCipherSuites();
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.SocketFactory
        public /* bridge */ /* synthetic */ Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
            return super.createSocket(str, i10, inetAddress, i11);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.SocketFactory
        public /* bridge */ /* synthetic */ Socket createSocket(InetAddress inetAddress, int i10) {
            return super.createSocket(inetAddress, i10);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.SocketFactory
        public /* bridge */ /* synthetic */ Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
            return super.createSocket(inetAddress, i10, inetAddress2, i11);
        }

        @Override // com.box.androidsdk.content.requests.BoxRequest.c, javax.net.ssl.SSLSocketFactory
        public /* bridge */ /* synthetic */ Socket createSocket(Socket socket, String str, int i10, boolean z10) {
            return super.createSocket(socket, str, i10, z10);
        }
    }

    public BoxRequest(Class<T> cls, String str, BoxSession boxSession) {
        this.mQueryMap = new HashMap<>();
        this.mBodyMap = new LinkedHashMap<>();
        this.mHeaderMap = new LinkedHashMap<>();
        this.mContentType = ContentTypes.JSON;
        this.mRequiresSocket = false;
        this.mClazz = cls;
        this.mRequestUrlString = str;
        this.mSession = boxSession;
        setRequestHandler(new b(this));
    }

    static /* synthetic */ SSLSocketFactory access$000() {
        return getTLSFactory();
    }

    private void appendPairsToStringBuilder(StringBuilder sb2, HashMap<String, String> hashMap) {
        for (String str : hashMap.keySet()) {
            sb2.append(str);
            sb2.append(hashMap.get(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean areHashMapsSame(java.util.HashMap<java.lang.String, java.lang.String> r5, java.util.HashMap<java.lang.String, java.lang.String> r6) {
        /*
            r4 = this;
            int r0 = r5.size()
            int r1 = r6.size()
            r2 = 0
            if (r0 == r1) goto Lc
            return r2
        Lc:
            java.util.Set r0 = r5.keySet()
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = r6.containsKey(r1)
            if (r3 != 0) goto L27
            return r2
        L27:
            java.lang.Object r3 = r5.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r6.get(r1)
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L14
            return r2
        L38:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.requests.BoxRequest.areHashMapsSame(java.util.HashMap, java.util.HashMap):boolean");
    }

    private static SSLSocketFactory getTLSFactory() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            return sSLContext.getSocketFactory();
        } catch (Exception e10) {
            w2.b.c("Unable to create SSLContext", e10);
            return null;
        }
    }

    private T handleSendException(b bVar, com.box.androidsdk.content.requests.b bVar2, Exception exc) {
        if (exc instanceof BoxException) {
            BoxException boxException = (BoxException) exc;
            if (bVar.g(this, bVar2, boxException)) {
                return send();
            }
            throw boxException;
        }
        BoxException boxException2 = new BoxException("Couldn't connect to the Box API due to a network error.", exc);
        bVar.g(this, bVar2, boxException2);
        throw boxException2;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        this.mRequestHandler = new b(this);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.defaultWriteObject();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public URL buildUrl() {
        String createQuery = createQuery(this.mQueryMap);
        if (TextUtils.isEmpty(createQuery)) {
            return new URL(this.mRequestUrlString);
        }
        return new URL(String.format(Locale.ENGLISH, "%s?%s", this.mRequestUrlString, createQuery));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void createHeaderMap() {
        String a10;
        Locale locale;
        this.mHeaderMap.clear();
        c.h authInfo = this.mSession.getAuthInfo();
        if (authInfo == null) {
            a10 = null;
        } else {
            a10 = authInfo.a();
        }
        if (!w2.g.g(a10)) {
            this.mHeaderMap.put("Authorization", String.format(Locale.ENGLISH, Constants.AUTHORIZATION_BEARER_FORMAT, a10));
        }
        this.mHeaderMap.put(Constants.USER_AGENT_HEADER_KEY, this.mSession.getUserAgent());
        this.mHeaderMap.put("Accept-Encoding", "gzip");
        this.mHeaderMap.put("Accept-Charset", cc.N);
        ContentTypes contentTypes = this.mContentType;
        if (contentTypes != null) {
            this.mHeaderMap.put("Content-Type", contentTypes.toString());
        }
        String str = this.mIfMatchEtag;
        if (str != null) {
            this.mHeaderMap.put("If-Match", str);
        }
        String str2 = this.mIfNoneMatchEtag;
        if (str2 != null) {
            this.mHeaderMap.put("If-None-Match", str2);
        }
        BoxSession boxSession = this.mSession;
        if (boxSession instanceof BoxSharedLinkSession) {
            BoxSharedLinkSession boxSharedLinkSession = (BoxSharedLinkSession) boxSession;
            if (!TextUtils.isEmpty(boxSharedLinkSession.getSharedLink())) {
                String format = String.format(Locale.ENGLISH, "shared_link=%s", boxSharedLinkSession.getSharedLink());
                if (!TextUtils.isEmpty(boxSharedLinkSession.getPassword())) {
                    format = format + String.format(locale, "&shared_link_password=%s", boxSharedLinkSession.getPassword());
                }
                this.mHeaderMap.put("BoxApi", format);
            }
        }
    }

    protected com.box.androidsdk.content.requests.a createHttpRequest() {
        com.box.androidsdk.content.requests.a aVar = new com.box.androidsdk.content.requests.a(buildUrl(), this.mRequestMethod, null);
        setHeaders(aVar);
        setBody(aVar);
        return aVar;
    }

    protected String createQuery(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        String str = "%s=%s";
        boolean z10 = true;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append(String.format(Locale.ENGLISH, str, URLEncoder.encode(entry.getKey(), "UTF-8"), URLEncoder.encode(entry.getValue(), "UTF-8")));
            if (z10) {
                str = "&" + str;
                z10 = false;
            }
        }
        return sb2.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BoxRequest)) {
            return false;
        }
        BoxRequest boxRequest = (BoxRequest) obj;
        if (this.mRequestMethod != boxRequest.mRequestMethod || !this.mRequestUrlString.equals(boxRequest.mRequestUrlString) || !areHashMapsSame(this.mHeaderMap, boxRequest.mHeaderMap) || !areHashMapsSame(this.mQueryMap, boxRequest.mQueryMap)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getIfMatchEtag() {
        return this.mIfMatchEtag;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getIfNoneMatchEtag() {
        return this.mIfNoneMatchEtag;
    }

    public b getRequestHandler() {
        return this.mRequestHandler;
    }

    public BoxSession getSession() {
        return this.mSession;
    }

    protected Socket getSocket() {
        WeakReference<c> weakReference = this.mSocketFactoryRef;
        if (weakReference != null && weakReference.get() != null) {
            return this.mSocketFactoryRef.get().a();
        }
        return null;
    }

    public String getStringBody() {
        String str = this.mStringBody;
        if (str != null) {
            return str;
        }
        ContentTypes contentTypes = this.mContentType;
        if (contentTypes != null) {
            int i10 = a.f9387a[contentTypes.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        this.mStringBody = ((BoxArray) this.mBodyMap.get(JSON_OBJECT)).toJson();
                    }
                } else {
                    HashMap hashMap = new HashMap();
                    for (Map.Entry<String, Object> entry : this.mBodyMap.entrySet()) {
                        hashMap.put(entry.getKey(), (String) entry.getValue());
                    }
                    this.mStringBody = createQuery(hashMap);
                }
            } else {
                com.eclipsesource.json.d dVar = new com.eclipsesource.json.d();
                for (Map.Entry<String, Object> entry2 : this.mBodyMap.entrySet()) {
                    parseHashMapEntry(dVar, entry2);
                }
                this.mStringBody = dVar.toString();
            }
        }
        return this.mStringBody;
    }

    protected T handleSendForCachedResult() {
        com.box.androidsdk.content.f.a();
        throw new BoxException.CacheImplementationNotFound();
    }

    protected <R extends BoxRequest> com.box.androidsdk.content.g<T> handleToTaskForCachedResult() {
        com.box.androidsdk.content.f.a();
        throw new BoxException.CacheImplementationNotFound();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleUpdateCache(q<T> qVar) {
        com.box.androidsdk.content.f.a();
    }

    public int hashCode() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mRequestMethod);
        sb2.append(this.mRequestUrlString);
        appendPairsToStringBuilder(sb2, this.mHeaderMap);
        appendPairsToStringBuilder(sb2, this.mQueryMap);
        return sb2.toString().hashCode();
    }

    protected void importRequestContentMapsFrom(BoxRequest boxRequest) {
        this.mQueryMap = new HashMap<>(boxRequest.mQueryMap);
        this.mBodyMap = new LinkedHashMap<>(boxRequest.mBodyMap);
    }

    protected void logDebug(com.box.androidsdk.content.requests.b bVar) {
        try {
            logRequest();
            w2.b.d("BoxContentSdk", String.format(Locale.ENGLISH, "Response (%s):  %s", Integer.valueOf(bVar.c()), bVar.d()));
        } catch (Exception e10) {
            w2.b.c("logDebug", e10);
        }
    }

    protected void logRequest() {
        String str;
        try {
            str = buildUrl().toString();
        } catch (UnsupportedEncodingException | MalformedURLException unused) {
            str = null;
        }
        Locale locale = Locale.ENGLISH;
        w2.b.d("BoxContentSdk", String.format(locale, "Request (%s):  %s", this.mRequestMethod, str));
        w2.b.e("BoxContentSdk", "Request Header", this.mHeaderMap);
        ContentTypes contentTypes = this.mContentType;
        if (contentTypes != null) {
            int i10 = a.f9387a[contentTypes.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return;
                    }
                } else {
                    HashMap hashMap = new HashMap();
                    for (Map.Entry<String, Object> entry : this.mBodyMap.entrySet()) {
                        hashMap.put(entry.getKey(), (String) entry.getValue());
                    }
                    w2.b.e("BoxContentSdk", "Request Form Data", hashMap);
                    return;
                }
            }
            if (!w2.g.f(this.mStringBody)) {
                w2.b.d("BoxContentSdk", String.format(locale, "Request JSON:  %s", this.mStringBody));
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0096: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:55:0x0096 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected T onSend() {
        /*
            r6 = this;
            com.box.androidsdk.content.requests.BoxRequest$b r0 = r6.getRequestHandler()
            r1 = 0
            com.box.androidsdk.content.requests.a r2 = r6.createHttpRequest()     // Catch: java.lang.Throwable -> L63 com.box.androidsdk.content.BoxException -> L65 java.lang.IllegalAccessException -> L71 java.lang.InstantiationException -> L7d java.io.IOException -> L89
            java.net.HttpURLConnection r3 = r2.b()     // Catch: java.lang.Throwable -> L63 com.box.androidsdk.content.BoxException -> L65 java.lang.IllegalAccessException -> L71 java.lang.InstantiationException -> L7d java.io.IOException -> L89
            boolean r4 = r6.mRequiresSocket     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            if (r4 == 0) goto L2e
            boolean r4 = r3 instanceof javax.net.ssl.HttpsURLConnection     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            if (r4 == 0) goto L2e
            r4 = r3
            javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            javax.net.ssl.SSLSocketFactory r4 = r4.getSSLSocketFactory()     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            com.box.androidsdk.content.requests.BoxRequest$c r5 = new com.box.androidsdk.content.requests.BoxRequest$c     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r5.<init>(r4)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r4.<init>(r5)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r6.mSocketFactoryRef = r4     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r4 = r3
            javax.net.ssl.HttpsURLConnection r4 = (javax.net.ssl.HttpsURLConnection) r4     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r4.setSSLSocketFactory(r5)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
        L2e:
            int r4 = r6.mTimeout     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            if (r4 <= 0) goto L3a
            r3.setConnectTimeout(r4)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            int r4 = r6.mTimeout     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r3.setReadTimeout(r4)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
        L3a:
            com.box.androidsdk.content.requests.b r1 = r6.sendRequest(r2, r3)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            r6.logDebug(r1)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            boolean r2 = r0.e(r1)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            if (r2 == 0) goto L53
            java.lang.Class<T extends com.box.androidsdk.content.models.BoxObject> r2 = r6.mClazz     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            com.box.androidsdk.content.models.BoxObject r0 = r0.h(r2, r1)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            if (r3 == 0) goto L52
            r3.disconnect()
        L52:
            return r0
        L53:
            com.box.androidsdk.content.BoxException r2 = new com.box.androidsdk.content.BoxException     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            java.lang.String r4 = "An error occurred while sending the request"
            r2.<init>(r4, r1)     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
            throw r2     // Catch: com.box.androidsdk.content.BoxException -> L5b java.lang.IllegalAccessException -> L5d java.lang.InstantiationException -> L5f java.io.IOException -> L61 java.lang.Throwable -> L95
        L5b:
            r2 = move-exception
            goto L67
        L5d:
            r2 = move-exception
            goto L73
        L5f:
            r2 = move-exception
            goto L7f
        L61:
            r2 = move-exception
            goto L8b
        L63:
            r0 = move-exception
            goto L97
        L65:
            r2 = move-exception
            r3 = r1
        L67:
            com.box.androidsdk.content.models.BoxObject r0 = r6.handleSendException(r0, r1, r2)     // Catch: java.lang.Throwable -> L95
            if (r3 == 0) goto L70
            r3.disconnect()
        L70:
            return r0
        L71:
            r2 = move-exception
            r3 = r1
        L73:
            com.box.androidsdk.content.models.BoxObject r0 = r6.handleSendException(r0, r1, r2)     // Catch: java.lang.Throwable -> L95
            if (r3 == 0) goto L7c
            r3.disconnect()
        L7c:
            return r0
        L7d:
            r2 = move-exception
            r3 = r1
        L7f:
            com.box.androidsdk.content.models.BoxObject r0 = r6.handleSendException(r0, r1, r2)     // Catch: java.lang.Throwable -> L95
            if (r3 == 0) goto L88
            r3.disconnect()
        L88:
            return r0
        L89:
            r2 = move-exception
            r3 = r1
        L8b:
            com.box.androidsdk.content.models.BoxObject r0 = r6.handleSendException(r0, r1, r2)     // Catch: java.lang.Throwable -> L95
            if (r3 == 0) goto L94
            r3.disconnect()
        L94:
            return r0
        L95:
            r0 = move-exception
            r1 = r3
        L97:
            if (r1 == 0) goto L9c
            r1.disconnect()
        L9c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.box.androidsdk.content.requests.BoxRequest.onSend():com.box.androidsdk.content.models.BoxObject");
    }

    protected void parseHashMapEntry(com.eclipsesource.json.d dVar, Map.Entry<String, Object> entry) {
        Object value = entry.getValue();
        if (value instanceof BoxJsonObject) {
            dVar.x(entry.getKey(), parseJsonObject(value));
        } else if (value instanceof Double) {
            dVar.y(entry.getKey(), Double.toString(((Double) value).doubleValue()));
        } else if (!(value instanceof Enum) && !(value instanceof Boolean)) {
            if (value instanceof com.eclipsesource.json.a) {
                dVar.x(entry.getKey(), (com.eclipsesource.json.a) value);
            } else if (value instanceof Long) {
                dVar.x(entry.getKey(), com.eclipsesource.json.g.s(((Long) value).longValue()));
            } else if (value instanceof Integer) {
                dVar.x(entry.getKey(), com.eclipsesource.json.g.r(((Integer) value).intValue()));
            } else if (value instanceof Float) {
                dVar.x(entry.getKey(), com.eclipsesource.json.g.q(((Float) value).floatValue()));
            } else if (value instanceof String) {
                dVar.y(entry.getKey(), (String) value);
            } else {
                w2.b.c("Unable to parse value " + value, new RuntimeException("Invalid value"));
            }
        } else {
            dVar.y(entry.getKey(), value.toString());
        }
    }

    protected com.eclipsesource.json.g parseJsonObject(Object obj) {
        return com.eclipsesource.json.g.o(((BoxJsonObject) obj).toJson());
    }

    public final T send() {
        T t10 = null;
        try {
            e = null;
            t10 = onSend();
        } catch (Exception e10) {
            e = e10;
        }
        onSendCompleted(new q<>(t10, e, this));
        if (e != null) {
            if (e instanceof BoxException) {
                throw ((BoxException) e);
            }
            throw new BoxException("unexpected exception ", e);
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.box.androidsdk.content.requests.b sendRequest(com.box.androidsdk.content.requests.a aVar, HttpURLConnection httpURLConnection) {
        com.box.androidsdk.content.requests.b bVar = new com.box.androidsdk.content.requests.b(httpURLConnection);
        bVar.f();
        return bVar;
    }

    protected void setBody(com.box.androidsdk.content.requests.a aVar) {
        if (!this.mBodyMap.isEmpty()) {
            aVar.c(new ByteArrayInputStream(getStringBody().getBytes("UTF-8")));
        }
    }

    public R setContentType(ContentTypes contentTypes) {
        this.mContentType = contentTypes;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setHeaders(com.box.androidsdk.content.requests.a aVar) {
        createHeaderMap();
        for (Map.Entry<String, String> entry : this.mHeaderMap.entrySet()) {
            aVar.a(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public R setIfMatchEtag(String str) {
        this.mIfMatchEtag = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public R setIfNoneMatchEtag(String str) {
        this.mIfNoneMatchEtag = str;
        return this;
    }

    public R setRequestHandler(b bVar) {
        this.mRequestHandler = bVar;
        return this;
    }

    public R setTimeOut(int i10) {
        this.mTimeout = i10;
        return this;
    }

    public com.box.androidsdk.content.g<T> toTask() {
        return new com.box.androidsdk.content.g<>(this.mClazz, this);
    }

    protected BoxRequest(BoxRequest boxRequest) {
        this.mQueryMap = new HashMap<>();
        this.mBodyMap = new LinkedHashMap<>();
        this.mHeaderMap = new LinkedHashMap<>();
        this.mContentType = ContentTypes.JSON;
        this.mRequiresSocket = false;
        this.mSession = boxRequest.getSession();
        this.mClazz = boxRequest.mClazz;
        this.mRequestHandler = boxRequest.getRequestHandler();
        this.mRequestMethod = boxRequest.mRequestMethod;
        this.mContentType = boxRequest.mContentType;
        this.mIfMatchEtag = boxRequest.getIfMatchEtag();
        this.mRequestUrlString = boxRequest.mRequestUrlString;
        this.mIfNoneMatchEtag = boxRequest.getIfNoneMatchEtag();
        this.mTimeout = boxRequest.mTimeout;
        this.mStringBody = boxRequest.mStringBody;
        importRequestContentMapsFrom(boxRequest);
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Lcom/box/androidsdk/content/requests/BoxRequest;>()TT; */
    private BoxRequest getCacheableRequest() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onSendCompleted(q<T> qVar) {
    }
}
