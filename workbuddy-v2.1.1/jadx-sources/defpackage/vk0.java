package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class vk0 extends zk2 {
    public static boolean O(File file, File file2) {
        k kVar = k.v;
        if (!file.exists()) {
            kVar.invoke(file, new g1(file, null, "The source file doesn't exist."));
            throw null;
        }
        try {
            ok0 ok0Var = new ok0(new qk0(file, uk0.h, new wk0(0, kVar)));
            while (ok0Var.hasNext()) {
                File file3 = (File) ok0Var.next();
                if (!file3.exists()) {
                    kVar.invoke(file3, new g1(file3, null, "The source file doesn't exist."));
                    throw null;
                }
                File file4 = new File(file2, S(file3, file));
                if (file4.exists() && (!file3.isDirectory() || !file4.isDirectory())) {
                    if (file4.isDirectory()) {
                        if (!Q(file4)) {
                            kVar.invoke(file4, new g1(file3, file4, "The destination file already exists."));
                            throw null;
                        }
                    } else if (!file4.delete()) {
                        kVar.invoke(file4, new g1(file3, file4, "The destination file already exists."));
                        throw null;
                    }
                }
                if (file3.isDirectory()) {
                    file4.mkdirs();
                } else {
                    P(file3, file4, 4);
                    if (file4.length() != file3.length()) {
                        kVar.invoke(file3, new IOException("Source file wasn't copied completely, length of destination file differs."));
                        throw null;
                    }
                }
            }
            return true;
        } catch (q13 unused) {
            return false;
        }
    }

    public static void P(File file, File file2, int i) {
        boolean z = (i & 2) == 0;
        if (!file.exists()) {
            throw new g1(file, null, "The source file doesn't exist.");
        }
        if (file2.exists()) {
            if (!z) {
                throw new g1(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new g1(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (!file2.mkdirs()) {
                throw new p10(file, file2, "Failed to create target directory.");
            }
            return;
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                ij.g(fileInputStream, fileOutputStream, 8192);
                fileOutputStream.close();
                fileInputStream.close();
            } finally {
            }
        } finally {
        }
    }

    public static boolean Q(File file) {
        ok0 ok0Var = new ok0(new qk0(file, uk0.i, (wk0) null));
        while (true) {
            boolean z = true;
            while (ok0Var.hasNext()) {
                File file2 = (File) ok0Var.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                        break;
                    }
                }
                z = false;
            }
            return z;
        }
    }

    public static final xh0 R(xh0 xh0Var) {
        File file = xh0Var.a;
        List<File> list = xh0Var.b;
        ArrayList arrayList = new ArrayList(list.size());
        for (File file2 : list) {
            String name = file2.getName();
            if (!a21.h(name, ".")) {
                if (!a21.h(name, "..")) {
                    arrayList.add(file2);
                } else if (arrayList.isEmpty() || a21.h(((File) us.q0(arrayList)).getName(), "..")) {
                    arrayList.add(file2);
                }
            }
        }
        return new xh0(file, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String S(java.io.File r14, java.io.File r15) {
        /*
            xh0 r0 = defpackage.zk2.J(r14)
            xh0 r0 = R(r0)
            java.util.List r1 = r0.b
            xh0 r2 = defpackage.zk2.J(r15)
            xh0 r2 = R(r2)
            java.util.List r3 = r2.b
            java.io.File r0 = r0.a
            java.io.File r2 = r2.a
            boolean r0 = r0.equals(r2)
            r2 = 0
            if (r0 != 0) goto L21
        L1f:
            r0 = r2
            goto L8a
        L21:
            int r0 = r3.size()
            int r4 = r1.size()
            int r5 = java.lang.Math.min(r4, r0)
            r6 = 0
        L2e:
            if (r6 >= r5) goto L41
            java.lang.Object r7 = r1.get(r6)
            java.lang.Object r8 = r3.get(r6)
            boolean r7 = defpackage.a21.h(r7, r8)
            if (r7 == 0) goto L41
            int r6 = r6 + 1
            goto L2e
        L41:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r5 = r0 + (-1)
            if (r6 > r5) goto L6c
        L4a:
            java.lang.Object r7 = r3.get(r5)
            java.io.File r7 = (java.io.File) r7
            java.lang.String r7 = r7.getName()
            java.lang.String r9 = ".."
            boolean r7 = defpackage.a21.h(r7, r9)
            if (r7 == 0) goto L5d
            goto L1f
        L5d:
            r8.append(r9)
            if (r5 == r6) goto L67
            char r7 = java.io.File.separatorChar
            r8.append(r7)
        L67:
            if (r5 == r6) goto L6c
            int r5 = r5 + (-1)
            goto L4a
        L6c:
            if (r6 >= r4) goto L86
            if (r6 >= r0) goto L75
            char r0 = java.io.File.separatorChar
            r8.append(r0)
        L75:
            java.util.List r7 = defpackage.us.e0(r6, r1)
            java.lang.String r9 = java.io.File.separator
            r9.getClass()
            r12 = 0
            r13 = 124(0x7c, float:1.74E-43)
            r10 = 0
            r11 = 0
            defpackage.us.n0(r7, r8, r9, r10, r11, r12, r13)
        L86:
            java.lang.String r0 = r8.toString()
        L8a:
            if (r0 == 0) goto L8d
            return r0
        L8d:
            java.lang.String r0 = " and "
            r1 = 46
            java.lang.String r3 = "this and base files have different roots: "
            defpackage.ya.d(r1, r14, r0, r15, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk0.S(java.io.File, java.io.File):java.lang.String");
    }
}
