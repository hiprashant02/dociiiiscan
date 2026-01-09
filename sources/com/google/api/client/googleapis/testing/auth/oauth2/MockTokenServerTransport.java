package com.google.api.client.googleapis.testing.auth.oauth2;

import com.google.api.client.googleapis.auth.oauth2.GoogleOAuthConstants;
import com.google.api.client.googleapis.testing.TestUtils;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.json.GenericJson;
import com.google.api.client.json.Json;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.json.webtoken.JsonWebSignature;
import com.google.api.client.testing.http.MockHttpTransport;
import com.google.api.client.testing.http.MockLowLevelHttpRequest;
import com.google.api.client.testing.http.MockLowLevelHttpResponse;
import com.google.api.client.util.Beta;
import com.microsoft.identity.common.java.jwt.AbstractJwtRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
@Beta
/* loaded from: classes3.dex */
public class MockTokenServerTransport extends MockHttpTransport {
    static final String EXPECTED_GRANT_TYPE = "urn:ietf:params:oauth:grant-type:jwt-bearer";
    static final JsonFactory JSON_FACTORY = new JacksonFactory();
    Map<String, String> clients;
    Map<String, String> refreshTokens;
    Map<String, String> serviceAccounts;
    final String tokenServerUrl;

    /* renamed from: com.google.api.client.googleapis.testing.auth.oauth2.MockTokenServerTransport$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends MockLowLevelHttpRequest {
        AnonymousClass1(String str) {
            super(str);
        }

        @Override // com.google.api.client.testing.http.MockLowLevelHttpRequest, com.google.api.client.http.LowLevelHttpRequest
        public LowLevelHttpResponse execute() {
            String str;
            Map<String, String> parseQuery = TestUtils.parseQuery(getContentAsString());
            String str2 = parseQuery.get("client_id");
            if (str2 != null) {
                if (MockTokenServerTransport.this.clients.containsKey(str2)) {
                    String str3 = parseQuery.get("client_secret");
                    String str4 = MockTokenServerTransport.this.clients.get(str2);
                    if (str3 != null && str3.equals(str4)) {
                        String str5 = parseQuery.get("refresh_token");
                        if (MockTokenServerTransport.this.refreshTokens.containsKey(str5)) {
                            str = MockTokenServerTransport.this.refreshTokens.get(str5);
                        } else {
                            throw new IOException("Refresh Token not found.");
                        }
                    } else {
                        throw new IOException("Client secret not found.");
                    }
                } else {
                    throw new IOException("Client ID not found.");
                }
            } else if (parseQuery.containsKey("grant_type")) {
                if ("urn:ietf:params:oauth:grant-type:jwt-bearer".equals(parseQuery.get("grant_type"))) {
                    JsonWebSignature parse = JsonWebSignature.parse(MockTokenServerTransport.JSON_FACTORY, parseQuery.get(AbstractJwtRequest.ClaimNames.ASSERTION));
                    String issuer = parse.getPayload().getIssuer();
                    if (MockTokenServerTransport.this.serviceAccounts.containsKey(issuer)) {
                        String str6 = MockTokenServerTransport.this.serviceAccounts.get(issuer);
                        String str7 = (String) parse.getPayload().get("scope");
                        if (str7 != null && str7.length() != 0) {
                            str = str6;
                        } else {
                            throw new IOException("Scopes not found.");
                        }
                    } else {
                        throw new IOException("Service Account Email not found as issuer.");
                    }
                } else {
                    throw new IOException("Unexpected Grant Type.");
                }
            } else {
                throw new IOException("Unknown token type.");
            }
            GenericJson genericJson = new GenericJson();
            genericJson.setFactory(MockTokenServerTransport.JSON_FACTORY);
            genericJson.put("access_token", (Object) str);
            genericJson.put("expires_in", (Object) 3600000);
            genericJson.put("token_type", (Object) "Bearer");
            return new MockLowLevelHttpResponse().setContentType(Json.MEDIA_TYPE).setContent(genericJson.toPrettyString());
        }
    }

    public MockTokenServerTransport() {
        this(GoogleOAuthConstants.TOKEN_SERVER_URL);
    }

    public void addClient(String str, String str2) {
        this.clients.put(str, str2);
    }

    public void addRefreshToken(String str, String str2) {
        this.refreshTokens.put(str, str2);
    }

    public void addServiceAccount(String str, String str2) {
        this.serviceAccounts.put(str, str2);
    }

    @Override // com.google.api.client.testing.http.MockHttpTransport, com.google.api.client.http.HttpTransport
    public LowLevelHttpRequest buildRequest(String str, String str2) {
        if (str2.equals(this.tokenServerUrl)) {
            return new AnonymousClass1(str2);
        }
        return super.buildRequest(str, str2);
    }

    public MockTokenServerTransport(String str) {
        this.serviceAccounts = new HashMap();
        this.clients = new HashMap();
        this.refreshTokens = new HashMap();
        this.tokenServerUrl = str;
    }
}
