package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class s73 {
    public static final s73 h;
    public static final s73 i;
    public static final /* synthetic */ s73[] j;

    static {
        s73 s73Var = new s73("SUPERTYPE", 0);
        h = s73Var;
        s73 s73Var2 = new s73("COMMON", 1);
        i = s73Var2;
        j = new s73[]{s73Var, s73Var2};
    }

    public static s73 valueOf(String str) {
        return (s73) Enum.valueOf(s73.class, str);
    }

    public static s73[] values() {
        return (s73[]) j.clone();
    }
}
