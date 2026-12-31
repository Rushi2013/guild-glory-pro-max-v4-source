package androidx.compose.foundation.text.modifiers;
/* compiled from: SelectionController.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0010\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "", "layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/text/TextLayoutResult;)V", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "shouldClip", "", "getShouldClip", "()Z", "getTextLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "copy", "getPathForRange", "Landroidx/compose/ui/graphics/Path;", "start", "", "end", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class StaticTextSelectionParams {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.Companion Companion = null;
    private static final androidx.compose.foundation.text.modifiers.StaticTextSelectionParams Empty = null;
    private final androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates;
    private final androidx.compose.ui.text.TextLayoutResult textLayoutResult;

    /* compiled from: SelectionController.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams$Companion;", "", "()V", "Empty", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "getEmpty", "()Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.foundation.text.modifiers.StaticTextSelectionParams getEmpty() {
                r1 = this;
                androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.access$getEmpty$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams$Companion r0 = new androidx.compose.foundation.text.modifiers.StaticTextSelectionParams$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.$stable = r0
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = new androidx.compose.foundation.text.modifiers.StaticTextSelectionParams
            r0.<init>(r1, r1)
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.Empty = r0
            return
    }

    public StaticTextSelectionParams(androidx.compose.ui.layout.LayoutCoordinates r1, androidx.compose.ui.text.TextLayoutResult r2) {
            r0 = this;
            r0.<init>()
            r0.layoutCoordinates = r1
            r0.textLayoutResult = r2
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.modifiers.StaticTextSelectionParams access$getEmpty$cp() {
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.Empty
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.text.modifiers.StaticTextSelectionParams copy$default(androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0, androidx.compose.ui.layout.LayoutCoordinates r1, androidx.compose.ui.text.TextLayoutResult r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto L13
            r4 = r3 & 1
            if (r4 == 0) goto L8
            androidx.compose.ui.layout.LayoutCoordinates r1 = r0.layoutCoordinates
        L8:
            r3 = r3 & 2
            if (r3 == 0) goto Le
            androidx.compose.ui.text.TextLayoutResult r2 = r0.textLayoutResult
        Le:
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r0.copy(r1, r2)
            return r0
        L13:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: copy"
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.foundation.text.modifiers.StaticTextSelectionParams copy(androidx.compose.ui.layout.LayoutCoordinates r2, androidx.compose.ui.text.TextLayoutResult r3) {
            r1 = this;
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = new androidx.compose.foundation.text.modifiers.StaticTextSelectionParams
            r0.<init>(r2, r3)
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getLayoutCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.layoutCoordinates
            return r0
    }

    public androidx.compose.ui.graphics.Path getPathForRange(int r2, int r3) {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.textLayoutResult
            if (r0 == 0) goto L9
            androidx.compose.ui.graphics.Path r2 = r0.getPathForRange(r2, r3)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    public boolean getShouldClip() {
            r4 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r4.textLayoutResult
            r1 = 0
            if (r0 == 0) goto L21
            androidx.compose.ui.text.TextLayoutInput r2 = r0.getLayoutInput()
            int r2 = r2.m5753getOverflowgIe3tQ8()
            androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r3 = r3.m6239getVisiblegIe3tQ8()
            boolean r2 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r2, r3)
            if (r2 != 0) goto L21
            boolean r0 = r0.getHasVisualOverflow()
            if (r0 == 0) goto L21
            r0 = 1
            r1 = r0
        L21:
            return r1
    }

    public final androidx.compose.ui.text.TextLayoutResult getTextLayoutResult() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.textLayoutResult
            return r0
    }
}
