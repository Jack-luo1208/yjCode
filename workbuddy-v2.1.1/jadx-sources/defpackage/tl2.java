package defpackage;

import expo.modules.kotlin.exception.CodedException;
import io.github.expo.kolibri.binary.BinaryTag;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class tl2 extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl2(int i) {
        super("Unable to copy file or directory: ".concat("Cannot copy to read-only destination"), null);
        switch (i) {
            case 11:
                super("READ_WRITE mode is not supported for content:// URIs. Content providers may not support simultaneous read and write access. Use READ or WRITE mode instead.", null);
                break;
            case 12:
            default:
                break;
            case 13:
                super("Upload was cancelled", null);
                break;
            case 14:
                super("Cannot use shared object that was already released", null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl2(String str, int i) {
        super("Unable to create file or directory: ".concat(str), null);
        switch (i) {
            case 3:
                super("Unable to delete file or directory: ".concat(str), null);
                break;
            case BinaryTag.DOUBLE /* 5 */:
                super("Unable to download a file: ".concat(str), null);
                break;
            case BinaryTag.LIST /* 6 */:
                super("Unable to move file or directory: ".concat(str), null);
                break;
            case BinaryTag.MAP /* 7 */:
                super(jv1.g("Unable to read from a file handle: '", str, "'"), null);
                break;
            case 8:
                super("Unable to upload a file: ".concat(str), null);
                break;
            case 16:
                super(jv1.g("No permission to watch path '", str, "'"), null);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public tl2(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Exception r7) {
        /*
            r3 = this;
            r5.getClass()
            r6.getClass()
            if (r4 != 0) goto La
            java.lang.String r4 = "unknown"
        La:
            java.lang.String r0 = "' under keychain: '"
            java.lang.String r1 = "'. Caused by: "
            java.lang.String r2 = "An error occurred when writing to key: '"
            java.lang.StringBuilder r5 = defpackage.jv1.h(r2, r5, r0, r6, r1)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tl2.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.Exception):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl2(p71 p71Var) {
        super("Unsupported type: '" + p71Var + "'", null);
        p71Var.getClass();
    }
}
