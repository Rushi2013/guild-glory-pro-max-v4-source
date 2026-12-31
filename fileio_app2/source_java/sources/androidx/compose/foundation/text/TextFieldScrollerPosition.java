package androidx.compose.foundation.text;
/* compiled from: TextFieldScroll.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u0000 22\u00020\u0001:\u00012B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020)H\u0000¢\u0006\u0002\b*J\u0018\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020\u001eø\u0001\u0000¢\u0006\u0004\b-\u0010.J&\u0010/\u001a\u00020%2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\u0006\u00101\u001a\u00020)R+\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR+\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\u00020\u001eX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00063"}, d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "", "()V", "initialOrientation", "Landroidx/compose/foundation/gestures/Orientation;", "initial", "", "(Landroidx/compose/foundation/gestures/Orientation;F)V", "<set-?>", "maximum", "getMaximum", "()F", "setMaximum", "(F)V", "maximum$delegate", "Landroidx/compose/runtime/MutableFloatState;", "offset", "getOffset", "setOffset", "offset$delegate", "orientation", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "setOrientation", "(Landroidx/compose/foundation/gestures/Orientation;)V", "orientation$delegate", "Landroidx/compose/runtime/MutableState;", "previousCursorRect", "Landroidx/compose/ui/geometry/Rect;", "previousSelection", "Landroidx/compose/ui/text/TextRange;", "getPreviousSelection-d9O1mEE", "()J", "setPreviousSelection-5zc-tL8", "(J)V", "J", "coerceOffset", "", "cursorStart", "cursorEnd", "containerSize", "", "coerceOffset$foundation_release", "getOffsetToFollow", "selection", "getOffsetToFollow-5zc-tL8", "(J)I", "update", "cursorRect", "textFieldSize", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldScrollerPosition {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.TextFieldScrollerPosition.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.TextFieldScrollerPosition, java.lang.Object> Saver = null;
    private final androidx.compose.runtime.MutableFloatState maximum$delegate;
    private final androidx.compose.runtime.MutableFloatState offset$delegate;
    private final androidx.compose.runtime.MutableState orientation$delegate;
    private androidx.compose.ui.geometry.Rect previousCursorRect;
    private long previousSelection;

    /* compiled from: TextFieldScroll.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.TextFieldScrollerPosition, java.lang.Object> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.text.TextFieldScrollerPosition.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.TextFieldScrollerPosition$Companion r0 = new androidx.compose.foundation.text.TextFieldScrollerPosition$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.TextFieldScrollerPosition.Companion = r0
            androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$1 r0 = androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$2 r1 = androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
            androidx.compose.foundation.text.TextFieldScrollerPosition.Saver = r0
            return
    }

    public TextFieldScrollerPosition() {
            r4 = this;
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            r1 = 2
            r2 = 0
            r3 = 0
            r4.<init>(r0, r3, r1, r2)
            return
    }

    public TextFieldScrollerPosition(androidx.compose.foundation.gestures.Orientation r3, float r4) {
            r2 = this;
            r2.<init>()
            androidx.compose.runtime.MutableFloatState r4 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r4)
            r2.offset$delegate = r4
            r4 = 0
            androidx.compose.runtime.MutableFloatState r4 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r4)
            r2.maximum$delegate = r4
            androidx.compose.ui.geometry.Rect$Companion r4 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r4 = r4.getZero()
            r2.previousCursorRect = r4
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            long r0 = r4.m5789getZerod9O1mEE()
            r2.previousSelection = r0
            androidx.compose.runtime.SnapshotMutationPolicy r4 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r3, r4)
            r2.orientation$delegate = r3
            return
    }

    public /* synthetic */ TextFieldScrollerPosition(androidx.compose.foundation.gestures.Orientation r1, float r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.TextFieldScrollerPosition, java.lang.Object> r0 = androidx.compose.foundation.text.TextFieldScrollerPosition.Saver
            return r0
    }

    private final void setMaximum(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.maximum$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void coerceOffset$foundation_release(float r5, float r6, int r7) {
            r4 = this;
            float r0 = r4.getOffset()
            float r7 = (float) r7
            float r1 = r0 + r7
            int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r2 <= 0) goto Ld
        Lb:
            float r6 = r6 - r1
            goto L23
        Ld:
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 >= 0) goto L18
            float r3 = r6 - r5
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 <= 0) goto L18
            goto Lb
        L18:
            if (r2 >= 0) goto L22
            float r6 = r6 - r5
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto L22
            float r6 = r5 - r0
            goto L23
        L22:
            r6 = 0
        L23:
            float r5 = r4.getOffset()
            float r5 = r5 + r6
            r4.setOffset(r5)
            return
    }

    public final float getMaximum() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.maximum$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final float getOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.offset$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    /* renamed from: getOffsetToFollow-5zc-tL8  reason: not valid java name */
    public final int m1082getOffsetToFollow5zctL8(long r4) {
            r3 = this;
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            long r1 = r3.previousSelection
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            if (r0 == r1) goto L11
            int r4 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            goto L26
        L11:
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            long r1 = r3.previousSelection
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            if (r0 == r1) goto L22
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            goto L26
        L22:
            int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r4)
        L26:
            return r4
    }

    public final androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.orientation$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.gestures.Orientation r0 = (androidx.compose.foundation.gestures.Orientation) r0
            return r0
    }

    /* renamed from: getPreviousSelection-d9O1mEE  reason: not valid java name */
    public final long m1083getPreviousSelectiond9O1mEE() {
            r2 = this;
            long r0 = r2.previousSelection
            return r0
    }

    public final void setOffset(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.offset$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setOrientation(androidx.compose.foundation.gestures.Orientation r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.orientation$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: setPreviousSelection-5zc-tL8  reason: not valid java name */
    public final void m1084setPreviousSelection5zctL8(long r1) {
            r0 = this;
            r0.previousSelection = r1
            return
    }

    public final void update(androidx.compose.foundation.gestures.Orientation r3, androidx.compose.ui.geometry.Rect r4, int r5, int r6) {
            r2 = this;
            int r6 = r6 - r5
            float r6 = (float) r6
            r2.setMaximum(r6)
            float r0 = r4.getLeft()
            androidx.compose.ui.geometry.Rect r1 = r2.previousCursorRect
            float r1 = r1.getLeft()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L22
            float r0 = r4.getTop()
            androidx.compose.ui.geometry.Rect r1 = r2.previousCursorRect
            float r1 = r1.getTop()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L22
            goto L44
        L22:
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r3 != r0) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            if (r3 == 0) goto L30
            float r0 = r4.getTop()
            goto L34
        L30:
            float r0 = r4.getLeft()
        L34:
            if (r3 == 0) goto L3b
            float r3 = r4.getBottom()
            goto L3f
        L3b:
            float r3 = r4.getRight()
        L3f:
            r2.coerceOffset$foundation_release(r0, r3, r5)
            r2.previousCursorRect = r4
        L44:
            float r3 = r2.getOffset()
            r4 = 0
            float r3 = kotlin.ranges.RangesKt.coerceIn(r3, r4, r6)
            r2.setOffset(r3)
            return
    }
}
