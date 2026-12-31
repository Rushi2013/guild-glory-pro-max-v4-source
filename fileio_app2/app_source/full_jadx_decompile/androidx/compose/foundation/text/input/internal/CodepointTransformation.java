package androidx.compose.foundation.text.input.internal;
/* compiled from: CodepointTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bá\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CodepointTransformation;", "", "transform", "", "codepointIndex", "codepoint", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface CodepointTransformation {
    public static final androidx.compose.foundation.text.input.internal.CodepointTransformation.Companion Companion = null;

    /* compiled from: CodepointTransformation.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CodepointTransformation$Companion;", "", "()V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.text.input.internal.CodepointTransformation.Companion $$INSTANCE = null;

        static {
                androidx.compose.foundation.text.input.internal.CodepointTransformation$Companion r0 = new androidx.compose.foundation.text.input.internal.CodepointTransformation$Companion
                r0.<init>()
                androidx.compose.foundation.text.input.internal.CodepointTransformation.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.CodepointTransformation$Companion r0 = androidx.compose.foundation.text.input.internal.CodepointTransformation.Companion.$$INSTANCE
            androidx.compose.foundation.text.input.internal.CodepointTransformation.Companion = r0
            return
    }

    int transform(int r1, int r2);
}
