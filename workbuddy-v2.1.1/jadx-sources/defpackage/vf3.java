package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class vf3 {
    public static final /* synthetic */ vf3[] i;
    public static final /* synthetic */ nd0 j;
    public final ql0 h;

    static {
        vf3[] vf3VarArr = {new vf3("INTERNAL", 0, 0), new vf3("PRIVATE", 1, 1), new vf3("PROTECTED", 2, 2), new vf3("PUBLIC", 3, 3), new vf3("PRIVATE_TO_THIS", 4, 4), new vf3("LOCAL", 5, 5)};
        i = vf3VarArr;
        j = new nd0(vf3VarArr);
    }

    public vf3(String str, int i2, int i3) {
        sl0 sl0Var = ul0.d;
        sl0Var.getClass();
        this.h = new ql0(sl0Var, i3);
    }

    public static vf3 valueOf(String str) {
        return (vf3) Enum.valueOf(vf3.class, str);
    }

    public static vf3[] values() {
        return (vf3[]) i.clone();
    }
}
