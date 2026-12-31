package androidx.compose.foundation.text.input.internal;
/* compiled from: TextLayoutState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u00101\u001a\u0002022\u0006\u00103\u001a\u000202H\u0000ø\u0001\u0000¢\u0006\u0004\b4\u00105J\"\u00106\u001a\u0002072\u0006\u00108\u001a\u0002022\b\b\u0002\u00109\u001a\u00020:ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020:2\u0006\u00103\u001a\u000202ø\u0001\u0000¢\u0006\u0004\b>\u0010?J0\u0010@\u001a\u00020\u00172\u0006\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020Gø\u0001\u0000¢\u0006\u0004\bH\u0010IJ&\u0010J\u001a\u00020'2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020:2\u0006\u0010P\u001a\u00020:R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R/\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR/\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R1\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u001c8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\"\u0010\u000f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R;\u0010#\u001a#\u0012\u0004\u0012\u00020%\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170&\u0012\u0004\u0012\u00020'\u0018\u00010$¢\u0006\u0002\b(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R/\u0010-\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u000f\u001a\u0004\b.\u0010\u000b\"\u0004\b/\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "", "()V", "bringIntoViewRequester", "Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "getBringIntoViewRequester", "()Landroidx/compose/foundation/relocation/BringIntoViewRequester;", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "coreNodeCoordinates", "getCoreNodeCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setCoreNodeCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "coreNodeCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "decoratorNodeCoordinates", "getDecoratorNodeCoordinates", "setDecoratorNodeCoordinates", "decoratorNodeCoordinates$delegate", "layoutCache", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache;", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "getLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "layoutResult$delegate", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache;", "Landroidx/compose/ui/unit/Dp;", "minHeightForSingleLineField", "getMinHeightForSingleLineField-D9Ej5fM", "()F", "setMinHeightForSingleLineField-0680j_4", "(F)V", "minHeightForSingleLineField$delegate", "onTextLayout", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "", "Lkotlin/ExtensionFunctionType;", "getOnTextLayout", "()Lkotlin/jvm/functions/Function2;", "setOnTextLayout", "(Lkotlin/jvm/functions/Function2;)V", "textLayoutNodeCoordinates", "getTextLayoutNodeCoordinates", "setTextLayoutNodeCoordinates", "textLayoutNodeCoordinates$delegate", "coercedInVisibleBoundsOfInputText", "Landroidx/compose/ui/geometry/Offset;", "offset", "coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release", "(J)J", "getOffsetForPosition", "", "position", "coerceInVisibleBounds", "", "getOffsetForPosition-3MmeM6k", "(JZ)I", "isPositionOnText", "isPositionOnText-k-4lQ0M", "(J)Z", "layoutWithNewMeasureInputs", "density", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutWithNewMeasureInputs--hBUhpc", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Landroidx/compose/ui/text/TextLayoutResult;", "updateNonMeasureInputs", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "singleLine", "softWrap", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutState {
    public static final int $stable = 8;
    private final androidx.compose.foundation.relocation.BringIntoViewRequester bringIntoViewRequester;
    private final androidx.compose.runtime.MutableState coreNodeCoordinates$delegate;
    private final androidx.compose.runtime.MutableState decoratorNodeCoordinates$delegate;
    private androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache layoutCache;
    private final androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache layoutResult$delegate;
    private final androidx.compose.runtime.MutableState minHeightForSingleLineField$delegate;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> onTextLayout;
    private final androidx.compose.runtime.MutableState textLayoutNodeCoordinates$delegate;

    static {
            return
    }

    public TextLayoutState() {
            r3 = this;
            r3.<init>()
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache
            r0.<init>()
            r3.layoutCache = r0
            r3.layoutResult$delegate = r0
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            r1 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r0)
            r3.textLayoutNodeCoordinates$delegate = r0
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r0)
            r3.coreNodeCoordinates$delegate = r0
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r0)
            r3.decoratorNodeCoordinates$delegate = r0
            r0 = 0
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r3.minHeightForSingleLineField$delegate = r0
            androidx.compose.foundation.relocation.BringIntoViewRequester r0 = androidx.compose.foundation.relocation.BringIntoViewRequesterKt.BringIntoViewRequester()
            r3.bringIntoViewRequester = r0
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache access$getLayoutCache$p(androidx.compose.foundation.text.input.internal.TextLayoutState r0) {
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache r0 = r0.layoutCache
            return r0
    }

    /* renamed from: getOffsetForPosition-3MmeM6k$default  reason: not valid java name */
    public static /* synthetic */ int m1213getOffsetForPosition3MmeM6k$default(androidx.compose.foundation.text.input.internal.TextLayoutState r0, long r1, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            int r0 = r0.m1216getOffsetForPosition3MmeM6k(r1, r3)
            return r0
    }

    /* renamed from: coercedInVisibleBoundsOfInputText-MK-Hz9U$foundation_release  reason: not valid java name */
    public final long m1214coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(long r6) {
            r5 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r5.getTextLayoutNodeCoordinates()
            if (r0 == 0) goto L22
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto L1a
            androidx.compose.ui.layout.LayoutCoordinates r1 = r5.getDecoratorNodeCoordinates()
            r2 = 0
            if (r1 == 0) goto L20
            r3 = 0
            r4 = 2
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r1, r0, r3, r4, r2)
            goto L20
        L1a:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r2 = r0.getZero()
        L20:
            if (r2 != 0) goto L28
        L22:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r2 = r0.getZero()
        L28:
            long r6 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1220coerceIn3MmeM6k(r6, r2)
            return r6
    }

    public final androidx.compose.foundation.relocation.BringIntoViewRequester getBringIntoViewRequester() {
            r1 = this;
            androidx.compose.foundation.relocation.BringIntoViewRequester r0 = r1.bringIntoViewRequester
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getCoreNodeCoordinates() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.coreNodeCoordinates$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getDecoratorNodeCoordinates() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.decoratorNodeCoordinates$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutResult getLayoutResult() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache r0 = r1.layoutResult$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            return r0
    }

    /* renamed from: getMinHeightForSingleLineField-D9Ej5fM  reason: not valid java name */
    public final float m1215getMinHeightForSingleLineFieldD9Ej5fM() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.minHeightForSingleLineField$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            return r0
    }

    /* renamed from: getOffsetForPosition-3MmeM6k  reason: not valid java name */
    public final int m1216getOffsetForPosition3MmeM6k(long r2, boolean r4) {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.getLayoutResult()
            if (r0 != 0) goto L8
            r2 = -1
            return r2
        L8:
            if (r4 == 0) goto Le
            long r2 = r1.m1214coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(r2)
        Le:
            long r2 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1221fromDecorationToTextLayoutUv8p0NA(r1, r2)
            int r2 = r0.m5756getOffsetForPositionk4lQ0M(r2)
            return r2
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> getOnTextLayout() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r0 = r1.onTextLayout
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getTextLayoutNodeCoordinates() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.textLayoutNodeCoordinates$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    /* renamed from: isPositionOnText-k-4lQ0M  reason: not valid java name */
    public final boolean m1217isPositionOnTextk4lQ0M(long r6) {
            r5 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r5.getLayoutResult()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            long r6 = r5.m1214coercedInVisibleBoundsOfInputTextMKHz9U$foundation_release(r6)
            long r6 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1221fromDecorationToTextLayoutUv8p0NA(r5, r6)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            int r2 = r0.getLineForVerticalPosition(r2)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r4 = r0.getLineLeft(r2)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 < 0) goto L31
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r7 = r0.getLineRight(r2)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 > 0) goto L31
            r1 = 1
        L31:
            return r1
    }

    /* renamed from: layoutWithNewMeasureInputs--hBUhpc  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutResult m1218layoutWithNewMeasureInputshBUhpc(androidx.compose.ui.unit.Density r7, androidx.compose.ui.unit.LayoutDirection r8, androidx.compose.ui.text.font.FontFamily.Resolver r9, long r10) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache r0 = r6.layoutCache
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            androidx.compose.ui.text.TextLayoutResult r8 = r0.m1207layoutWithNewMeasureInputshBUhpc(r1, r2, r3, r4)
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r9 = r6.onTextLayout
            if (r9 == 0) goto L18
            androidx.compose.foundation.text.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1 r10 = new androidx.compose.foundation.text.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1
            r10.<init>(r6)
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r9.invoke(r7, r10)
        L18:
            return r8
    }

    public final void setCoreNodeCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.coreNodeCoordinates$delegate
            r0.setValue(r2)
            return
    }

    public final void setDecoratorNodeCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.decoratorNodeCoordinates$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: setMinHeightForSingleLineField-0680j_4  reason: not valid java name */
    public final void m1219setMinHeightForSingleLineField0680j_4(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.minHeightForSingleLineField$delegate
            androidx.compose.ui.unit.Dp r2 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            r0.setValue(r2)
            return
    }

    public final void setOnTextLayout(kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super kotlin.jvm.functions.Function0<androidx.compose.ui.text.TextLayoutResult>, kotlin.Unit> r1) {
            r0 = this;
            r0.onTextLayout = r1
            return
    }

    public final void setTextLayoutNodeCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.textLayoutNodeCoordinates$delegate
            r0.setValue(r2)
            return
    }

    public final void updateNonMeasureInputs(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.ui.text.TextStyle r3, boolean r4, boolean r5) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache r0 = r1.layoutCache
            r0.updateNonMeasureInputs(r2, r3, r4, r5)
            return
    }
}
