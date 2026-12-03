package com.facebook.imageutils;

import defpackage.y01;
import defpackage.z01;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imageutils/WebpUtil;", "", "Ljava/io/InputStream;", "stream", "Lkotlin/Pair;", "", "getSize", "(Ljava/io/InputStream;)Lkotlin/Pair;", "get2BytesAsInt", "(Ljava/io/InputStream;)I", "imagepipeline-base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WebpUtil {
    public static final WebpUtil INSTANCE = new WebpUtil();

    public static boolean a(byte[] bArr, String str) {
        int nextInt;
        if (bArr.length == str.length()) {
            Iterable z01Var = new z01(0, bArr.length - 1, 1);
            if (!(z01Var instanceof Collection) || !((Collection) z01Var).isEmpty()) {
                Iterator it = z01Var.iterator();
                do {
                    y01 y01Var = (y01) it;
                    if (y01Var.j) {
                        nextInt = y01Var.nextInt();
                    }
                } while (((byte) str.charAt(nextInt)) == bArr[nextInt]);
            }
            return true;
        }
        return false;
    }

    public static void b(InputStream inputStream) {
        inputStream.read();
        inputStream.read();
        inputStream.read();
        inputStream.read();
    }

    public static Pair c(InputStream inputStream) {
        inputStream.skip(7L);
        int read = inputStream.read() & 255;
        int read2 = inputStream.read() & 255;
        int read3 = inputStream.read() & 255;
        if (read == 157 && read2 == 1 && read3 == 42) {
            return new Pair(Integer.valueOf(get2BytesAsInt(inputStream)), Integer.valueOf(get2BytesAsInt(inputStream)));
        }
        return null;
    }

    public static Pair d(InputStream inputStream) {
        b(inputStream);
        if ((inputStream.read() & 255) != 47) {
            return null;
        }
        int read = inputStream.read() & 255;
        int read2 = inputStream.read();
        return new Pair(Integer.valueOf((read | ((read2 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & 255) << 2) | ((read2 & JfifUtil.MARKER_SOFn) >> 6)) + 1));
    }

    public static Pair e(InputStream inputStream) {
        inputStream.skip(8L);
        return new Pair(Integer.valueOf(((inputStream.read() & 255) | ((inputStream.read() & 255) << 8) | ((inputStream.read() & 255) << 16)) + 1), Integer.valueOf((((inputStream.read() & 255) << 16) | ((inputStream.read() & 255) << 8) | (inputStream.read() & 255)) + 1));
    }

    public static final int get2BytesAsInt(InputStream stream) {
        stream.getClass();
        WebpUtil webpUtil = INSTANCE;
        webpUtil.getClass();
        int read = stream.read() & 255;
        webpUtil.getClass();
        return ((stream.read() & 255) << 8) | read;
    }

    public static final Pair<Integer, Integer> getSize(InputStream stream) {
        Pair<Integer, Integer> c;
        stream.getClass();
        byte[] bArr = new byte[4];
        try {
            try {
                stream.read(bArr);
                INSTANCE.getClass();
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (a(bArr, "RIFF")) {
                b(stream);
                stream.read(bArr);
                if (a(bArr, "WEBP")) {
                    stream.read(bArr);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < 4; i++) {
                        sb.append((char) (bArr[i] & 65535));
                    }
                    String sb2 = sb.toString();
                    int hashCode = sb2.hashCode();
                    if (hashCode == 2640674) {
                        if (sb2.equals("VP8 ")) {
                            INSTANCE.getClass();
                            c = c(stream);
                        }
                        stream.close();
                        return null;
                    }
                    if (hashCode != 2640718) {
                        if (hashCode == 2640730 && sb2.equals("VP8X")) {
                            INSTANCE.getClass();
                            c = e(stream);
                        }
                        try {
                            stream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return null;
                    }
                    if (!sb2.equals("VP8L")) {
                        stream.close();
                        return null;
                    }
                    INSTANCE.getClass();
                    c = d(stream);
                    try {
                        stream.close();
                        return c;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        return c;
                    }
                }
            }
            try {
                return null;
            } catch (IOException e4) {
                return null;
            }
        } finally {
            try {
                stream.close();
            } catch (IOException e42) {
                e42.printStackTrace();
            }
        }
    }
}
