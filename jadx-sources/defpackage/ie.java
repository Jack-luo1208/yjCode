package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.a;
import androidx.savedstate.Recreator;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import expo.modules.adapters.react.NativeModulesProxy;
import io.github.expo.kolibri.binary.BinaryTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ie implements fd1, yc3 {
    public final /* synthetic */ int h;
    public boolean i;
    public Object j;
    public Object k;

    public ie(am2 am2Var) {
        this.h = 7;
        this.j = am2Var;
        this.k = new g8(3);
    }

    public ie(Context context, wn0 wn0Var) {
        this.h = 3;
        this.j = wn0Var;
        c70 c70Var = new c70(context);
        c70Var.setLayoutParams(new bx(-1, -1));
        this.k = c70Var;
    }

    public ie(View view, String str) {
        this.h = 8;
        str.getClass();
        this.j = str;
        this.k = view;
    }

    public ie(bu buVar, c7 c7Var) {
        this.h = 4;
        this.j = new Object();
        this.k = new ArrayList();
    }

    public ie(ReactApplicationContext reactApplicationContext, bo1 bo1Var) {
        this.h = 0;
        bo1Var.getClass();
        this.j = reactApplicationContext;
        this.k = bo1Var;
    }

    public ie(g51 g51Var, j jVar) {
        this.h = 6;
        this.j = g51Var;
        this.k = jVar;
        this.i = g51Var.d || jVar.invoke(s31.a) == wh2.IGNORE;
    }

    public ie(String str, String str2, boolean z) {
        this.h = 1;
        this.j = str;
        this.k = str2;
        this.i = z;
    }

    public ie(mm mmVar, mm mmVar2, boolean z) {
        this.h = 2;
        this.i = z;
        this.j = mmVar;
        this.k = mmVar2;
    }

    public void a() {
        int r = new rz(new hh((ReactApplicationContext) this.j)).r(15);
        if (r == -2) {
            throw new ee("Biometric authentication is unsupported", 0);
        }
        if (r == -1) {
            throw new ee("Biometric authentication status is unknown", 0);
        }
        if (r != 1) {
            if (r == 15) {
                throw new ee("An update is required before the biometrics can be used", 0);
            }
            if (r == 11) {
                throw new ee("No biometrics are currently enrolled", 0);
            }
            if (r != 12) {
                return;
            }
        }
        throw new ee("No hardware available for biometric authentication. Use expo-local-authentication to check if the device supports it", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(javax.crypto.Cipher r5, defpackage.ke r6, defpackage.rw r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.fe
            if (r0 == 0) goto L13
            r0 = r7
            fe r0 = (defpackage.fe) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            fe r0 = new fe
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.h
            int r1 = r0.j
            r2 = 1
            if (r1 == 0) goto L2c
            if (r1 != r2) goto L25
            defpackage.f73.f0(r7)
            goto L3e
        L25:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r4)
            r4 = 0
            return r4
        L2c:
            defpackage.f73.f0(r7)
            boolean r7 = r6.b
            if (r7 == 0) goto L54
            r0.j = r2
            java.lang.Object r7 = r4.e(r5, r6, r0)
            fy r4 = defpackage.fy.h
            if (r7 != r4) goto L3e
            return r4
        L3e:
            ih r7 = (defpackage.ih) r7
            l r4 = r7.a
            if (r4 == 0) goto L4b
            java.lang.Object r4 = r4.j
            javax.crypto.Cipher r4 = (javax.crypto.Cipher) r4
            if (r4 == 0) goto L4b
            return r4
        L4b:
            ee r4 = new ee
            java.lang.String r5 = "Couldn't get cipher from authentication result"
            r6 = 0
            r4.<init>(r5, r6)
            throw r4
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie.b(javax.crypto.Cipher, ke, rw):java.lang.Object");
    }

    @Override // defpackage.fd1
    public boolean c(k63 k63Var, k63 k63Var2) {
        boolean z = this.i;
        mm mmVar = (mm) this.j;
        mm mmVar2 = (mm) this.k;
        k63Var.getClass();
        k63Var2.getClass();
        int i = 1;
        if (k63Var.equals(k63Var2)) {
            return true;
        }
        cr c = k63Var.c();
        cr c2 = k63Var2.c();
        if ((c instanceof h73) && (c2 instanceof h73)) {
            return ls1.k.p((h73) c, (h73) c2, z, new sl(mmVar, i, mmVar2));
        }
        return false;
    }

    public void d(Object obj) {
        Object obj2;
        xn1 xn1Var;
        ed3 k;
        String str = (String) this.j;
        View view = (View) this.k;
        Context context = view.getContext();
        context.getClass();
        NativeModulesProxy B = wu1.B((ReactContext) context);
        if (B == null) {
            return;
        }
        xa xaVar = B.getKotlinInteropModuleRegistry().a;
        WritableMap writableMap = null;
        if (!this.i) {
            ao1 ao1Var = xaVar.i;
            ao1Var.getClass();
            Class<?> cls = view.getClass();
            Iterator it = ao1Var.i.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    xn1Var = null;
                    break;
                }
                xn1Var = (xn1) ((Map.Entry) it.next()).getValue();
                if (ao1.k(xn1Var, cls) == null) {
                    xn1Var = null;
                }
                if (xn1Var != null) {
                    break;
                }
            }
            tm tmVar = (xn1Var == null || (k = ao1.k(xn1Var, view.getClass())) == null) ? null : k.f;
            if (tmVar == null) {
                di1.b(ix.a, "⚠️ Cannot get callbacks for " + view.getClass());
                return;
            }
            for (String str2 : tmVar.a) {
                if (a21.h(str2, str)) {
                    this.i = true;
                }
            }
            di1.b(ix.a, "⚠️ Event " + str + " wasn't exported from " + view.getClass());
            return;
        }
        xaVar.getClass();
        try {
            obj2 = xaVar.a.a.get(pe0.class);
        } catch (Exception unused) {
            obj2 = null;
        }
        pe0 pe0Var = (pe0) obj2;
        j81 j81Var = pe0Var == null ? null : new j81(pe0Var, xaVar.b.a);
        if (j81Var != null) {
            Object f = is1.f(6, obj);
            if (!(f instanceof Unit) && f != null) {
                if (f instanceof WritableMap) {
                    writableMap = (WritableMap) f;
                } else {
                    writableMap = Arguments.createMap();
                    aq1.d0(writableMap, "payload", f);
                }
            }
            str.getClass();
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) j81Var.b.get();
            if (reactApplicationContext == null) {
                return;
            }
            a21.x(reactApplicationContext).a(new q11(a21.D(view), view.getId(), str, writableMap));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(javax.crypto.Cipher r8, defpackage.ke r9, defpackage.rw r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.ge
            if (r0 == 0) goto L13
            r0 = r10
            ge r0 = (defpackage.ge) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            ge r0 = new ge
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.h
            int r1 = r0.j
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2f
            if (r1 != r3) goto L29
            defpackage.f73.f0(r10)     // Catch: java.lang.Throwable -> L27
            goto L7f
        L27:
            r8 = move-exception
            goto L8a
        L29:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r7)
            return r4
        L2f:
            defpackage.f73.f0(r10)
            boolean r10 = r7.i
            if (r10 != 0) goto L8d
            r7.i = r3
            r7.a()     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r7.k     // Catch: java.lang.Throwable -> L27
            bo1 r10 = (defpackage.bo1) r10     // Catch: java.lang.Throwable -> L27
            java.lang.Class<u83> r1 = defpackage.u83.class
            java.util.HashMap r10 = r10.a     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r10.get(r1)     // Catch: java.lang.Throwable -> L27
            r10.getClass()     // Catch: java.lang.Throwable -> L27
            u83 r10 = (defpackage.u83) r10     // Catch: java.lang.Throwable -> L27
            com.facebook.react.bridge.ReactContext r10 = r10.a     // Catch: java.lang.Throwable -> L27
            android.app.Activity r10 = r10.getCurrentActivity()     // Catch: java.lang.Throwable -> L27
            boolean r1 = r10 instanceof defpackage.x7     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L59
            x7 r10 = (defpackage.x7) r10     // Catch: java.lang.Throwable -> L27
            goto L5a
        L59:
            r10 = r4
        L5a:
            if (r10 == 0) goto L82
            rz r1 = new rz     // Catch: java.lang.Throwable -> L27
            java.lang.Object r5 = r7.j     // Catch: java.lang.Throwable -> L27
            com.facebook.react.bridge.ReactApplicationContext r5 = (com.facebook.react.bridge.ReactApplicationContext) r5     // Catch: java.lang.Throwable -> L27
            java.lang.String r6 = r9.a     // Catch: java.lang.Throwable -> L27
            boolean r9 = r9.c     // Catch: java.lang.Throwable -> L27
            r1.<init>(r10, r5, r6, r9)     // Catch: java.lang.Throwable -> L27
            l20 r9 = defpackage.k80.a     // Catch: java.lang.Throwable -> L27
            nu0 r9 = defpackage.zi1.a     // Catch: java.lang.Throwable -> L27
            nu0 r9 = r9.j     // Catch: java.lang.Throwable -> L27
            he r10 = new he     // Catch: java.lang.Throwable -> L27
            r10.<init>(r1, r8, r4, r2)     // Catch: java.lang.Throwable -> L27
            r0.j = r3     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = defpackage.wa2.i0(r9, r10, r0)     // Catch: java.lang.Throwable -> L27
            fy r8 = defpackage.fy.h
            if (r10 != r8) goto L7f
            return r8
        L7f:
            r7.i = r2
            return r10
        L82:
            ee r8 = new ee     // Catch: java.lang.Throwable -> L27
            java.lang.String r9 = "Cannot display biometric prompt when the app is not in the foreground"
            r8.<init>(r9, r2)     // Catch: java.lang.Throwable -> L27
            throw r8     // Catch: java.lang.Throwable -> L27
        L8a:
            r7.i = r2
            throw r8
        L8d:
            ee r7 = new ee
            java.lang.String r8 = "Authentication is already in progress"
            r7.<init>(r8, r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie.e(javax.crypto.Cipher, ke, rw):java.lang.Object");
    }

    public void f() {
        am2 am2Var = (am2) this.j;
        a h = am2Var.h();
        if (h.d != if1.i) {
            w82.r("Restarter must be created only during owner's initialization stage");
            return;
        }
        h.a(new Recreator(am2Var));
        final g8 g8Var = (g8) this.k;
        g8Var.getClass();
        if (g8Var.d) {
            w82.r("SavedStateRegistry was already attached.");
            return;
        }
        h.a(new lf1() { // from class: xl2
            @Override // defpackage.lf1
            public final void d(nf1 nf1Var, hf1 hf1Var) {
                g8 g8Var2 = g8.this;
                g8Var2.getClass();
                if (hf1Var == hf1.ON_START) {
                    g8Var2.f = true;
                } else if (hf1Var == hf1.ON_STOP) {
                    g8Var2.f = false;
                }
            }
        });
        g8Var.d = true;
        this.i = true;
    }

    public void g(Bundle bundle) {
        if (!this.i) {
            f();
        }
        a h = ((am2) this.j).h();
        if (h.d.compareTo(if1.k) >= 0) {
            ka1.i("performRestore cannot be called when owner is ", h.d);
            return;
        }
        g8 g8Var = (g8) this.k;
        if (!g8Var.d) {
            w82.r("You must call performAttach() before calling performRestore(Bundle).");
        } else if (g8Var.e) {
            w82.r("SavedStateRegistry was already restored.");
        } else {
            g8Var.b = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
            g8Var.e = true;
        }
    }

    public void h(Bundle bundle) {
        g8 g8Var = (g8) this.k;
        g8Var.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) g8Var.b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        pl2 pl2Var = (pl2) g8Var.g;
        pl2Var.getClass();
        nl2 nl2Var = new nl2(pl2Var);
        pl2Var.j.put(nl2Var, Boolean.FALSE);
        while (nl2Var.hasNext()) {
            Map.Entry entry = (Map.Entry) nl2Var.next();
            bundle2.putBundle((String) entry.getKey(), ((zl2) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public String toString() {
        switch (this.h) {
            case BinaryTag.LIST /* 6 */:
                return "JavaTypeEnhancementState(jsr305=" + ((g51) this.j) + ", getReportLevelForAnnotation=" + ((j) this.k) + ')';
            default:
                return super.toString();
        }
    }
}
