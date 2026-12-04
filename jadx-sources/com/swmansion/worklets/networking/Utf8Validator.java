package com.swmansion.worklets.networking;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/swmansion/worklets/networking/Utf8Validator;", "", "<init>", "()V", "remaining", "", "lower", "upper", "isComplete", "", "()Z", "feed", "bytes", "", "offset", "length", "feedByte", "byte", "start", "", "count", "nextLower", "nextUpper", "Companion", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Utf8Validator {

    @Deprecated
    public static final int CONTINUATION_LOWER = 128;

    @Deprecated
    public static final int CONTINUATION_UPPER = 191;
    private static final Companion Companion = new Companion(null);
    private int remaining;
    private int lower = 128;
    private int upper = CONTINUATION_UPPER;

    /* compiled from: r8-map-id-39300400ecafd916a698eae180c4473c1989934ddfbf083cddabf4c7fdaf56fa */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/swmansion/worklets/networking/Utf8Validator$Companion;", "", "<init>", "()V", "CONTINUATION_LOWER", "", "CONTINUATION_UPPER", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final boolean feedByte(int r9) {
        int i = this.remaining;
        if (i > 0) {
            if (r9 < this.lower || r9 > this.upper) {
                return false;
            }
            this.remaining = i - 1;
            this.lower = 128;
            this.upper = CONTINUATION_UPPER;
            return true;
        }
        if (r9 < 128) {
            return true;
        }
        if (194 <= r9 && r9 < 224) {
            this.remaining = 1;
        } else if (r9 == 224) {
            start(2, 160, CONTINUATION_UPPER);
        } else if ((225 <= r9 && r9 < 237) || (238 <= r9 && r9 < 240)) {
            this.remaining = 2;
        } else if (r9 == 237) {
            start(2, 128, 159);
        } else if (r9 == 240) {
            start(3, 144, CONTINUATION_UPPER);
        } else if (241 <= r9 && r9 < 244) {
            this.remaining = 3;
        } else {
            if (r9 != 244) {
                return false;
            }
            start(3, 128, 143);
        }
        return true;
    }

    private final void start(int count, int nextLower, int nextUpper) {
        this.remaining = count;
        this.lower = nextLower;
        this.upper = nextUpper;
    }

    public final boolean feed(byte[] bytes, int offset, int length) {
        bytes.getClass();
        int i = length + offset;
        while (offset < i) {
            if (!feedByte(bytes[offset] & 255)) {
                return false;
            }
            offset++;
        }
        return true;
    }

    public final boolean isComplete() {
        return this.remaining == 0;
    }
}
