package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class zv2 {
    public static final zv2 h;
    public static final zv2 i;
    public static final zv2 j;
    public static final zv2 k;
    public static final zv2 l;
    public static final /* synthetic */ zv2[] m;

    static {
        zv2 zv2Var = new zv2("ALWAYS", 0);
        h = zv2Var;
        zv2 zv2Var2 = new zv2("ALWAYS_WITH_TEXT", 1);
        i = zv2Var2;
        zv2 zv2Var3 = new zv2("IF_ROOM", 2);
        j = zv2Var3;
        zv2 zv2Var4 = new zv2("IF_ROOM_WITH_TEXT", 3);
        k = zv2Var4;
        zv2 zv2Var5 = new zv2("NEVER", 4);
        l = zv2Var5;
        m = new zv2[]{zv2Var, zv2Var2, zv2Var3, zv2Var4, zv2Var5};
    }

    public static zv2 valueOf(String str) {
        return (zv2) Enum.valueOf(zv2.class, str);
    }

    public static zv2[] values() {
        return (zv2[]) m.clone();
    }
}
