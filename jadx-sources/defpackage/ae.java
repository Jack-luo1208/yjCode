package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import androidx.lifecycle.b;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ae extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ de a;

    public ae(de deVar) {
        this.a = deVar;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        WeakReference weakReference = ((kh) this.a).a;
        if (weakReference.get() == null || ((mh) weakReference.get()).o || !((mh) weakReference.get()).n) {
            return;
        }
        ((mh) weakReference.get()).d(new vg(i, charSequence));
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((kh) this.a).a;
        if (weakReference.get() == null || !((mh) weakReference.get()).n) {
            return;
        }
        mh mhVar = (mh) weakReference.get();
        if (mhVar.u == null) {
            mhVar.u = new b();
        }
        mh.h(mhVar.u, Boolean.TRUE);
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        int i;
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        l lVar = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = uy.d(cryptoObject);
            if (d != null) {
                lVar = new l(d);
            } else {
                Signature f = uy.f(cryptoObject);
                if (f != null) {
                    lVar = new l(f);
                } else {
                    Mac e = uy.e(cryptoObject);
                    if (e != null) {
                        lVar = new l(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = vy.b(cryptoObject)) != null) {
                        lVar = new l(b);
                    }
                }
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            if (authenticationResult != null) {
                i = ce.a(authenticationResult);
            }
            i = -1;
        } else {
            if (i2 != 29) {
                i = 2;
            }
            i = -1;
        }
        ih ihVar = new ih(lVar, i);
        WeakReference weakReference = ((kh) this.a).a;
        if (weakReference.get() == null || !((mh) weakReference.get()).n) {
            return;
        }
        if (i == -1) {
            int c = ((mh) weakReference.get()).c();
            ihVar = new ih(lVar, ((c & 32767) == 0 || m83.H(c)) ? -1 : 2);
        }
        mh mhVar = (mh) weakReference.get();
        if (mhVar.r == null) {
            mhVar.r = new b();
        }
        mh.h(mhVar.r, ihVar);
    }
}
