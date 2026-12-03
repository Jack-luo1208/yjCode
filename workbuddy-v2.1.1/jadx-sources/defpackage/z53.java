package defpackage;

import android.content.Context;
import android.location.LocationManager;
import androidx.lifecycle.a;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class z53 {
    public static z53 d;
    public final Object a;
    public final Object b;
    public final Object c;

    public z53(Context context, LocationManager locationManager) {
        this.c = new y53();
        this.a = context;
        this.b = locationManager;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z53(de3 de3Var, ce3 ce3Var) {
        this(de3Var, ce3Var, sy.i);
        de3Var.getClass();
    }

    public z53(de3 de3Var, ce3 ce3Var, o0 o0Var) {
        de3Var.getClass();
        ce3Var.getClass();
        o0Var.getClass();
        this.a = de3Var;
        this.b = ce3Var;
        this.c = o0Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public z53(defpackage.ee3 r4) {
        /*
            r3 = this;
            r4.getClass()
            de3 r0 = r4.g()
            boolean r1 = r4 instanceof defpackage.su0
            if (r1 == 0) goto L13
            r2 = r4
            su0 r2 = (defpackage.su0) r2
            ce3 r2 = r2.e()
            goto L23
        L13:
            a63 r2 = defpackage.a63.h
            if (r2 != 0) goto L1e
            a63 r2 = new a63
            r2.<init>()
            defpackage.a63.h = r2
        L1e:
            a63 r2 = defpackage.a63.h
            r2.getClass()
        L23:
            if (r1 == 0) goto L2c
            su0 r4 = (defpackage.su0) r4
            ap1 r4 = r4.f()
            goto L2e
        L2c:
            sy r4 = defpackage.sy.i
        L2e:
            r3.<init>(r0, r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z53.<init>(ee3):void");
    }

    public z53(z01 z01Var, List[] listArr, Method method) {
        z01Var.getClass();
        this.a = z01Var;
        this.b = listArr;
        this.c = method;
    }

    public zd3 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName), cls);
        }
        ya.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public zd3 b(String str, Class cls) {
        zd3 b;
        ce3 ce3Var = (ce3) this.b;
        de3 de3Var = (de3) this.a;
        de3Var.getClass();
        LinkedHashMap linkedHashMap = de3Var.a;
        zd3 zd3Var = (zd3) linkedHashMap.get(str);
        if (!cls.isInstance(zd3Var)) {
            ap1 ap1Var = new ap1((o0) this.c);
            ((LinkedHashMap) ap1Var.h).put(jj1.p, str);
            try {
                b = ce3Var.o(cls, ap1Var);
            } catch (AbstractMethodError unused) {
                b = ce3Var.b(cls);
            }
            b.getClass();
            zd3 zd3Var2 = (zd3) linkedHashMap.put(str, b);
            if (zd3Var2 != null) {
                zd3Var2.b();
            }
            return b;
        }
        bm2 bm2Var = ce3Var instanceof bm2 ? (bm2) ce3Var : null;
        if (bm2Var != null) {
            zd3Var.getClass();
            a aVar = bm2Var.k;
            if (aVar != null) {
                g8 g8Var = bm2Var.l;
                g8Var.getClass();
                jo0.d(zd3Var, g8Var, aVar);
            }
        }
        zd3Var.getClass();
        return zd3Var;
    }
}
