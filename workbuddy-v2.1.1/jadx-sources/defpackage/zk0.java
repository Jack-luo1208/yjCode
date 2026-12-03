package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final /* synthetic */ class zk0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ al0 b;

    public /* synthetic */ zk0(al0 al0Var, int i) {
        this.a = i;
        this.b = al0Var;
    }

    public final boolean a(Object obj) {
        boolean contains;
        int i = this.a;
        al0 al0Var = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                contains = al0Var.i.contains(str);
                break;
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                contains = al0Var.i.contains(entry.getKey());
                break;
        }
        return !contains;
    }
}
