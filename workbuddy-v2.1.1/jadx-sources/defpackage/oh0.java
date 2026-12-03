package defpackage;

import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class oh0 extends to0 {
    public boolean h;
    public final Function1 i;

    public oh0(id idVar, Function1 function1) {
        super(idVar);
        this.i = function1;
    }

    @Override // defpackage.to0, defpackage.rs2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.h) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.h = true;
            this.i.invoke(e);
        }
    }

    @Override // defpackage.to0, defpackage.rs2, java.io.Flushable
    public final void flush() {
        if (this.h) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.h = true;
            this.i.invoke(e);
        }
    }

    @Override // defpackage.to0, defpackage.rs2
    public final void write(ik ikVar, long j) {
        ikVar.getClass();
        if (this.h) {
            ikVar.skip(j);
            return;
        }
        try {
            super.write(ikVar, j);
        } catch (IOException e) {
            this.h = true;
            this.i.invoke(e);
        }
    }
}
