package defpackage;

import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
/* loaded from: classes.dex */
public final class qz extends eh1 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qz(Executor executor, jp0 jp0Var, int i) {
        super(executor, jp0Var);
        this.c = i;
    }

    @Override // defpackage.eh1
    public final ed0 d(xy0 xy0Var) {
        boolean equals;
        byte[] bytes;
        switch (this.c) {
            case 0:
                String uri = xy0Var.b.toString();
                aq1.l(Boolean.valueOf(uri.substring(0, 5).equals("data:")));
                int indexOf = uri.indexOf(44);
                String substring = uri.substring(indexOf + 1, uri.length());
                String substring2 = uri.substring(0, indexOf);
                if (substring2.contains(";")) {
                    equals = substring2.split(";")[r5.length - 1].equals("base64");
                } else {
                    equals = false;
                }
                if (equals) {
                    bytes = Base64.decode(substring, 0);
                } else {
                    String decode = Uri.decode(substring);
                    decode.getClass();
                    bytes = decode.getBytes();
                }
                return c(new ByteArrayInputStream(bytes), bytes.length);
            default:
                xy0Var.getClass();
                return c(new FileInputStream(xy0Var.b().toString()), (int) xy0Var.b().length());
        }
    }

    @Override // defpackage.eh1
    public final String e() {
        switch (this.c) {
            case 0:
                return "DataFetchProducer";
            default:
                return "LocalFileFetchProducer";
        }
    }
}
