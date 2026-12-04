package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ng0 extends o0 {
    public final mm i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng0(mm mmVar, ed1 ed1Var) {
        super(ed1Var);
        if (ed1Var == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.i = mmVar;
    }

    public final String toString() {
        return getType() + ": Ext {" + this.i + "}";
    }
}
