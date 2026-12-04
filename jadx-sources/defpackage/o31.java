package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class o31 extends File implements n93 {
    public final Uri h;
    public final ex i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o31(Uri uri) {
        super(URI.create(uri.toString()));
        uri.getClass();
        this.h = uri;
        this.i = new ex(this, 2);
    }

    @Override // defpackage.n93
    public final OutputStream a(boolean z) {
        return new FileOutputStream(this, z);
    }

    @Override // defpackage.n93
    public final List b() {
        File[] listFiles = listFiles();
        if (listFiles == null) {
            return zc0.h;
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        for (File file : listFiles) {
            file.getClass();
            arrayList.add(new o31(Uri.fromFile(file)));
        }
        return arrayList;
    }

    @Override // defpackage.n93
    public final fr0 c() {
        return this.i;
    }

    @Override // defpackage.n93
    public final Uri d(xa xaVar) {
        Uri d = fi0.d(xaVar.d().getApplication(), xaVar.d().getApplication().getPackageName() + ".FileSystemFileProvider", this);
        d.getClass();
        return d;
    }

    @Override // defpackage.n93
    public final InputStream e() {
        return new FileInputStream(this);
    }

    @Override // defpackage.n93
    public final Object f(a60 a60Var, xj0 xj0Var) {
        return c().z(a60Var, xj0Var);
    }

    @Override // defpackage.n93
    public final n93 g(String str, String str2) {
        str2.getClass();
        File file = new File(this, str2);
        file.createNewFile();
        return new o31(Uri.fromFile(file));
    }

    @Override // defpackage.n93
    public final Long getCreationTime() {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        String path = getPath();
        path.getClass();
        Path path2 = Paths.get(path, new String[0]);
        path2.getClass();
        BasicFileAttributes readAttributes = Files.readAttributes(path2, (Class<BasicFileAttributes>) BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0));
        readAttributes.getClass();
        int i = ab0.k;
        return Long.valueOf(ab0.d(n20.l0(readAttributes.creationTime().toMillis(), cb0.MILLISECONDS)));
    }

    @Override // defpackage.n93
    public final String getFileName() {
        return getName();
    }

    @Override // defpackage.n93
    public final String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(getPath());
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // defpackage.n93
    public final ParcelFileDescriptor h(String str) {
        Object cj2Var;
        int i;
        try {
            if (str.equals("r")) {
                i = 268435456;
            } else {
                if (!str.equals("w")) {
                    return null;
                }
                i = 738197504;
            }
            cj2Var = ParcelFileDescriptor.open(this, i);
        } catch (Throwable th) {
            cj2Var = new cj2(th);
        }
        return (ParcelFileDescriptor) (cj2Var instanceof cj2 ? null : cj2Var);
    }

    @Override // defpackage.n93
    public final boolean i() {
        File[] listFiles;
        if (isDirectory() && (listFiles = listFiles()) != null) {
            for (File file : listFiles) {
                file.getClass();
                vk0.Q(file);
            }
        }
        return delete();
    }

    @Override // defpackage.n93
    public final zp2 j() {
        return new d53(new qk0(this, uk0.h, (wk0) null), new xp(12));
    }

    @Override // defpackage.n93
    public final n93 k(String str) {
        File file = new File(this, str);
        file.mkdir();
        return new o31(Uri.fromFile(file));
    }

    @Override // defpackage.n93
    public final /* bridge */ /* synthetic */ Long l() {
        return Long.valueOf(lastModified());
    }

    @Override // defpackage.n93
    public final Uri m() {
        return this.h;
    }

    public final n93 n() {
        Uri fromFile;
        File parentFile = getParentFile();
        if (parentFile == null || (fromFile = Uri.fromFile(parentFile)) == null) {
            return null;
        }
        return new o31(fromFile);
    }
}
