package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m02 {
    public static final m02 h;
    public static final m02 i;
    public static final /* synthetic */ m02[] j;

    /* JADX INFO: Fake field, exist only in values array */
    m02 EF0;

    static {
        m02 m02Var = new m02("PRETTY", 0);
        m02 m02Var2 = new m02("DEBUG", 1);
        h = m02Var2;
        m02 m02Var3 = new m02("NONE", 2);
        i = m02Var3;
        j = new m02[]{m02Var, m02Var2, m02Var3};
    }

    public static m02 valueOf(String str) {
        return (m02) Enum.valueOf(m02.class, str);
    }

    public static m02[] values() {
        return (m02[]) j.clone();
    }
}
