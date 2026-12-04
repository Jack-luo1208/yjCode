package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class bf0 {
    public static final bf0 i;
    public static final bf0 j;
    public static final /* synthetic */ bf0[] k;
    public static final /* synthetic */ nd0 l;
    public final String h;

    static {
        bf0 bf0Var = new bf0("StartObserving", 0, "startObserving");
        i = bf0Var;
        bf0 bf0Var2 = new bf0("StopObserving", 1, "stopObserving");
        j = bf0Var2;
        bf0[] bf0VarArr = {bf0Var, bf0Var2};
        k = bf0VarArr;
        l = new nd0(bf0VarArr);
    }

    public bf0(String str, int i2, String str2) {
        this.h = str2;
    }

    public static bf0 valueOf(String str) {
        return (bf0) Enum.valueOf(bf0.class, str);
    }

    public static bf0[] values() {
        return (bf0[]) k.clone();
    }
}
