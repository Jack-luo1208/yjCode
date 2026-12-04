package defpackage;

import java.util.LinkedList;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public class ck {
    public final int a;
    public final LinkedList b;
    public int c;

    public ck(int i, int i2, int i3) {
        aq1.p(i > 0);
        aq1.p(i2 >= 0);
        aq1.p(i3 >= 0);
        this.a = i2;
        this.b = new LinkedList();
        this.c = i3;
    }

    public void a(Object obj) {
        this.b.add(obj);
    }

    public Object b() {
        return this.b.poll();
    }
}
