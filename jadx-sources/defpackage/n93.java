package defpackage;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public interface n93 {
    OutputStream a(boolean z);

    List b();

    fr0 c();

    Uri d(xa xaVar);

    boolean delete();

    InputStream e();

    boolean exists();

    Object f(a60 a60Var, xj0 xj0Var);

    n93 g(String str, String str2);

    Long getCreationTime();

    String getFileName();

    String getType();

    ParcelFileDescriptor h(String str);

    boolean i();

    boolean isDirectory();

    boolean isFile();

    zp2 j();

    n93 k(String str);

    Long l();

    long length();

    Uri m();
}
