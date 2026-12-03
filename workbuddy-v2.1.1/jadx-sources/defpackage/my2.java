package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class my2 implements sl1 {
    public final sl1 b;
    public final r73 c;
    public HashMap d;
    public final qz2 e;

    public my2(sl1 sl1Var, r73 r73Var) {
        sl1Var.getClass();
        r73Var.getClass();
        this.b = sl1Var;
        this.c = new r73(zk2.N(r73Var.a));
        this.e = new qz2(new y0(29, this));
    }

    @Override // defpackage.sl1
    public final cr a(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        hs1Var.getClass();
        cr a = this.b.a(gp1Var, hs1Var);
        if (a != null) {
            return (cr) h(a);
        }
        return null;
    }

    @Override // defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return i(this.b.b(gp1Var, hs1Var));
    }

    @Override // defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        gp1Var.getClass();
        return i(this.b.c(gp1Var, hs1Var));
    }

    @Override // defpackage.sl1
    public final Set d() {
        return this.b.d();
    }

    @Override // defpackage.sl1
    public final Set e() {
        return this.b.e();
    }

    @Override // defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        j40Var.getClass();
        return (Collection) this.e.getValue();
    }

    @Override // defpackage.sl1
    public final Set g() {
        return this.b.g();
    }

    public final k00 h(k00 k00Var) {
        r73 r73Var = this.c;
        if (r73Var.a.e()) {
            return k00Var;
        }
        if (this.d == null) {
            this.d = new HashMap();
        }
        HashMap hashMap = this.d;
        hashMap.getClass();
        Object obj = hashMap.get(k00Var);
        if (obj == null) {
            if (!(k00Var instanceof ly2)) {
                ya.w("Unknown descriptor in scope: ", k00Var);
                return null;
            }
            obj = ((ly2) k00Var).c(r73Var);
            if (obj == null) {
                ka1.c(k00Var, " substitution fails", "We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but ");
                return null;
            }
            hashMap.put(k00Var, obj);
        }
        return (k00) obj;
    }

    public final Collection i(Collection collection) {
        if (this.c.a.e() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(h((k00) it.next()));
        }
        return linkedHashSet;
    }
}
