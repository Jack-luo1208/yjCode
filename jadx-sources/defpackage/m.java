package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class m {
    public static final m h;
    public static final m i;
    public static final m j;
    public static final /* synthetic */ m[] k;

    static {
        m mVar = new m("PROPERTY", 0);
        h = mVar;
        m mVar2 = new m("BACKING_FIELD", 1);
        i = mVar2;
        m mVar3 = new m("DELEGATE_FIELD", 2);
        j = mVar3;
        k = new m[]{mVar, mVar2, mVar3};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) k.clone();
    }
}
