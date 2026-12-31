package androidx.compose.foundation.text.input.internal;
/* compiled from: CodepointTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/text/input/internal/SingleLineCodepointTransformation;", "Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "()V", "CARRIAGE_RETURN", "", "LINE_FEED", "WHITESPACE", "ZERO_WIDTH_SPACE", "toString", "", "transform", "codepointIndex", "codepoint", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SingleLineCodepointTransformation implements androidx.compose.foundation.text.input.internal.CodepointTransformation {
    public static final int $stable = 0;
    private static final int CARRIAGE_RETURN = 13;
    public static final androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation INSTANCE = null;
    private static final int LINE_FEED = 10;
    private static final int WHITESPACE = 32;
    private static final int ZERO_WIDTH_SPACE = 65279;

    static {
            androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation r0 = new androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation
            r0.<init>()
            androidx.compose.foundation.text.input.internal.SingleLineCodepointTransformation.INSTANCE = r0
            return
    }

    private SingleLineCodepointTransformation() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "SingleLineCodepointTransformation"
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.CodepointTransformation
    public int transform(int r1, int r2) {
            r0 = this;
            r1 = 10
            if (r2 != r1) goto L7
            r1 = 32
            return r1
        L7:
            r1 = 13
            if (r2 != r1) goto Lf
            r1 = 65279(0xfeff, float:9.1475E-41)
            return r1
        Lf:
            return r2
    }
}
