package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class hd2 extends o0 {
    public final /* synthetic */ int i;
    public final /* synthetic */ gd2 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hd2(gd2 gd2Var, int i) {
        super(6);
        this.i = i;
        this.j = gd2Var;
    }

    @Override // defpackage.o0
    public final void F0(String[] strArr) {
        int i = this.i;
        gd2 gd2Var = this.j;
        switch (i) {
            case 0:
                if (strArr == null) {
                    ya.i("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                    break;
                } else {
                    gd2Var.i.k = strArr;
                    break;
                }
            default:
                if (strArr == null) {
                    ya.i("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                    break;
                } else {
                    gd2Var.i.l = strArr;
                    break;
                }
        }
    }
}
