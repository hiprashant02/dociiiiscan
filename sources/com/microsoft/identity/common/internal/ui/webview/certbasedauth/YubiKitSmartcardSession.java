package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import com.microsoft.identity.common.logging.Logger;
import com.yubico.yubikit.core.smartcard.ApduException;
import com.yubico.yubikit.piv.InvalidPinException;
import com.yubico.yubikit.piv.Slot;
import com.yubico.yubikit.piv.a;
import java.security.Key;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;
import yi.v;
import yi.z;
/* loaded from: classes4.dex */
public class YubiKitSmartcardSession implements ISmartcardSession {
    private static final short APDU_EXCEPTION_ERROR_CODE_FILE_NOT_FOUND = 27266;
    private static final String TAG = "YubiKitSmartcardSession";
    private static final String YUBIKEY_PROVIDER = "YKPiv";
    private final a piv;

    public YubiKitSmartcardSession(a aVar) {
        this.piv = aVar;
    }

    private void getAndPutCertDetailsInList(Slot slot, a aVar, List<ICertDetails> list) {
        String str = TAG + ":getAndPutCertDetailsInList";
        try {
            list.add(new YubiKitCertDetails(aVar.s(slot), slot));
        } catch (ApduException e10) {
            if (e10.a() == 27266) {
                Logger.verbose(str, slot + " slot is empty.");
                return;
            }
            throw e10;
        }
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ISmartcardSession
    public List<ICertDetails> getCertDetailsList() {
        ArrayList arrayList = new ArrayList();
        getAndPutCertDetailsInList(Slot.AUTHENTICATION, this.piv, arrayList);
        getAndPutCertDetailsInList(Slot.SIGNATURE, this.piv, arrayList);
        getAndPutCertDetailsInList(Slot.KEY_MANAGEMENT, this.piv, arrayList);
        getAndPutCertDetailsInList(Slot.CARD_AUTH, this.piv, arrayList);
        return arrayList;
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ISmartcardSession
    public PrivateKey getKeyForAuth(ICertDetails iCertDetails, char[] cArr) {
        String str = TAG + ":getKeyForAuth";
        if (iCertDetails instanceof YubiKitCertDetails) {
            KeyStore keyStore = KeyStore.getInstance(YUBIKEY_PROVIDER, new z(this.piv));
            keyStore.load(null);
            Key key = keyStore.getKey(((YubiKitCertDetails) iCertDetails).getSlot().getStringAlias(), cArr);
            if (key instanceof v) {
                return (v) key;
            }
            Logger.error(str, "Private key retrieved from YKPiv keystore is not of type PivPrivateKey.", null);
            throw new Exception("Private key retrieved from YKPiv keystore is not of type PivPrivateKey.");
        }
        throw new Exception("certDetails is not of type YubiKitCertDetails.");
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ISmartcardSession
    public int getPinAttemptsRemaining() {
        return this.piv.u();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.ISmartcardSession
    public boolean verifyPin(char[] cArr) {
        String str = TAG + ":verifyPin";
        try {
            this.piv.G0(cArr);
            return true;
        } catch (InvalidPinException unused) {
            Logger.info(str, "Incorrect PIN entered.");
            return false;
        }
    }
}
