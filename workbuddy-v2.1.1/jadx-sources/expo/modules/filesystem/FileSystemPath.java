package expo.modules.filesystem;

import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import com.facebook.react.bridge.ReactApplicationContext;
import defpackage.a20;
import defpackage.a21;
import defpackage.bl0;
import defpackage.bs;
import defpackage.d53;
import defpackage.ez2;
import defpackage.fi0;
import defpackage.fw;
import defpackage.fy;
import defpackage.hi0;
import defpackage.jv1;
import defpackage.k80;
import defpackage.l20;
import defpackage.n93;
import defpackage.o31;
import defpackage.pc;
import defpackage.q;
import defpackage.sa0;
import defpackage.st2;
import defpackage.tk2;
import defpackage.tl2;
import defpackage.us;
import defpackage.vk0;
import defpackage.vs;
import defpackage.wa2;
import defpackage.wc;
import defpackage.xa;
import defpackage.xj0;
import defpackage.xp;
import defpackage.yh0;
import defpackage.yx2;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lexpo/modules/filesystem/FileSystemPath;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class FileSystemPath extends SharedObject {
    public Uri j;
    public n93 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemPath(Uri uri) {
        super(null);
        uri.getClass();
        this.j = uri;
    }

    public final void D() {
        O(yh0.i);
        if (!J().exists()) {
            throw new tl2(st2.i("uri '", J().m(), "' does not exist"), 3);
        }
        if (J().isDirectory()) {
            if (!J().i()) {
                throw new tl2(st2.i("failed to delete '", J().m(), "'"), 3);
            }
        } else if (!J().delete()) {
            throw new tl2(st2.i("failed to delete '", J().m(), "'"), 3);
        }
    }

    public final n93 J() {
        ReactApplicationContext f;
        n93 wcVar;
        n93 n93Var = this.k;
        if (a21.h(n93Var != null ? n93Var.m() : null, this.j)) {
            return n93Var;
        }
        xa m = m();
        if (m == null || (f = m.b.f()) == null) {
            throw new bs(16);
        }
        Uri uri = this.j;
        uri.getClass();
        if (a21.I(uri) && (DocumentsContract.isDocumentUri(f, uri) || DocumentsContract.isTreeUri(uri))) {
            wcVar = new tk2(f, this.j);
        } else {
            boolean I = a21.I(this.j);
            Uri uri2 = this.j;
            if (I) {
                wcVar = new fw(f, uri2);
            } else {
                uri2.getClass();
                wcVar = a21.h(uri2.getScheme(), "asset") ? new wc(f, this.j) : new o31(this.j);
            }
        }
        this.k = wcVar;
        return wcVar;
    }

    public final File K() {
        if (a21.I(this.j)) {
            throw new Exception(jv1.e(this.j, "This method cannot be used with content URIs: "));
        }
        Object J = J();
        J.getClass();
        return (File) J;
    }

    public final File L() {
        ReactApplicationContext f;
        String authority;
        String b1;
        ProviderInfo resolveContentProvider;
        Object obj;
        boolean z;
        xa m = m();
        if (m == null || (f = m.b.f()) == null || (authority = this.j.getAuthority()) == null || (resolveContentProvider = f.getPackageManager().resolveContentProvider((b1 = yx2.b1(authority, '@')), 0)) == null || !a21.h(resolveContentProvider.packageName, f.getPackageName())) {
            return null;
        }
        List<String> pathSegments = this.j.getPathSegments();
        if (pathSegments.size() < 2) {
            return null;
        }
        String str = (String) us.i0(pathSegments);
        sa0 sa0Var = new sa0(new bl0(new d53(new pc(1, vs.P(f.getFilesDir(), f.getCacheDir())), new q(3, us.o0(us.e0(1, pathSegments), "/", null, null, null, 62))), true, new xp(9)));
        while (true) {
            if (!sa0Var.hasNext()) {
                obj = null;
                break;
            }
            obj = sa0Var.next();
            File file = (File) ((Pair) obj).i;
            file.getClass();
            str.getClass();
            try {
                List<String> pathSegments2 = fi0.d(f, b1, file).getPathSegments();
                pathSegments2.getClass();
                z = a21.h(us.k0(pathSegments2), str);
            } catch (IllegalArgumentException unused) {
                z = false;
            }
            if (z) {
                break;
            }
        }
        Pair pair = (Pair) obj;
        if (pair != null) {
            return (File) pair.i;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(expo.modules.filesystem.FileSystemPath r10, expo.modules.filesystem.RelocationOptions r11, defpackage.rw r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.yj0
            if (r0 == 0) goto L13
            r0 = r12
            yj0 r0 = (defpackage.yj0) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            yj0 r0 = new yj0
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.h
            int r1 = r0.j
            r2 = 1
            if (r1 == 0) goto L2d
            if (r1 != r2) goto L26
            defpackage.f73.f0(r12)
            r4 = r9
            goto L57
        L26:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.w82.r(r9)
            r9 = 0
            return r9
        L2d:
            defpackage.f73.f0(r12)
            r9.P()
            r10.P()
            yh0 r12 = defpackage.yh0.i
            r9.O(r12)
            r10.O(r12)
            l20 r12 = defpackage.k80.a
            a20 r12 = defpackage.a20.h
            xj0 r3 = new xj0
            r8 = 1
            r7 = 0
            r4 = r9
            r5 = r10
            r6 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r0.j = r2
            java.lang.Object r12 = defpackage.wa2.i0(r12, r3, r0)
            fy r9 = defpackage.fy.h
            if (r12 != r9) goto L57
            return r9
        L57:
            android.net.Uri r12 = (android.net.Uri) r12
            r4.j = r12
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.filesystem.FileSystemPath.M(expo.modules.filesystem.FileSystemPath, expo.modules.filesystem.RelocationOptions, rw):java.lang.Object");
    }

    public final void N(String str) {
        str.getClass();
        P();
        O(yh0.i);
        a21.f0(str);
        File parentFile = K().getParentFile();
        if (parentFile == null) {
            throw new tl2("parent directory does not exist", 2);
        }
        String canonicalPath = parentFile.getCanonicalPath();
        File file = new File(parentFile, str);
        File parentFile2 = file.getCanonicalFile().getParentFile();
        if (!a21.h(parentFile2 != null ? parentFile2.getCanonicalPath() : null, canonicalPath)) {
            throw new tl2("child path escapes parent directory", 2);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Path path = K().toPath();
            path.getClass();
            Path path2 = file.toPath();
            path2.getClass();
            Files.move(path, path2, (CopyOption[]) Arrays.copyOf(new CopyOption[0], 0)).getClass();
        } else {
            vk0.P(K(), file, 6);
            K().delete();
        }
        String uri = this.j.toString();
        uri.getClass();
        String uri2 = Uri.parse(uri.substring(0, yx2.O0(yx2.g1(uri, '/'), '/', 0, 6) + 1)).buildUpon().appendPath(str).build().toString();
        uri2.getClass();
        if (this instanceof FileSystemDirectory) {
            uri2 = uri2.concat("/");
        }
        Uri parse = Uri.parse(uri2);
        parse.getClass();
        this.j = parse;
    }

    public final void O(yh0 yh0Var) {
        yh0Var.getClass();
        if (!r(yh0Var)) {
            throw new hi0(jv1.g("Missing '", yh0Var.name(), "' permission for accessing the file."), (Throwable) null);
        }
    }

    public abstract void P();

    public final boolean r(yh0 yh0Var) {
        yh0Var.getClass();
        if (a21.I(this.j)) {
            try {
                File L = L();
                if (L == null) {
                    return true;
                }
                String path = L.getPath();
                path.getClass();
                return u(path, yh0Var);
            } catch (IOException unused) {
                return false;
            }
        }
        Uri uri = this.j;
        uri.getClass();
        if (a21.h(uri.getScheme(), "asset")) {
            return true;
        }
        String path2 = K().getPath();
        path2.getClass();
        return u(path2, yh0Var);
    }

    public final boolean u(String str, yh0 yh0Var) {
        EnumSet noneOf;
        ReactApplicationContext f;
        xa m = m();
        if (m != null) {
            m.c();
            xa m2 = m();
            if (m2 == null || (f = m2.b.f()) == null) {
                throw new bs(16);
            }
            noneOf = FilePermissionService.a(f, str);
        } else {
            noneOf = EnumSet.noneOf(yh0.class);
        }
        return noneOf.contains(yh0Var);
    }

    public final Object y(FileSystemPath fileSystemPath, RelocationOptions relocationOptions, ez2 ez2Var) {
        P();
        fileSystemPath.P();
        O(yh0.h);
        fileSystemPath.O(yh0.i);
        l20 l20Var = k80.a;
        Object i0 = wa2.i0(a20.h, new xj0(this, fileSystemPath, relocationOptions, null, 0), ez2Var);
        return i0 == fy.h ? i0 : Unit.INSTANCE;
    }
}
