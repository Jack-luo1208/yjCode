package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class pd0 extends tl1 {
    public final nh1 b;
    public final nh1 c;
    public final qh1 d;
    public final /* synthetic */ qd0 e;

    public pd0(qd0 qd0Var, sh1 sh1Var) {
        int i = 0;
        if (sh1Var == null) {
            h(0);
            throw null;
        }
        this.e = qd0Var;
        this.b = sh1Var.b(new od0(this, i));
        this.c = sh1Var.b(new od0(this, 1));
        this.d = new qh1(sh1Var, new y0(12, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void h(int r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd0.h(int):void");
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection b(gp1 gp1Var, hs1 hs1Var) {
        if (gp1Var != null) {
            return (Collection) this.b.invoke(gp1Var);
        }
        h(5);
        throw null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection c(gp1 gp1Var, hs1 hs1Var) {
        if (gp1Var != null) {
            return (Collection) this.c.invoke(gp1Var);
        }
        h(1);
        throw null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set d() {
        Set set = (Set) this.e.p.invoke();
        if (set != null) {
            return set;
        }
        h(17);
        throw null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set e() {
        Set set = (Set) this.e.p.invoke();
        if (set != null) {
            return set;
        }
        h(19);
        throw null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Collection f(j40 j40Var, Function1 function1) {
        if (j40Var == null) {
            h(13);
            throw null;
        }
        Collection collection = (Collection) this.d.invoke();
        if (collection != null) {
            return collection;
        }
        h(15);
        throw null;
    }

    @Override // defpackage.tl1, defpackage.sl1
    public final Set g() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        h(18);
        throw null;
    }

    public final sl1 i() {
        sl1 c0 = ((ed1) ((b1) this.e.s()).d().iterator().next()).c0();
        if (c0 != null) {
            return c0;
        }
        h(9);
        throw null;
    }

    public final LinkedHashSet j(gp1 gp1Var, Collection collection) {
        if (gp1Var == null) {
            h(10);
            throw null;
        }
        if (collection == null) {
            h(11);
            throw null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        lv1.c.h(gp1Var, collection, Collections.EMPTY_SET, this.e, new d50(linkedHashSet, 1));
        return linkedHashSet;
    }
}
