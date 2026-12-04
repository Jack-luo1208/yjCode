package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class pt1 {
    public Object a;

    public pt1(Object obj) {
        this.a = obj;
    }

    public void a(v91 v91Var, Object obj, Object obj2) {
        v91Var.getClass();
    }

    public void b(v91 v91Var) {
        v91Var.getClass();
    }

    public final void c(v91 v91Var, Object obj) {
        v91Var.getClass();
        Object obj2 = this.a;
        b(v91Var);
        this.a = obj;
        a(v91Var, obj2, obj);
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.a + ')';
    }
}
