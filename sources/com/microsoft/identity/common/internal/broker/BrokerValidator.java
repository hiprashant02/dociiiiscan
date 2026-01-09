package com.microsoft.identity.common.internal.broker;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.Context;
import android.content.pm.PackageManager;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.internal.util.PackageUtils;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.logging.Logger;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* loaded from: classes4.dex */
public class BrokerValidator {
    private static final String TAG = "BrokerValidator";
    private static boolean sShouldTrustDebugBrokers = false;
    private final Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.broker.BrokerValidator$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Iterator<String> {
        final /* synthetic */ Iterator val$itr;

        AnonymousClass1(Iterator it2) {
            this.val$itr = it2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.val$itr.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Remove operations are not supported");
        }

        @Override // java.util.Iterator
        public String next() {
            return ((BrokerData) this.val$itr.next()).signatureHash;
        }
    }

    public BrokerValidator(Context context) {
        this.mContext = context;
    }

    public static String getBrokerRedirectUri(Context context, String str) {
        return PackageHelper.getBrokerRedirectUrl(str, new PackageHelper(context.getPackageManager()).getCurrentSignatureForPackage(str));
    }

    public static boolean getShouldTrustDebugBrokers() {
        return sShouldTrustDebugBrokers;
    }

    public static boolean isValidBrokerRedirect(String str, Context context, String str2) {
        String brokerRedirectUri = getBrokerRedirectUri(context, str2);
        boolean equalsIgnoreCase = StringUtil.equalsIgnoreCase(str, brokerRedirectUri);
        if (str2.equals(AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME)) {
            String currentSignatureForPackage = new PackageHelper(context.getPackageManager()).getCurrentSignatureForPackage(str2);
            if (BrokerData.MICROSOFT_AUTHENTICATOR_PROD.signatureHash.equals(currentSignatureForPackage) || BrokerData.MICROSOFT_AUTHENTICATOR_DEBUG.signatureHash.equals(currentSignatureForPackage)) {
                equalsIgnoreCase |= StringUtil.equalsIgnoreCase(str, "urn:ietf:wg:oauth:2.0:oob");
            }
        }
        if (!equalsIgnoreCase) {
            Logger.error("BrokerValidator:isValidBrokerRedirect", "Broker redirect uri is invalid. Expected: " + brokerRedirectUri + " Actual: " + str, null);
        }
        return equalsIgnoreCase;
    }

    private List<X509Certificate> readCertDataForBrokerApp(String str) {
        return PackageUtils.readCertDataForApp(str, this.mContext);
    }

    public static void setShouldTrustDebugBrokers(boolean z10) {
        if (z10) {
            Logger.warn("BrokerValidator:setShouldTrustDebugBrokers", "You are forcing to trust debug brokers in non-debug builds.");
        }
        sShouldTrustDebugBrokers = z10;
    }

    public String getCurrentActiveBrokerPackageName() {
        AuthenticatorDescription[] authenticatorTypes;
        try {
            for (AuthenticatorDescription authenticatorDescription : AccountManager.get(this.mContext).getAuthenticatorTypes()) {
                if (authenticatorDescription.type.equals(AuthenticationConstants.Broker.BROKER_ACCOUNT_TYPE)) {
                    return authenticatorDescription.packageName;
                }
            }
            return null;
        } catch (Exception e10) {
            Logger.warn("BrokerValidator:getCurrentActiveBrokerPackageName", "Failed to query Active Broker package name" + e10.getMessage());
            return null;
        }
    }

    public String getValidActiveBrokerPackageName() {
        try {
            AuthenticatorDescription[] authenticatorTypes = AccountManager.get(this.mContext).getAuthenticatorTypes();
            int length = authenticatorTypes.length;
            Logger.info("BrokerValidator:getValidActiveBrokerPackageName", length + " Authenticators registered.");
            for (AuthenticatorDescription authenticatorDescription : authenticatorTypes) {
                Logger.info("BrokerValidator:getValidActiveBrokerPackageName", "Authenticator: " + authenticatorDescription.packageName + ",  type: " + authenticatorDescription.type);
                if (AuthenticationConstants.Broker.BROKER_ACCOUNT_TYPE.equals(authenticatorDescription.type)) {
                    Logger.info("BrokerValidator:getValidActiveBrokerPackageName", "Verify: " + authenticatorDescription.packageName);
                    verifySignatureAndThrow(authenticatorDescription.packageName);
                    return authenticatorDescription.packageName;
                }
            }
            String str = "None of the " + length + " authenticators, is type: " + AuthenticationConstants.Broker.BROKER_ACCOUNT_TYPE;
            ClientException clientException = new ClientException(ClientException.NOT_VALID_BROKER_FOUND, str);
            Logger.error("BrokerValidator:getValidActiveBrokerPackageName", str, clientException);
            throw clientException;
        } catch (Exception e10) {
            ClientException clientException2 = new ClientException(ClientException.ACCOUNT_MANAGER_FAILED, e10.getMessage());
            Logger.error("BrokerValidator:getValidActiveBrokerPackageName", e10.getMessage(), e10);
            throw clientException2;
        }
    }

    public Iterator<String> getValidBrokerSignatures() {
        return new AnonymousClass1(getValidBrokers().iterator());
    }

    public Set<BrokerData> getValidBrokers() {
        if (sShouldTrustDebugBrokers) {
            return BrokerData.getAllBrokers();
        }
        return BrokerData.getProdBrokers();
    }

    public boolean isValidBrokerPackage(String str) {
        for (BrokerData brokerData : getValidBrokers()) {
            if (brokerData.packageName.equals(str) && verifySignature(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean verifySignature(String str) {
        try {
            if (verifySignatureAndThrow(str) == null) {
                return false;
            }
            return true;
        } catch (ClientException e10) {
            Logger.error("BrokerValidator:verifySignature", e10.getErrorCode() + ": " + e10.getMessage(), e10);
            return false;
        }
    }

    public String verifySignatureAndThrow(String str) {
        try {
            List<X509Certificate> readCertDataForBrokerApp = readCertDataForBrokerApp(str);
            String verifySignatureHash = PackageUtils.verifySignatureHash(readCertDataForBrokerApp, getValidBrokerSignatures());
            if (readCertDataForBrokerApp.size() > 1) {
                PackageUtils.verifyCertificateChain(readCertDataForBrokerApp);
            }
            return verifySignatureHash;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new ClientException(ClientException.BROKER_VERIFICATION_FAILED_ERROR, "App package name is not found in the package manager. " + e10.getMessage(), e10);
        } catch (IOException e11) {
            e = e11;
            throw new ClientException(ClientException.BROKER_VERIFICATION_FAILED_ERROR, e.getMessage(), e);
        } catch (NoSuchAlgorithmException e12) {
            throw new ClientException("no_such_algorithm", e12.getMessage(), e12);
        } catch (GeneralSecurityException e13) {
            e = e13;
            throw new ClientException(ClientException.BROKER_VERIFICATION_FAILED_ERROR, e.getMessage(), e);
        }
    }
}
