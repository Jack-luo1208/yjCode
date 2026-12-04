package defpackage;

import java.io.File;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class lk0 extends kk0 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ ok0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk0(ok0 ok0Var, File file) {
        super(file);
        this.f = ok0Var;
    }

    @Override // defpackage.pk0
    public final File a() {
        boolean z = this.e;
        File file = this.a;
        if (!z && this.c == null) {
            File[] listFiles = file.listFiles();
            this.c = listFiles;
            if (listFiles == null) {
                Function2 function2 = (Function2) this.f.k.d;
                if (function2 != null) {
                    function2.invoke(file, new g1(file, null, "Cannot list files in a directory"));
                }
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr == null || this.d >= fileArr.length) {
            if (this.b) {
                return null;
            }
            this.b = true;
            return file;
        }
        fileArr.getClass();
        int i = this.d;
        this.d = i + 1;
        return fileArr[i];
    }
}
