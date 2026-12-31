package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextPreparedSelection.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "", "()V", "cachedX", "", "getCachedX", "()F", "setCachedX", "(F)V", "resetCachedX", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldPreparedSelectionState {
    public static final int $stable = 8;
    private float cachedX;

    static {
            return
    }

    public TextFieldPreparedSelectionState() {
            r1 = this;
            r1.<init>()
            r0 = 2143289344(0x7fc00000, float:NaN)
            r1.cachedX = r0
            return
    }

    public final float getCachedX() {
            r1 = this;
            float r0 = r1.cachedX
            return r0
    }

    public final void resetCachedX() {
            r1 = this;
            r0 = 2143289344(0x7fc00000, float:NaN)
            r1.cachedX = r0
            return
    }

    public final void setCachedX(float r1) {
            r0 = this;
            r0.cachedX = r1
            return
    }
}
