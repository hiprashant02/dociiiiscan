package ig;

import com.microsoft.identity.common.java.AuthenticationConstants;
import java.net.URL;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
/* compiled from: BaseAuthenticationProvider.java */
/* loaded from: classes4.dex */
public abstract class a implements b {

    /* renamed from: b  reason: collision with root package name */
    private static final HashSet<String> f45172b = new HashSet<>(Arrays.asList("graph.microsoft.com", "graph.microsoft.us", "dod-graph.microsoft.us", "graph.microsoft.de", "microsoftgraph.chinacloudapi.cn", "canary.graph.microsoft.com"));

    /* renamed from: a  reason: collision with root package name */
    private HashSet<String> f45173a;

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean b(URL url) {
        if (url != null) {
            String protocol = url.getProtocol();
            Locale locale = Locale.ROOT;
            if (protocol.toLowerCase(locale).equals(AuthenticationConstants.HTTPS_PROTOCOL_STRING)) {
                String lowerCase = url.getHost().toLowerCase(locale);
                HashSet<String> hashSet = this.f45173a;
                if (hashSet == null) {
                    hashSet = f45172b;
                }
                return hashSet.contains(lowerCase);
            }
            return false;
        }
        return false;
    }
}
