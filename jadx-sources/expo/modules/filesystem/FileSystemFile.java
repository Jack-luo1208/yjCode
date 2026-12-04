package expo.modules.filesystem;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.a21;
import defpackage.bs;
import defpackage.fr0;
import defpackage.fw;
import defpackage.hi0;
import defpackage.ij;
import defpackage.jv1;
import defpackage.ka1;
import defpackage.n93;
import defpackage.o31;
import defpackage.pi0;
import defpackage.qi0;
import defpackage.st2;
import defpackage.tk2;
import defpackage.tl2;
import defpackage.vs;
import defpackage.wu1;
import defpackage.xa;
import defpackage.yh0;
import defpackage.zk2;
import defpackage.zo;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemFile;", "Lexpo/modules/filesystem/FileSystemPath;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FileSystemFile extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemFile(Uri uri) {
        super(uri);
        uri.getClass();
    }

    @Override // expo.modules.filesystem.FileSystemPath
    public final void P() {
        O(yh0.h);
        if (J().exists() && J().isDirectory()) {
            throw new hi0(19);
        }
    }

    public final Uri Q() {
        P();
        O(yh0.h);
        n93 J = J();
        xa m = m();
        if (m != null) {
            return J.d(m);
        }
        throw new hi0(23);
    }

    public final String R() {
        P();
        O(yh0.h);
        InputStream e = J().e();
        try {
            String encodeToString = Base64.encodeToString(ij.H(e), 2);
            encodeToString.getClass();
            e.close();
            return encodeToString;
        } finally {
        }
    }

    public final byte[] S() {
        P();
        O(yh0.h);
        InputStream e = J().e();
        try {
            byte[] H = ij.H(e);
            e.close();
            return H;
        } finally {
        }
    }

    public final void T(CreateOptions createOptions) {
        File parentFile;
        if (a21.I(this.j)) {
            throw new tl2("File.create function does not work with SAF content:// uris, use `Directory.createFile` instead", 2);
        }
        P();
        O(yh0.i);
        if (!createOptions.getOverwrite() && J().exists()) {
            throw new tl2("it already exists", 2);
        }
        if (createOptions.getOverwrite() && W()) {
            K().delete();
        }
        if (createOptions.getIntermediates() && (parentFile = K().getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (!K().createNewFile()) {
            throw new tl2("file already exists or could not be created", 2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0067 A[Catch: all -> 0x006c, LOOP:0: B:9:0x0060->B:11:0x0067, LOOP_END, TryCatch #0 {all -> 0x006c, blocks: (B:8:0x005e, B:9:0x0060, B:11:0x0067, B:13:0x006e), top: B:7:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String V(java.lang.String r4) {
        /*
            r3 = this;
            r4.getClass()
            r3.P()
            yh0 r0 = defpackage.yh0.h
            r3.O(r0)
            int r0 = r4.hashCode()
            switch(r0) {
                case -1523887726: goto L48;
                case -1523886674: goto L3b;
                case -1523884971: goto L2e;
                case 76158: goto L21;
                case 78861104: goto L14;
                default: goto L12;
            }
        L12:
            goto L83
        L14:
            java.lang.String r0 = "SHA-1"
            boolean r1 = r4.equals(r0)
            if (r1 == 0) goto L83
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r0)
            goto L54
        L21:
            java.lang.String r0 = "MD5"
            boolean r1 = r4.equals(r0)
            if (r1 == 0) goto L83
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r0)
            goto L54
        L2e:
            java.lang.String r0 = "SHA-512"
            boolean r1 = r4.equals(r0)
            if (r1 == 0) goto L83
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r0)
            goto L54
        L3b:
            java.lang.String r0 = "SHA-384"
            boolean r1 = r4.equals(r0)
            if (r1 == 0) goto L83
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r0)
            goto L54
        L48:
            java.lang.String r0 = "SHA-256"
            boolean r1 = r4.equals(r0)
            if (r1 == 0) goto L83
            java.security.MessageDigest r4 = java.security.MessageDigest.getInstance(r0)
        L54:
            n93 r3 = r3.J()
            java.io.InputStream r3 = r3.e()
            r0 = 65536(0x10000, float:9.18355E-41)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L6c
        L60:
            int r1 = r3.read(r0)     // Catch: java.lang.Throwable -> L6c
            r2 = -1
            if (r1 == r2) goto L6e
            r2 = 0
            r4.update(r0, r2, r1)     // Catch: java.lang.Throwable -> L6c
            goto L60
        L6c:
            r4 = move-exception
            goto L7d
        L6e:
            byte[] r4 = r4.digest()     // Catch: java.lang.Throwable -> L6c
            r4.getClass()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = defpackage.gv0.d(r4)     // Catch: java.lang.Throwable -> L6c
            r3.close()
            return r4
        L7d:
            throw r4     // Catch: java.lang.Throwable -> L7e
        L7e:
            r0 = move-exception
            defpackage.wu1.h(r3, r4)
            throw r0
        L83:
            tl2 r3 = new tl2
            java.lang.String r0 = "Unsupported digest algorithm: '"
            java.lang.String r1 = "'."
            java.lang.String r4 = defpackage.jv1.g(r0, r4, r1)
            r0 = 0
            r3.<init>(r4, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.FileSystemFile.V(java.lang.String):java.lang.String");
    }

    public final boolean W() {
        if (r(yh0.h)) {
            return J().isFile();
        }
        return false;
    }

    public final FileSystemFileHandle X(FileMode fileMode) {
        List w;
        ReactApplicationContext f;
        ContentResolver contentResolver;
        ReactApplicationContext f2;
        ContentResolver contentResolver2;
        Object J = J();
        if (fileMode == null) {
            fileMode = ((J instanceof tk2) || (J instanceof fw)) ? FileMode.READ : FileMode.READ_WRITE;
        }
        fileMode.getClass();
        int i = qi0.a[fileMode.ordinal()];
        yh0 yh0Var = yh0.h;
        if (i != 1) {
            yh0 yh0Var2 = yh0.i;
            if (i == 2 || i == 3 || i == 4) {
                w = zk2.w(yh0Var2);
            } else {
                if (i != 5) {
                    ka1.a();
                    return null;
                }
                w = vs.P(yh0Var, yh0Var2);
            }
        } else {
            w = zk2.w(yh0Var);
        }
        Iterator it = w.iterator();
        while (it.hasNext()) {
            O((yh0) it.next());
        }
        if (J instanceof o31) {
            FileChannel channel = new RandomAccessFile((File) J, fileMode.getRafMode()).getChannel();
            int i2 = pi0.a[fileMode.ordinal()];
            if (i2 == 1) {
                channel.position(channel.size());
            } else if (i2 == 2) {
                channel.truncate(0L);
            }
            channel.getClass();
            return new FileSystemFileHandle(channel, fileMode, null);
        }
        if (J instanceof tk2) {
            Uri uri = ((tk2) J).i;
            xa m = m();
            if (m == null || (f2 = m.b.f()) == null || (contentResolver2 = f2.getContentResolver()) == null) {
                throw new bs(16);
            }
            return fr0.k(uri, fileMode, contentResolver2);
        }
        if (!(J instanceof fw)) {
            throw new bs(jv1.e(J().m(), "File handle is not supported for "), (Throwable) null);
        }
        if (fileMode == FileMode.READ_WRITE) {
            throw new tl2(11);
        }
        try {
            Uri uri2 = ((fw) J).i;
            xa m2 = m();
            if (m2 == null || (f = m2.b.f()) == null || (contentResolver = f.getContentResolver()) == null) {
                throw new bs(16);
            }
            return fr0.k(uri2, fileMode, contentResolver);
        } catch (Exception e) {
            throw new bs(st2.i("Failed to open file handle for content:// URI: ", ((fw) J).i, ". The content provider may not support random access. Try reading the file using File.text() or File.bytes() instead."), e);
        }
    }

    public final String Y() {
        P();
        O(yh0.h);
        InputStream e = J().e();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(e, zo.a), 8192);
            try {
                String J = wu1.J(bufferedReader);
                bufferedReader.close();
                e.close();
                return J;
            } finally {
            }
        } finally {
        }
    }
}
