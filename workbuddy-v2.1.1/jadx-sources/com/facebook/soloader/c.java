package com.facebook.soloader;

import defpackage.u93;
import defpackage.ug0;
import defpackage.vg0;
import defpackage.vh0;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class c extends e {
    public ug0[] h;
    public final ZipFile i;
    public final vg0 j;
    public final /* synthetic */ vg0 k;

    public c(vg0 vg0Var, vg0 vg0Var2) {
        this.k = vg0Var;
        this.i = new ZipFile(vg0Var.e);
        this.j = vg0Var2;
    }

    @Override // com.facebook.soloader.e, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.close();
    }

    @Override // com.facebook.soloader.e
    public final u93[] j() {
        ug0[] ug0VarArr = this.h;
        if (ug0VarArr != null) {
            return ug0VarArr;
        }
        ug0[] n = n();
        this.h = n;
        return n;
    }

    @Override // com.facebook.soloader.e
    public final void m(File file) {
        ug0[] ug0VarArr = this.h;
        if (ug0VarArr == null) {
            ug0VarArr = n();
            this.h = ug0VarArr;
        }
        byte[] bArr = new byte[32768];
        for (ug0 ug0Var : ug0VarArr) {
            InputStream inputStream = this.i.getInputStream(ug0Var.j);
            try {
                vh0 vh0Var = new vh0(ug0Var, inputStream);
                inputStream = null;
                try {
                    e.b(vh0Var, bArr, file);
                    vh0Var.close();
                } finally {
                }
            } catch (Throwable th) {
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        }
    }

    public final ug0[] n() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashMap hashMap = new HashMap();
        Pattern compile = Pattern.compile(this.k.f);
        String[] supportedAbis = SysUtil$MarshmallowSysdeps.getSupportedAbis();
        Enumeration<? extends ZipEntry> entries = this.i.entries();
        while (entries.hasMoreElements()) {
            ZipEntry nextElement = entries.nextElement();
            Matcher matcher = compile.matcher(nextElement.getName());
            if (matcher.matches()) {
                int groupCount = matcher.groupCount();
                String group = matcher.group(groupCount - 1);
                String group2 = matcher.group(groupCount);
                int i = 0;
                while (true) {
                    if (i >= supportedAbis.length) {
                        i = -1;
                        break;
                    }
                    String str = supportedAbis[i];
                    if (str != null && group.equals(str)) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    linkedHashSet.add(group);
                    ug0 ug0Var = (ug0) hashMap.get(group2);
                    if (ug0Var == null || i < ug0Var.k) {
                        hashMap.put(group2, new ug0(group2, nextElement, i));
                    }
                }
            }
        }
        this.j.getClass();
        ug0[] ug0VarArr = (ug0[]) hashMap.values().toArray(new ug0[hashMap.size()]);
        Arrays.sort(ug0VarArr);
        return ug0VarArr;
    }
}
