package defpackage;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lr2 extends ss1 {
    public final r63 a;
    public final ll b;

    public lr2(r63 r63Var) {
        r63Var.getClass();
        this.a = r63Var;
        this.b = new ll(2);
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        return this.b.b();
    }

    @Override // defpackage.ss1, defpackage.n63
    public final boolean c() {
        this.b.getClass();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    @Override // defpackage.ss1
    public final Object d(Object obj, xa xaVar, boolean z) {
        boolean isAssignableFrom;
        ll llVar = this.b;
        llVar.getClass();
        SharedRef sharedRef = (SharedRef) llVar.d(obj, xaVar, z);
        r63 r63Var = this.a;
        boolean h = a21.h(r63Var.a.a(), SharedRef.class);
        t52 t52Var = r63Var.a;
        if (h) {
            boolean z2 = t52Var instanceof r52;
            s52 s52Var = s52.a;
            isAssignableFrom = true;
            ?? r3 = zc0.h;
            if (!z2) {
                if (t52Var instanceof q52) {
                    ArrayList arrayList = ((q52) t52Var).d;
                    r3 = new ArrayList(ws.T(arrayList));
                    Iterator it = arrayList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            vs.S();
                            throw null;
                        }
                        r3.add(new r63((t52) next, new n71(i, 1, r63Var)));
                        i = i2;
                    }
                } else if (!a21.h(t52Var, s52Var)) {
                    ka1.a();
                    return null;
                }
            }
            r63 r63Var2 = (r63) us.i0(r3);
            if (!a21.h(r63Var2.a, s52Var)) {
                isAssignableFrom = r63Var2.a.a().isAssignableFrom(sharedRef.j.getClass());
            }
        } else {
            isAssignableFrom = t52Var.a().isAssignableFrom(sharedRef.getClass());
        }
        if (isAssignableFrom) {
            return sharedRef;
        }
        throw new hi0("Cannot convert received '" + sharedRef.getClass() + "' to the '" + r63Var + "', because of the inner ref type mismatch", (Throwable) null);
    }
}
