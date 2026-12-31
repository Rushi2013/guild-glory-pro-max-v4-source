package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010|\u001a\u00020\u001bJx\u0010}\u001a\u00020L2\u0006\u0010v\u001a\u00020w2\u0006\u0010~\u001a\u00020w2\u0007\u0010\u007f\u001a\u00030\u0080\u00012\u0007\u0010\u0081\u0001\u001a\u00020\u001b2\b\u0010\u0082\u0001\u001a\u00030\u0083\u00012\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020L0J2\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0089\u00012\u0006\u0010Y\u001a\u00020Zø\u0001\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020#¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010,\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R\u001e\u0010/\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R(\u00105\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010;\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u00010:8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0AX\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010C\u001a\u00020B2\u0006\u0010\u000b\u001a\u00020B8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bH\u0010\u0013\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001d\u0010I\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0J¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u001d\u0010O\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020L0J¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010NR\u001a\u0010R\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020L0JX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010S\u001a\u00020T¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\"\u0010Y\u001a\u00020ZX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010]\u001a\u0004\b[\u0010\u000f\"\u0004\b\\\u0010\u0011R1\u0010^\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\ba\u0010\u0013\u001a\u0004\b_\u0010\u000f\"\u0004\b`\u0010\u0011R+\u0010b\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\be\u0010\u0013\u001a\u0004\bc\u0010\u001e\"\u0004\bd\u0010 R+\u0010f\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010\u0013\u001a\u0004\bg\u0010\u001e\"\u0004\bh\u0010 R+\u0010j\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bm\u0010\u0013\u001a\u0004\bk\u0010\u001e\"\u0004\bl\u0010 R+\u0010n\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bq\u0010\u0013\u001a\u0004\bo\u0010\u001e\"\u0004\bp\u0010 R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001c\u0010v\u001a\u0004\u0018\u00010wX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008c\u0001"}, d2 = {"Landroidx/compose/foundation/text/LegacyTextFieldState;", "", "textDelegate", "Landroidx/compose/foundation/text/TextDelegate;", "recomposeScope", "Landroidx/compose/runtime/RecomposeScope;", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "(Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/runtime/RecomposeScope;Landroidx/compose/ui/platform/SoftwareKeyboardController;)V", "_layoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "<set-?>", "Landroidx/compose/ui/text/TextRange;", "deletionPreviewHighlightRange", "getDeletionPreviewHighlightRange-d9O1mEE", "()J", "setDeletionPreviewHighlightRange-5zc-tL8", "(J)V", "deletionPreviewHighlightRange$delegate", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/text/HandleState;", "handleState", "getHandleState", "()Landroidx/compose/foundation/text/HandleState;", "setHandleState", "(Landroidx/compose/foundation/text/HandleState;)V", "handleState$delegate", "", "hasFocus", "getHasFocus", "()Z", "setHasFocus", "(Z)V", "hasFocus$delegate", "highlightPaint", "Landroidx/compose/ui/graphics/Paint;", "getHighlightPaint", "()Landroidx/compose/ui/graphics/Paint;", "inputSession", "Landroidx/compose/ui/text/input/TextInputSession;", "getInputSession", "()Landroidx/compose/ui/text/input/TextInputSession;", "setInputSession", "(Landroidx/compose/ui/text/input/TextInputSession;)V", "isInTouchMode", "setInTouchMode", "isInTouchMode$delegate", "isLayoutResultStale", "keyboardActionRunner", "Landroidx/compose/foundation/text/KeyboardActionRunner;", "getKeyboardController", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "value", "layoutCoordinates", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "layoutResult", "getLayoutResult", "()Landroidx/compose/foundation/text/TextLayoutResultProxy;", "setLayoutResult", "(Landroidx/compose/foundation/text/TextLayoutResultProxy;)V", "layoutResultState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/unit/Dp;", "minHeightForSingleLineField", "getMinHeightForSingleLineField-D9Ej5fM", "()F", "setMinHeightForSingleLineField-0680j_4", "(F)V", "minHeightForSingleLineField$delegate", "onImeActionPerformed", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "", "getOnImeActionPerformed", "()Lkotlin/jvm/functions/Function1;", "onValueChange", "Landroidx/compose/ui/text/input/TextFieldValue;", "getOnValueChange", "onValueChangeOriginal", "processor", "Landroidx/compose/ui/text/input/EditProcessor;", "getProcessor", "()Landroidx/compose/ui/text/input/EditProcessor;", "getRecomposeScope", "()Landroidx/compose/runtime/RecomposeScope;", "selectionBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "getSelectionBackgroundColor-0d7_KjU", "setSelectionBackgroundColor-8_81llA", "J", "selectionPreviewHighlightRange", "getSelectionPreviewHighlightRange-d9O1mEE", "setSelectionPreviewHighlightRange-5zc-tL8", "selectionPreviewHighlightRange$delegate", "showCursorHandle", "getShowCursorHandle", "setShowCursorHandle", "showCursorHandle$delegate", "showFloatingToolbar", "getShowFloatingToolbar", "setShowFloatingToolbar", "showFloatingToolbar$delegate", "showSelectionHandleEnd", "getShowSelectionHandleEnd", "setShowSelectionHandleEnd", "showSelectionHandleEnd$delegate", "showSelectionHandleStart", "getShowSelectionHandleStart", "setShowSelectionHandleStart", "showSelectionHandleStart$delegate", "getTextDelegate", "()Landroidx/compose/foundation/text/TextDelegate;", "setTextDelegate", "(Landroidx/compose/foundation/text/TextDelegate;)V", "untransformedText", "Landroidx/compose/ui/text/AnnotatedString;", "getUntransformedText", "()Landroidx/compose/ui/text/AnnotatedString;", "setUntransformedText", "(Landroidx/compose/ui/text/AnnotatedString;)V", "hasHighlight", "update", "visualText", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "softWrap", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "update-fnh65Uc", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/focus/FocusManager;J)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyTextFieldState {
    public static final int $stable = 8;
    private androidx.compose.ui.layout.LayoutCoordinates _layoutCoordinates;
    private final androidx.compose.runtime.MutableState deletionPreviewHighlightRange$delegate;
    private final androidx.compose.runtime.MutableState handleState$delegate;
    private final androidx.compose.runtime.MutableState hasFocus$delegate;
    private final androidx.compose.ui.graphics.Paint highlightPaint;
    private androidx.compose.ui.text.input.TextInputSession inputSession;
    private final androidx.compose.runtime.MutableState isInTouchMode$delegate;
    private boolean isLayoutResultStale;
    private final androidx.compose.foundation.text.KeyboardActionRunner keyboardActionRunner;
    private final androidx.compose.ui.platform.SoftwareKeyboardController keyboardController;
    private final androidx.compose.runtime.MutableState<androidx.compose.foundation.text.TextLayoutResultProxy> layoutResultState;
    private final androidx.compose.runtime.MutableState minHeightForSingleLineField$delegate;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> onImeActionPerformed;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> onValueChange;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> onValueChangeOriginal;
    private final androidx.compose.ui.text.input.EditProcessor processor;
    private final androidx.compose.runtime.RecomposeScope recomposeScope;
    private long selectionBackgroundColor;
    private final androidx.compose.runtime.MutableState selectionPreviewHighlightRange$delegate;
    private final androidx.compose.runtime.MutableState showCursorHandle$delegate;
    private final androidx.compose.runtime.MutableState showFloatingToolbar$delegate;
    private final androidx.compose.runtime.MutableState showSelectionHandleEnd$delegate;
    private final androidx.compose.runtime.MutableState showSelectionHandleStart$delegate;
    private androidx.compose.foundation.text.TextDelegate textDelegate;
    private androidx.compose.ui.text.AnnotatedString untransformedText;

    static {
            return
    }

    public LegacyTextFieldState(androidx.compose.foundation.text.TextDelegate r4, androidx.compose.runtime.RecomposeScope r5, androidx.compose.ui.platform.SoftwareKeyboardController r6) {
            r3 = this;
            r3.<init>()
            r3.textDelegate = r4
            r3.recomposeScope = r5
            r3.keyboardController = r6
            androidx.compose.ui.text.input.EditProcessor r4 = new androidx.compose.ui.text.input.EditProcessor
            r4.<init>()
            r3.processor = r4
            r4 = 0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r3.hasFocus$delegate = r2
            float r4 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.ui.unit.Dp r4 = androidx.compose.ui.unit.Dp.m6297boximpl(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.minHeightForSingleLineField$delegate = r4
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r3.layoutResultState = r4
            androidx.compose.foundation.text.HandleState r4 = androidx.compose.foundation.text.HandleState.None
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.handleState$delegate = r4
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r3.showFloatingToolbar$delegate = r4
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r3.showSelectionHandleStart$delegate = r4
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r3.showSelectionHandleEnd$delegate = r4
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r3.showCursorHandle$delegate = r4
            r4 = 1
            r3.isLayoutResultStale = r4
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.isInTouchMode$delegate = r4
            androidx.compose.foundation.text.KeyboardActionRunner r4 = new androidx.compose.foundation.text.KeyboardActionRunner
            r4.<init>(r6)
            r3.keyboardActionRunner = r4
            androidx.compose.foundation.text.LegacyTextFieldState$onValueChangeOriginal$1 r4 = androidx.compose.foundation.text.LegacyTextFieldState$onValueChangeOriginal$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r3.onValueChangeOriginal = r4
            androidx.compose.foundation.text.LegacyTextFieldState$onValueChange$1 r4 = new androidx.compose.foundation.text.LegacyTextFieldState$onValueChange$1
            r4.<init>(r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r3.onValueChange = r4
            androidx.compose.foundation.text.LegacyTextFieldState$onImeActionPerformed$1 r4 = new androidx.compose.foundation.text.LegacyTextFieldState$onImeActionPerformed$1
            r4.<init>(r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r3.onImeActionPerformed = r4
            androidx.compose.ui.graphics.Paint r4 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            r3.highlightPaint = r4
            androidx.compose.ui.graphics.Color$Companion r4 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r4.m3876getUnspecified0d7_KjU()
            r3.selectionBackgroundColor = r4
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            long r4 = r4.m5789getZerod9O1mEE()
            androidx.compose.ui.text.TextRange r4 = androidx.compose.ui.text.TextRange.m5772boximpl(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.selectionPreviewHighlightRange$delegate = r4
            androidx.compose.ui.text.TextRange$Companion r4 = androidx.compose.ui.text.TextRange.Companion
            long r4 = r4.m5789getZerod9O1mEE()
            androidx.compose.ui.text.TextRange r4 = androidx.compose.ui.text.TextRange.m5772boximpl(r4)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.deletionPreviewHighlightRange$delegate = r4
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.KeyboardActionRunner access$getKeyboardActionRunner$p(androidx.compose.foundation.text.LegacyTextFieldState r0) {
            androidx.compose.foundation.text.KeyboardActionRunner r0 = r0.keyboardActionRunner
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnValueChangeOriginal$p(androidx.compose.foundation.text.LegacyTextFieldState r0) {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r0 = r0.onValueChangeOriginal
            return r0
    }

    /* renamed from: getDeletionPreviewHighlightRange-d9O1mEE  reason: not valid java name */
    public final long m1014getDeletionPreviewHighlightRanged9O1mEE() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.deletionPreviewHighlightRange$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.TextRange r0 = (androidx.compose.ui.text.TextRange) r0
            long r0 = r0.m5788unboximpl()
            return r0
    }

    public final androidx.compose.foundation.text.HandleState getHandleState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.handleState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.HandleState r0 = (androidx.compose.foundation.text.HandleState) r0
            return r0
    }

    public final boolean getHasFocus() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.hasFocus$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.ui.graphics.Paint getHighlightPaint() {
            r1 = this;
            androidx.compose.ui.graphics.Paint r0 = r1.highlightPaint
            return r0
    }

    public final androidx.compose.ui.text.input.TextInputSession getInputSession() {
            r1 = this;
            androidx.compose.ui.text.input.TextInputSession r0 = r1.inputSession
            return r0
    }

    public final androidx.compose.ui.platform.SoftwareKeyboardController getKeyboardController() {
            r1 = this;
            androidx.compose.ui.platform.SoftwareKeyboardController r0 = r1.keyboardController
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getLayoutCoordinates() {
            r3 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r3._layoutCoordinates
            r1 = 0
            if (r0 == 0) goto Lc
            boolean r2 = r0.isAttached()
            if (r2 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r1
        Ld:
            return r0
    }

    public final androidx.compose.foundation.text.TextLayoutResultProxy getLayoutResult() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.text.TextLayoutResultProxy> r0 = r1.layoutResultState
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = (androidx.compose.foundation.text.TextLayoutResultProxy) r0
            return r0
    }

    /* renamed from: getMinHeightForSingleLineField-D9Ej5fM  reason: not valid java name */
    public final float m1015getMinHeightForSingleLineFieldD9Ej5fM() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.minHeightForSingleLineField$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> getOnImeActionPerformed() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r0 = r1.onImeActionPerformed
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> getOnValueChange() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r0 = r1.onValueChange
            return r0
    }

    public final androidx.compose.ui.text.input.EditProcessor getProcessor() {
            r1 = this;
            androidx.compose.ui.text.input.EditProcessor r0 = r1.processor
            return r0
    }

    public final androidx.compose.runtime.RecomposeScope getRecomposeScope() {
            r1 = this;
            androidx.compose.runtime.RecomposeScope r0 = r1.recomposeScope
            return r0
    }

    /* renamed from: getSelectionBackgroundColor-0d7_KjU  reason: not valid java name */
    public final long m1016getSelectionBackgroundColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectionBackgroundColor
            return r0
    }

    /* renamed from: getSelectionPreviewHighlightRange-d9O1mEE  reason: not valid java name */
    public final long m1017getSelectionPreviewHighlightRanged9O1mEE() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.selectionPreviewHighlightRange$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.TextRange r0 = (androidx.compose.ui.text.TextRange) r0
            long r0 = r0.m5788unboximpl()
            return r0
    }

    public final boolean getShowCursorHandle() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showCursorHandle$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean getShowFloatingToolbar() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showFloatingToolbar$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean getShowSelectionHandleEnd() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showSelectionHandleEnd$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean getShowSelectionHandleStart() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showSelectionHandleStart$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.foundation.text.TextDelegate getTextDelegate() {
            r1 = this;
            androidx.compose.foundation.text.TextDelegate r0 = r1.textDelegate
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getUntransformedText() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.untransformedText
            return r0
    }

    public final boolean hasHighlight() {
            r2 = this;
            long r0 = r2.m1017getSelectionPreviewHighlightRanged9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto L17
            long r0 = r2.m1014getDeletionPreviewHighlightRanged9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 != 0) goto L15
            goto L17
        L15:
            r0 = 0
            goto L18
        L17:
            r0 = 1
        L18:
            return r0
    }

    public final boolean isInTouchMode() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isInTouchMode$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isLayoutResultStale() {
            r1 = this;
            boolean r0 = r1.isLayoutResultStale
            return r0
    }

    /* renamed from: setDeletionPreviewHighlightRange-5zc-tL8  reason: not valid java name */
    public final void m1018setDeletionPreviewHighlightRange5zctL8(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.deletionPreviewHighlightRange$delegate
            androidx.compose.ui.text.TextRange r2 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
            r0.setValue(r2)
            return
    }

    public final void setHandleState(androidx.compose.foundation.text.HandleState r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.handleState$delegate
            r0.setValue(r2)
            return
    }

    public final void setHasFocus(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.hasFocus$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setInTouchMode(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isInTouchMode$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setInputSession(androidx.compose.ui.text.input.TextInputSession r1) {
            r0 = this;
            r0.inputSession = r1
            return
    }

    public final void setLayoutCoordinates(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0._layoutCoordinates = r1
            return
    }

    public final void setLayoutResult(androidx.compose.foundation.text.TextLayoutResultProxy r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.text.TextLayoutResultProxy> r0 = r1.layoutResultState
            r0.setValue(r2)
            r2 = 0
            r1.isLayoutResultStale = r2
            return
    }

    /* renamed from: setMinHeightForSingleLineField-0680j_4  reason: not valid java name */
    public final void m1019setMinHeightForSingleLineField0680j_4(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.minHeightForSingleLineField$delegate
            androidx.compose.ui.unit.Dp r2 = androidx.compose.ui.unit.Dp.m6297boximpl(r2)
            r0.setValue(r2)
            return
    }

    /* renamed from: setSelectionBackgroundColor-8_81llA  reason: not valid java name */
    public final void m1020setSelectionBackgroundColor8_81llA(long r1) {
            r0 = this;
            r0.selectionBackgroundColor = r1
            return
    }

    /* renamed from: setSelectionPreviewHighlightRange-5zc-tL8  reason: not valid java name */
    public final void m1021setSelectionPreviewHighlightRange5zctL8(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.selectionPreviewHighlightRange$delegate
            androidx.compose.ui.text.TextRange r2 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
            r0.setValue(r2)
            return
    }

    public final void setShowCursorHandle(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showCursorHandle$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setShowFloatingToolbar(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showFloatingToolbar$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setShowSelectionHandleEnd(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showSelectionHandleEnd$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setShowSelectionHandleStart(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showSelectionHandleStart$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setTextDelegate(androidx.compose.foundation.text.TextDelegate r1) {
            r0 = this;
            r0.textDelegate = r1
            return
    }

    public final void setUntransformedText(androidx.compose.ui.text.AnnotatedString r1) {
            r0 = this;
            r0.untransformedText = r1
            return
    }

    /* renamed from: update-fnh65Uc  reason: not valid java name */
    public final void m1022updatefnh65Uc(androidx.compose.ui.text.AnnotatedString r14, androidx.compose.ui.text.AnnotatedString r15, androidx.compose.ui.text.TextStyle r16, boolean r17, androidx.compose.ui.unit.Density r18, androidx.compose.ui.text.font.FontFamily.Resolver r19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r20, androidx.compose.foundation.text.KeyboardActions r21, androidx.compose.ui.focus.FocusManager r22, long r23) {
            r13 = this;
            r0 = r13
            r1 = r20
            r0.onValueChangeOriginal = r1
            r1 = r23
            r0.selectionBackgroundColor = r1
            androidx.compose.foundation.text.KeyboardActionRunner r1 = r0.keyboardActionRunner
            r2 = r21
            r1.setKeyboardActions(r2)
            r2 = r22
            r1.setFocusManager(r2)
            r1 = r14
            r0.untransformedText = r1
            androidx.compose.foundation.text.TextDelegate r1 = r0.textDelegate
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            r11 = 448(0x1c0, float:6.28E-43)
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r15
            r3 = r16
            r4 = r18
            r5 = r19
            r6 = r17
            androidx.compose.foundation.text.TextDelegate r1 = androidx.compose.foundation.text.TextDelegateKt.m1057updateTextDelegaterm0N8CA$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            androidx.compose.foundation.text.TextDelegate r2 = r0.textDelegate
            if (r2 == r1) goto L38
            r2 = 1
            r0.isLayoutResultStale = r2
        L38:
            r0.textDelegate = r1
            return
    }
}
