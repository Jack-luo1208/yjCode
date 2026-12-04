package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pb1 extends xb1 {
    public abstract Object a();

    public final String toString() {
        String obj;
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('(');
        if (this instanceof sb1) {
            obj = "\"" + ((Object) ((sb1) this).a) + '\"';
        } else {
            obj = a().toString();
        }
        return st2.n(sb, obj, ')');
    }
}
