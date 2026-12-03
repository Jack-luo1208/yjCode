package defpackage;

import java.io.File;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public abstract class zh2 {
    public static final yh2 Companion = new yh2();

    public static final zh2 create(fl1 fl1Var, File file) {
        Companion.getClass();
        file.getClass();
        return new my(file, 1, fl1Var);
    }

    public static final zh2 create(fl1 fl1Var, String str) {
        Companion.getClass();
        str.getClass();
        return yh2.a(str, fl1Var);
    }

    public static final zh2 create(fl1 fl1Var, nl nlVar) {
        Companion.getClass();
        nlVar.getClass();
        return new my(nlVar, 2, fl1Var);
    }

    public static final zh2 create(fl1 fl1Var, byte[] bArr) {
        return yh2.c(Companion, fl1Var, bArr, 0, 12);
    }

    public static final zh2 create(fl1 fl1Var, byte[] bArr, int i) {
        return yh2.c(Companion, fl1Var, bArr, i, 8);
    }

    public static final zh2 create(fl1 fl1Var, byte[] bArr, int i, int i2) {
        Companion.getClass();
        bArr.getClass();
        return yh2.b(bArr, fl1Var, i, i2);
    }

    public static final zh2 create(File file, fl1 fl1Var) {
        Companion.getClass();
        file.getClass();
        return new my(file, 1, fl1Var);
    }

    public static final zh2 create(String str, fl1 fl1Var) {
        Companion.getClass();
        return yh2.a(str, fl1Var);
    }

    public static final zh2 create(nl nlVar, fl1 fl1Var) {
        Companion.getClass();
        nlVar.getClass();
        return new my(nlVar, 2, fl1Var);
    }

    public static final zh2 create(byte[] bArr) {
        return yh2.d(Companion, bArr, null, 0, 7);
    }

    public static final zh2 create(byte[] bArr, fl1 fl1Var) {
        return yh2.d(Companion, bArr, fl1Var, 0, 6);
    }

    public static final zh2 create(byte[] bArr, fl1 fl1Var, int i) {
        return yh2.d(Companion, bArr, fl1Var, i, 4);
    }

    public static final zh2 create(byte[] bArr, fl1 fl1Var, int i, int i2) {
        Companion.getClass();
        return yh2.b(bArr, fl1Var, i, i2);
    }

    public abstract long contentLength();

    /* renamed from: contentType */
    public abstract fl1 getContentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(tk tkVar);
}
