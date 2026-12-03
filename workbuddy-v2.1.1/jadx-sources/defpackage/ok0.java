package defpackage;

import java.io.File;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ok0 extends c0 {
    public final ArrayDeque j;
    public final /* synthetic */ qk0 k;

    public ok0(qk0 qk0Var) {
        this.k = qk0Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.j = arrayDeque;
        File file = (File) qk0Var.b;
        if (file.isDirectory()) {
            arrayDeque.push(d(file));
        } else if (file.isFile()) {
            arrayDeque.push(new mk0(file));
        } else {
            this.h = 2;
        }
    }

    @Override // defpackage.c0
    public final void c() {
        File file;
        File a;
        while (true) {
            ArrayDeque arrayDeque = this.j;
            pk0 pk0Var = (pk0) arrayDeque.peek();
            if (pk0Var == null) {
                file = null;
                break;
            }
            a = pk0Var.a();
            if (a == null) {
                arrayDeque.pop();
            } else if (a.equals(pk0Var.a) || !a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(d(a));
            }
        }
        file = a;
        if (file == null) {
            this.h = 2;
        } else {
            this.i = file;
            this.h = 1;
        }
    }

    public final kk0 d(File file) {
        int ordinal = ((uk0) this.k.c).ordinal();
        if (ordinal == 0) {
            return new nk0(this, file);
        }
        if (ordinal == 1) {
            return new lk0(this, file);
        }
        ka1.a();
        return null;
    }
}
