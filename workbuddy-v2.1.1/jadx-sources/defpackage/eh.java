package defpackage;

import ai.workbuddy.mobile.R;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.b;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class eh extends dp0 {
    public final Handler e0 = new Handler(Looper.getMainLooper());
    public mh f0;

    @Override // defpackage.dp0
    public final void L() {
        this.M = true;
        if (Build.VERSION.SDK_INT == 29 && m83.H(this.f0.c())) {
            mh mhVar = this.f0;
            mhVar.q = true;
            this.e0.postDelayed(new dh(mhVar, 2), 250L);
        }
    }

    @Override // defpackage.dp0
    public final void M() {
        this.M = true;
        if (Build.VERSION.SDK_INT >= 29 || this.f0.o) {
            return;
        }
        x7 l = l();
        if (l == null || !l.isChangingConfigurations()) {
            W(0);
        }
    }

    public final void W(int i) {
        if (i == 3 || !this.f0.q) {
            if (a0()) {
                this.f0.l = i;
                if (i == 1) {
                    d0(10, zk2.o(n(), 10));
                }
            }
            mh mhVar = this.f0;
            if (mhVar.i == null) {
                mhVar.i = new m9(18, false);
            }
            m9 m9Var = mhVar.i;
            CancellationSignal cancellationSignal = (CancellationSignal) m9Var.i;
            if (cancellationSignal != null) {
                try {
                    un.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                m9Var.i = null;
            }
            tn tnVar = (tn) m9Var.j;
            if (tnVar != null) {
                try {
                    tnVar.a();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                m9Var.j = null;
            }
        }
    }

    public final void X() {
        this.f0.m = false;
        Y();
        if (!this.f0.o && t()) {
            pe peVar = new pe(p());
            peVar.j(this);
            peVar.e(true, true);
        }
        Context n = n();
        if (n != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : n.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        mh mhVar = this.f0;
                        mhVar.p = true;
                        this.e0.postDelayed(new dh(mhVar, 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void Y() {
        this.f0.m = false;
        if (t()) {
            up0 p = p();
            gl0 gl0Var = (gl0) p.D("androidx.biometric.FingerprintDialogFragment");
            if (gl0Var != null) {
                if (gl0Var.t()) {
                    gl0Var.W(true, false);
                    return;
                }
                pe peVar = new pe(p);
                peVar.j(gl0Var);
                peVar.e(true, true);
            }
        }
    }

    public final boolean Z() {
        return Build.VERSION.SDK_INT <= 28 && m83.H(this.f0.c());
    }

    public final boolean a0() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            x7 l = l();
            if (l != null && this.f0.g != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : l.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : l.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context n = n();
            return n == null || n.getPackageManager() == null || !ew1.a(n.getPackageManager());
        }
        return true;
    }

    public final void b0() {
        x7 l = l();
        if (l == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = za1.a(l);
        if (a == null) {
            c0(12, q(R.string.generic_error_no_keyguard));
            return;
        }
        mh mhVar = this.f0;
        ie ieVar = mhVar.f;
        CharSequence charSequence = ieVar != null ? (CharSequence) ieVar.j : null;
        mhVar.getClass();
        this.f0.getClass();
        Intent a2 = yg.a(a, charSequence, null);
        if (a2 == null) {
            c0(14, q(R.string.generic_error_no_device_credential));
            return;
        }
        this.f0.o = true;
        if (a0()) {
            Y();
        }
        a2.setFlags(134742016);
        if (this.B == null) {
            ya.p(this, " not attached to Activity", "Fragment ");
            return;
        }
        up0 p = p();
        if (p.C == null) {
            p.w.getClass();
            w82.r("Starting activity with a requestCode requires a FragmentActivity host");
            return;
        }
        String str = this.l;
        qp0 qp0Var = new qp0();
        qp0Var.h = str;
        qp0Var.i = 1;
        p.F.addLast(qp0Var);
        rz rzVar = p.C;
        f00 f00Var = (f00) rzVar.j;
        yt ytVar = (yt) rzVar.k;
        HashMap hashMap = ytVar.b;
        String str2 = (String) rzVar.i;
        Integer num = (Integer) hashMap.get(str2);
        if (num == null) {
            ya.n("Attempting to launch an unregistered ActivityResultLauncher with contract ", f00Var, " and input ", a2, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            return;
        }
        ytVar.d.add(str2);
        try {
            ytVar.b(num.intValue(), f00Var, a2);
        } catch (Exception e) {
            ytVar.d.remove(str2);
            throw e;
        }
    }

    public final void c0(int i, CharSequence charSequence) {
        d0(i, charSequence);
        X();
    }

    public final void d0(int i, CharSequence charSequence) {
        mh mhVar = this.f0;
        if (mhVar.o) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!mhVar.n) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        int i2 = 0;
        mhVar.n = false;
        Executor executor = mhVar.d;
        if (executor == null) {
            executor = new ch(1);
        }
        executor.execute(new wg(this, i, charSequence, i2));
    }

    public final void e0(ih ihVar) {
        mh mhVar = this.f0;
        if (mhVar.n) {
            mhVar.n = false;
            Executor executor = mhVar.d;
            if (executor == null) {
                executor = new ch(1);
            }
            executor.execute(new u(this, 5, ihVar));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        X();
    }

    public final void f0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = q(R.string.default_error_msg);
        }
        this.f0.f(2);
        this.f0.e(charSequence);
    }

    public final void g0() {
        if (this.f0.m) {
            return;
        }
        if (n() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        mh mhVar = this.f0;
        mhVar.m = true;
        mhVar.n = true;
        if (a0()) {
            c0(12, zk2.o(R().getApplicationContext(), 12));
            return;
        }
        BiometricPrompt.Builder d = zg.d(R().getApplicationContext());
        mh mhVar2 = this.f0;
        ie ieVar = mhVar2.f;
        CharSequence charSequence = null;
        CharSequence charSequence2 = ieVar != null ? (CharSequence) ieVar.j : null;
        mhVar2.getClass();
        this.f0.getClass();
        if (charSequence2 != null) {
            zg.f(d, charSequence2);
        }
        mh mhVar3 = this.f0;
        String str = mhVar3.k;
        if (str != null) {
            charSequence = str;
        } else {
            ie ieVar2 = mhVar3.f;
            if (ieVar2 != null && (charSequence = (CharSequence) ieVar2.k) == null) {
                charSequence = "";
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            Executor executor = this.f0.d;
            if (executor == null) {
                executor = new ch(1);
            }
            mh mhVar4 = this.f0;
            if (mhVar4.j == null) {
                mhVar4.j = new lh(mhVar4);
            }
            zg.e(d, charSequence, executor, mhVar4.j);
        }
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 29) {
            ie ieVar3 = this.f0.f;
            ah.a(d, ieVar3 == null || ieVar3.i);
        }
        int c = this.f0.c();
        if (i >= 30) {
            bh.a(d, c);
        } else if (i >= 29) {
            ah.b(d, m83.H(c));
        }
        BiometricPrompt c2 = zg.c(d);
        Context n = n();
        BiometricPrompt.CryptoObject M = zk2.M(this.f0.g);
        mh mhVar5 = this.f0;
        if (mhVar5.i == null) {
            mhVar5.i = new m9(18, z);
        }
        m9 m9Var = mhVar5.i;
        if (((CancellationSignal) m9Var.i) == null) {
            m9Var.i = un.b();
        }
        CancellationSignal cancellationSignal = (CancellationSignal) m9Var.i;
        ch chVar = new ch(0);
        mh mhVar6 = this.f0;
        if (mhVar6.h == null) {
            mhVar6.h = new m9(11, new kh(mhVar6));
        }
        m9 m9Var2 = mhVar6.h;
        if (((BiometricPrompt$AuthenticationCallback) m9Var2.i) == null) {
            m9Var2.i = be.a((kh) m9Var2.j);
        }
        BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallback = (BiometricPrompt$AuthenticationCallback) m9Var2.i;
        try {
            if (M == null) {
                zg.b(c2, cancellationSignal, chVar, biometricPrompt$AuthenticationCallback);
            } else {
                zg.a(c2, M, cancellationSignal, chVar, biometricPrompt$AuthenticationCallback);
            }
        } catch (NullPointerException e) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
            c0(1, n != null ? n.getString(R.string.default_error_msg) : "");
        }
    }

    @Override // defpackage.dp0
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        if (i == 1) {
            this.f0.o = false;
            if (i2 == -1) {
                e0(new ih(null, 1));
            } else {
                c0(10, q(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // defpackage.dp0
    public final void z(Bundle bundle) {
        super.z(bundle);
        if (l() == null) {
            return;
        }
        mh mhVar = (mh) new z53(l()).a(mh.class);
        this.f0 = mhVar;
        if (mhVar.r == null) {
            mhVar.r = new b();
        }
        mhVar.r.d(this, new xg(this, 0));
        mh mhVar2 = this.f0;
        if (mhVar2.s == null) {
            mhVar2.s = new b();
        }
        mhVar2.s.d(this, new xg(this, 1));
        mh mhVar3 = this.f0;
        if (mhVar3.t == null) {
            mhVar3.t = new b();
        }
        mhVar3.t.d(this, new xg(this, 2));
        mh mhVar4 = this.f0;
        if (mhVar4.u == null) {
            mhVar4.u = new b();
        }
        mhVar4.u.d(this, new xg(this, 3));
        mh mhVar5 = this.f0;
        if (mhVar5.v == null) {
            mhVar5.v = new b();
        }
        mhVar5.v.d(this, new xg(this, 4));
        mh mhVar6 = this.f0;
        if (mhVar6.x == null) {
            mhVar6.x = new b();
        }
        mhVar6.x.d(this, new xg(this, 5));
    }
}
