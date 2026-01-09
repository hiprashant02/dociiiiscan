package com.microsoft.identity.common.internal.broker;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.os.Build;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.broker.IBrokerAccount;
import com.microsoft.identity.common.logging.Logger;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidBrokerAccount implements IBrokerAccount {
    private static final String TAG = "AndroidBrokerAccount";
    @NonNull
    private final Account mAccount;

    private AndroidBrokerAccount(@NonNull Account account) {
        if (account != null) {
            this.mAccount = account;
            return;
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    @NonNull
    public static AndroidBrokerAccount adapt(@NonNull Account account) {
        if (account != null) {
            return new AndroidBrokerAccount(account);
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    @NonNull
    public static AndroidBrokerAccount cast(@NonNull IBrokerAccount iBrokerAccount) {
        if (iBrokerAccount != null) {
            String str = TAG + ":cast";
            try {
                return (AndroidBrokerAccount) iBrokerAccount;
            } catch (ClassCastException e10) {
                Logger.error(str, "Expected an AndroidBrokerAccount, but got " + e10.getClass().getSimpleName(), e10);
                throw e10;
            }
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    @NonNull
    public static AndroidBrokerAccount create(@NonNull AccountManager accountManager, @NonNull String str, @NonNull String str2) {
        if (accountManager != null) {
            if (str != null) {
                if (str2 != null) {
                    String str3 = TAG + ":create";
                    Account account = getAccount(accountManager, str, str2);
                    if (account == null) {
                        account = new Account(str, str2);
                        Logger.verbose(str3, "Creating account.");
                        Logger.verbosePII(str3, "Creating account with name :" + account.name);
                        accountManager.addAccountExplicitly(account, null, null);
                    } else {
                        Logger.verbose(str3, "Account found.");
                        Logger.verbosePII(str3, "account.name:" + account.name);
                    }
                    if (Build.VERSION.SDK_INT >= 26) {
                        accountManager.setAccountVisibility(account, AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME, 1);
                        accountManager.setAccountVisibility(account, AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME, 1);
                        accountManager.setAccountVisibility(account, AuthenticationConstants.Broker.BROKER_HOST_APP_PACKAGE_NAME, 1);
                    }
                    return adapt(account);
                }
                throw new NullPointerException("accountType is marked non-null but is null");
            }
            throw new NullPointerException("accountName is marked non-null but is null");
        }
        throw new NullPointerException("accountManager is marked non-null but is null");
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof AndroidBrokerAccount;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AndroidBrokerAccount)) {
            return false;
        }
        AndroidBrokerAccount androidBrokerAccount = (AndroidBrokerAccount) obj;
        if (!androidBrokerAccount.canEqual(this)) {
            return false;
        }
        Account account = getAccount();
        Account account2 = androidBrokerAccount.getAccount();
        if (account != null ? account.equals(account2) : account2 == null) {
            return true;
        }
        return false;
    }

    @NonNull
    public Account getAccount() {
        return this.mAccount;
    }

    @Override // com.microsoft.identity.common.java.broker.IBrokerAccount
    @NonNull
    public String getType() {
        return this.mAccount.type;
    }

    @Override // com.microsoft.identity.common.java.broker.IBrokerAccount
    @NonNull
    public String getUsername() {
        return this.mAccount.name;
    }

    public int hashCode() {
        int hashCode;
        Account account = getAccount();
        if (account == null) {
            hashCode = 43;
        } else {
            hashCode = account.hashCode();
        }
        return 59 + hashCode;
    }

    public static Account getAccount(@NonNull AccountManager accountManager, String str, @NonNull String str2) {
        if (accountManager != null) {
            if (str2 != null) {
                String str3 = TAG + ":getAccount";
                if (str == null) {
                    return null;
                }
                Account[] accountsByType = accountManager.getAccountsByType(str2);
                if (accountsByType != null) {
                    for (Account account : accountsByType) {
                        if (account.name.equalsIgnoreCase(str)) {
                            Logger.verbose(str3, "Account found.");
                            return account;
                        }
                    }
                } else {
                    Logger.verbose(str3, "Account list null.");
                }
                return null;
            }
            throw new NullPointerException("accountType is marked non-null but is null");
        }
        throw new NullPointerException("accountManager is marked non-null but is null");
    }
}
