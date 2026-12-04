package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.imageutils.JfifUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class ah1 extends eh1 implements h33 {
    public static final String[] d = {"_id", "_data"};
    public static final String[] e = {"_data"};
    public static final Rect f = new Rect(0, 0, 512, 384);
    public static final Rect g = new Rect(0, 0, 96, 96);
    public final ContentResolver c;

    public ah1(Executor executor, jp0 jp0Var, ContentResolver contentResolver) {
        super(executor, jp0Var);
        this.c = contentResolver;
    }

    @Override // defpackage.h33
    public final boolean a(ki2 ki2Var) {
        Rect rect = f;
        return tx2.J(rect.width(), rect.height(), ki2Var);
    }

    @Override // defpackage.eh1
    public final ed0 d(xy0 xy0Var) {
        ki2 ki2Var;
        Cursor query;
        ed0 f2;
        int autoRotateAngleFromOrientation;
        Uri uri = xy0Var.b;
        Uri uri2 = ha3.a;
        String uri3 = uri.toString();
        if ((!uri3.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !uri3.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) || (ki2Var = xy0Var.h) == null || (query = this.c.query(uri, d, null, null, null)) == null) {
            return null;
        }
        try {
            if (!query.moveToFirst() || (f2 = f(ki2Var, query.getLong(query.getColumnIndex("_id")))) == null) {
                query.close();
                return null;
            }
            int columnIndex = query.getColumnIndex("_data");
            if (columnIndex >= 0) {
                String string = query.getString(columnIndex);
                if (string != null) {
                    try {
                        autoRotateAngleFromOrientation = JfifUtil.getAutoRotateAngleFromOrientation(new ExifInterface(string).getAttributeInt("Orientation", 1));
                    } catch (IOException e2) {
                        wg0.d(ah1.class, e2, "Unable to retrieve thumbnail rotation for %s", string);
                    }
                    f2.j = autoRotateAngleFromOrientation;
                }
                autoRotateAngleFromOrientation = 0;
                f2.j = autoRotateAngleFromOrientation;
            }
            query.close();
            return f2;
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    @Override // defpackage.eh1
    public final String e() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    public final ed0 f(ki2 ki2Var, long j) {
        int i;
        Cursor queryMiniThumbnail;
        int columnIndex;
        Rect rect = g;
        if (tx2.J(rect.width(), rect.height(), ki2Var)) {
            i = 3;
        } else {
            Rect rect2 = f;
            i = tx2.J(rect2.width(), rect2.height(), ki2Var) ? 1 : 0;
        }
        if (i == 0 || (queryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.c, j, i, e)) == null) {
            return null;
        }
        try {
            if (queryMiniThumbnail.moveToFirst() && (columnIndex = queryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String string = queryMiniThumbnail.getString(columnIndex);
                string.getClass();
                if (new File(string).exists()) {
                    return c(new FileInputStream(string), (int) new File(string).length());
                }
            }
            return null;
        } finally {
            queryMiniThumbnail.close();
        }
    }
}
