package defpackage;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class fd2 extends o0 {
    public final /* synthetic */ int i;
    public final /* synthetic */ yc1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fd2(yc1 yc1Var, int i) {
        super(6);
        this.i = i;
        this.j = yc1Var;
    }

    @Override // defpackage.o0
    public final void F0(String[] strArr) {
        int i = this.i;
        yc1 yc1Var = this.j;
        switch (i) {
            case 0:
                if (strArr == null) {
                    ya.i("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                    break;
                } else {
                    ((gd2) yc1Var).i.k = strArr;
                    break;
                }
            case 1:
                if (strArr == null) {
                    ya.i("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                    break;
                } else {
                    ((gd2) yc1Var).i.l = strArr;
                    break;
                }
            default:
                if (strArr == null) {
                    ya.i("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                    break;
                } else {
                    ((gd2) yc1Var).i.o = strArr;
                    break;
                }
        }
    }
}
