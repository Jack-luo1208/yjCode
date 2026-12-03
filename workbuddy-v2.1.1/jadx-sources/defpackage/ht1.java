package defpackage;

import com.facebook.react.bridge.Dynamic;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.SingleType;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ht1 implements n63 {
    public final /* synthetic */ int a = 0;
    public final n63 b;

    public ht1(n63 n63Var) {
        this.b = n63Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [zc0] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public ht1(p63 p63Var, r63 r63Var) {
        r63Var.getClass();
        t52 t52Var = r63Var.a;
        boolean z = t52Var instanceof r52;
        ?? r4 = zc0.h;
        if (!z) {
            if (t52Var instanceof q52) {
                ArrayList arrayList = ((q52) t52Var).d;
                r4 = new ArrayList(ws.T(arrayList));
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        vs.S();
                        throw null;
                    }
                    r4.add(new r63((t52) next, new n71(i, 1, r63Var)));
                    i = i2;
                }
            } else if (!a21.h(t52Var, s52.a)) {
                ka1.a();
                throw null;
            }
        }
        Object i0 = us.i0(r4);
        if (i0 != null) {
            this.b = p63Var.a((r63) i0);
        } else {
            ya.i("The ValueOrUndefined type should contain the argument type.");
            throw null;
        }
    }

    @Override // defpackage.n63
    public final Object a(Object obj, xa xaVar, boolean z) {
        boolean z2;
        int i = this.a;
        n63 n63Var = this.b;
        switch (i) {
            case 0:
                xaVar.getClass();
                if (obj == null || (((z2 = obj instanceof Dynamic)) && ((Dynamic) obj).isNull())) {
                    return null;
                }
                return (!n63Var.c() || z || z2) ? n63Var.a(obj, xaVar, z) : obj;
            default:
                xaVar.getClass();
                return obj instanceof za3 ? za3.a : new ab3(n63Var.a(obj, xaVar, false));
        }
    }

    @Override // defpackage.n63
    public final ExpectedType b() {
        int i = this.a;
        n63 n63Var = this.b;
        switch (i) {
            case 0:
                return new ExpectedType(new SingleType(qy.E, new ExpectedType[]{n63Var.b()}));
            default:
                return new ExpectedType(new SingleType(qy.F, new ExpectedType[]{n63Var.b()}));
        }
    }

    @Override // defpackage.n63
    public final boolean c() {
        switch (this.a) {
            case 0:
                return this.b.c();
            default:
                return false;
        }
    }
}
