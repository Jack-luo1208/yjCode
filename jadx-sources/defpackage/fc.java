package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fc extends cs2 implements Map {
    public zb k;
    public bc l;
    public dc m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(cs2 cs2Var) {
        super(0);
        int i = cs2Var.j;
        b(this.j + i);
        if (this.j != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(cs2Var.f(i2), cs2Var.i(i2));
            }
        } else if (i > 0) {
            mc.d0(0, 0, i, cs2Var.h, this.h);
            mc.f0(cs2Var.i, this.i, 0, 0, i << 1);
            this.j = i;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        zb zbVar = this.k;
        if (zbVar != null) {
            return zbVar;
        }
        zb zbVar2 = new zb(0, this);
        this.k = zbVar2;
        return zbVar2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.j;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.j;
    }

    @Override // java.util.Map
    public final Set keySet() {
        bc bcVar = this.l;
        if (bcVar != null) {
            return bcVar;
        }
        bc bcVar2 = new bc(this);
        this.l = bcVar2;
        return bcVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.j);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        dc dcVar = this.m;
        if (dcVar != null) {
            return dcVar;
        }
        dc dcVar2 = new dc(this);
        this.m = dcVar2;
        return dcVar2;
    }
}
