package com.microsoft.identity.common.internal.broker;

import android.content.Context;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public class BrokerData {
    public final String packageName;
    public final String signatureHash;
    public static final BrokerData MICROSOFT_AUTHENTICATOR_DEBUG = new BrokerData(AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME, AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_DEBUG_SIGNATURE);
    public static final BrokerData MICROSOFT_AUTHENTICATOR_PROD = new BrokerData(AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME, AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_RELEASE_SIGNATURE);
    public static final BrokerData COMPANY_PORTAL = new BrokerData(AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME, AuthenticationConstants.Broker.COMPANY_PORTAL_APP_RELEASE_SIGNATURE);
    public static final BrokerData BROKER_HOST = new BrokerData(AuthenticationConstants.Broker.BROKER_HOST_APP_PACKAGE_NAME, AuthenticationConstants.Broker.BROKER_HOST_APP_SIGNATURE);
    private static final Set<BrokerData> DEBUG_BROKERS = Collections.unmodifiableSet(new AnonymousClass1());
    private static final Set<BrokerData> PROD_BROKERS = Collections.unmodifiableSet(new AnonymousClass2());
    private static final Set<BrokerData> ALL_BROKERS = Collections.unmodifiableSet(new AnonymousClass3());

    /* renamed from: com.microsoft.identity.common.internal.broker.BrokerData$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends HashSet<BrokerData> {
        AnonymousClass1() {
            add(BrokerData.MICROSOFT_AUTHENTICATOR_DEBUG);
            add(BrokerData.BROKER_HOST);
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.broker.BrokerData$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 extends HashSet<BrokerData> {
        AnonymousClass2() {
            add(BrokerData.MICROSOFT_AUTHENTICATOR_PROD);
            add(BrokerData.COMPANY_PORTAL);
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.broker.BrokerData$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 extends HashSet<BrokerData> {
        AnonymousClass3() {
            addAll(BrokerData.DEBUG_BROKERS);
            addAll(BrokerData.PROD_BROKERS);
        }
    }

    private BrokerData(String str, String str2) {
        this.packageName = str;
        this.signatureHash = str2;
    }

    public static Set<BrokerData> getAllBrokers() {
        return ALL_BROKERS;
    }

    public static BrokerData getBrokerDataForBrokerApp(Context context, String str) {
        return new BrokerData(str, new BrokerValidator(context).verifySignatureAndThrow(str));
    }

    public static Set<BrokerData> getDebugBrokers() {
        return DEBUG_BROKERS;
    }

    public static Set<BrokerData> getProdBrokers() {
        return PROD_BROKERS;
    }

    public String toString() {
        return "BrokerData(packageName=" + this.packageName + ", signatureHash=" + this.signatureHash + ")";
    }
}
