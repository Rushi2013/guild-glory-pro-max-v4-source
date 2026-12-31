package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextFieldHandleState.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000  2\u00020\u0001:\u0001 B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0013\u001a\u00020\u0005HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u000fJ\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "", "visible", "", "position", "Landroidx/compose/ui/geometry/Offset;", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "handlesCrossed", "(ZJLandroidx/compose/ui/text/style/ResolvedTextDirection;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDirection", "()Landroidx/compose/ui/text/style/ResolvedTextDirection;", "getHandlesCrossed", "()Z", "getPosition-F1C5BW0", "()J", "J", "getVisible", "component1", "component2", "component2-F1C5BW0", "component3", "component4", "copy", "copy-ubNVwUQ", "(ZJLandroidx/compose/ui/text/style/ResolvedTextDirection;Z)Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "equals", "other", "hashCode", "", "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldHandleState {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion Companion = null;
    private static final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState Hidden = null;
    private final androidx.compose.ui.text.style.ResolvedTextDirection direction;
    private final boolean handlesCrossed;
    private final long position;
    private final boolean visible;

    /* compiled from: TextFieldHandleState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState$Companion;", "", "()V", "Hidden", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "getHidden", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState getHidden() {
                r1 = this;
                androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.access$getHidden$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion = r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r1.m3614getUnspecifiedF1C5BW0()
            androidx.compose.ui.text.style.ResolvedTextDirection r6 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            r7 = 0
            r8 = 0
            r3 = 0
            r2 = r0
            r2.<init>(r3, r4, r6, r7, r8)
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Hidden = r0
            return
    }

    private TextFieldHandleState(boolean r1, long r2, androidx.compose.ui.text.style.ResolvedTextDirection r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.visible = r1
            r0.position = r2
            r0.direction = r4
            r0.handlesCrossed = r5
            return
    }

    public /* synthetic */ TextFieldHandleState(boolean r1, long r2, androidx.compose.ui.text.style.ResolvedTextDirection r4, boolean r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState access$getHidden$cp() {
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Hidden
            return r0
    }

    /* renamed from: copy-ubNVwUQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState m1241copyubNVwUQ$default(androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r3, boolean r4, long r5, androidx.compose.ui.text.style.ResolvedTextDirection r7, boolean r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            boolean r4 = r3.visible
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            long r5 = r3.position
        Lc:
            r0 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            androidx.compose.ui.text.style.ResolvedTextDirection r7 = r3.direction
        L13:
            r10 = r7
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            boolean r8 = r3.handlesCrossed
        L1a:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r0
            r9 = r10
            r10 = r2
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r3 = r5.m1243copyubNVwUQ(r6, r7, r9, r10)
            return r3
    }

    public final boolean component1() {
            r1 = this;
            boolean r0 = r1.visible
            return r0
    }

    /* renamed from: component2-F1C5BW0  reason: not valid java name */
    public final long m1242component2F1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public final androidx.compose.ui.text.style.ResolvedTextDirection component3() {
            r1 = this;
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r1.direction
            return r0
    }

    public final boolean component4() {
            r1 = this;
            boolean r0 = r1.handlesCrossed
            return r0
    }

    /* renamed from: copy-ubNVwUQ  reason: not valid java name */
    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState m1243copyubNVwUQ(boolean r9, long r10, androidx.compose.ui.text.style.ResolvedTextDirection r12, boolean r13) {
            r8 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r7 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r4, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r8 = (androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState) r8
            boolean r1 = r7.visible
            boolean r3 = r8.visible
            if (r1 == r3) goto L13
            return r2
        L13:
            long r3 = r7.position
            long r5 = r8.position
            boolean r1 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r3, r5)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r7.direction
            androidx.compose.ui.text.style.ResolvedTextDirection r3 = r8.direction
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r1 = r7.handlesCrossed
            boolean r8 = r8.handlesCrossed
            if (r1 == r8) goto L2c
            return r2
        L2c:
            return r0
    }

    public final androidx.compose.ui.text.style.ResolvedTextDirection getDirection() {
            r1 = this;
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = r1.direction
            return r0
    }

    public final boolean getHandlesCrossed() {
            r1 = this;
            boolean r0 = r1.handlesCrossed
            return r0
    }

    /* renamed from: getPosition-F1C5BW0  reason: not valid java name */
    public final long m1244getPositionF1C5BW0() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    public final boolean getVisible() {
            r1 = this;
            boolean r0 = r1.visible
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.visible
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.position
            int r1 = androidx.compose.ui.geometry.Offset.m3601hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r3.direction
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.handlesCrossed
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextFieldHandleState(visible="
            r0.<init>(r1)
            boolean r1 = r3.visible
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", position="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.position
            java.lang.String r1 = androidx.compose.ui.geometry.Offset.m3607toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", direction="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.style.ResolvedTextDirection r1 = r3.direction
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", handlesCrossed="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.handlesCrossed
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
