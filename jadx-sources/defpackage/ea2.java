package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ea2 extends xt1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // defpackage.xt1, defpackage.n20
    /* renamed from: q0 */
    public final void C(wt1 wt1Var, jp0 jp0Var) {
        boolean z;
        ad0 ad0Var;
        boolean z2;
        boolean z3;
        HashMap hashMap;
        boolean z4;
        wt1Var.getClass();
        wt1Var.f = SystemClock.elapsedRealtime();
        tf tfVar = wt1Var.b;
        Uri uri = tfVar.a.b;
        uri.getClass();
        xy0 xy0Var = tfVar.a;
        boolean z5 = true;
        boolean z6 = false;
        int i = -1;
        if (xy0Var instanceof da2) {
            da2 da2Var = (da2) xy0Var;
            ReadableMap readableMap = da2Var.s;
            if (readableMap == null) {
                hashMap = 0;
            } else {
                ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
                hashMap = new HashMap();
                while (keySetIterator.hasNextKey()) {
                    String nextKey = keySetIterator.nextKey();
                    String string = readableMap.getString(nextKey);
                    if (string != null) {
                        hashMap.put(nextKey, string);
                    }
                }
            }
            int ordinal = da2Var.t.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    i = Integer.MAX_VALUE;
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    if (ordinal == 2) {
                        timeUnit.getClass();
                        z4 = false;
                    } else if (ordinal != 3) {
                        ka1.a();
                        return;
                    } else {
                        timeUnit.getClass();
                        z4 = true;
                        z5 = false;
                    }
                } else {
                    z4 = false;
                    z6 = true;
                }
                z3 = z4;
                z2 = z5;
                z = z6;
                ad0Var = hashMap;
            } else {
                z4 = false;
                z6 = true;
            }
            z5 = z4;
            z3 = z4;
            z2 = z5;
            z = z6;
            ad0Var = hashMap;
        } else {
            z = true;
            ad0Var = null;
            z2 = false;
            z3 = false;
        }
        int i2 = i;
        ad0 ad0Var2 = ad0Var;
        if (ad0Var == null) {
            ad0Var2 = ad0.h;
        }
        xu0 c = f00.c(ad0Var2);
        i30 i30Var = new i30(3);
        i30Var.b = c.k();
        String bmVar = new bm(z2, z, -1, -1, false, false, false, i2, -1, z3, false, false, null).toString();
        if (bmVar.length() == 0) {
            ((wu0) i30Var.b).h("Cache-Control");
        } else {
            i30Var.j("Cache-Control", bmVar);
        }
        String uri2 = uri.toString();
        uri2.getClass();
        i30Var.q(uri2);
        i30Var.k("GET", null);
        r0(wt1Var, jp0Var, i30Var.b());
    }
}
