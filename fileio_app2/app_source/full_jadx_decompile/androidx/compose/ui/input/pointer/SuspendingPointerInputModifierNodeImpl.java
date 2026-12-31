package androidx.compose.ui.input.pointer;
/* compiled from: SuspendingPointerInputFilter.kt */
@kotlin.Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001PB\\\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t\u0012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\u0010\u000fJ=\u0010:\u001a\u0002H;\"\u0004\b\u0000\u0010;2'\u0010<\u001a#\b\u0001\u0012\u0004\u0012\u00020=\u0012\n\u0012\b\u0012\u0004\u0012\u0002H;0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u000eH\u0096@¢\u0006\u0002\u0010>J\u0018\u0010?\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020BH\u0002J-\u0010C\u001a\u00020\r2\u0006\u0010A\u001a\u00020B2\u001a\u0010<\u001a\u0016\u0012\f\u0012\n\u0012\u0002\b\u00030\u001dR\u00020\u0000\u0012\u0004\u0012\u00020\r0DH\u0082\bJ\b\u0010E\u001a\u00020\rH\u0016J\b\u0010F\u001a\u00020\rH\u0016J\b\u0010G\u001a\u00020\rH\u0016J*\u0010H\u001a\u00020\r2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020B2\u0006\u0010I\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\b\u0010L\u001a\u00020\rH\u0016J\b\u0010M\u001a\u00020\rH\u0016J`\u0010N\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\t2'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u000eH\u0000¢\u0006\u0004\bO\u0010\u000fR1\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u0013X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030\u001dR\u00020\u00000\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001aR\u001a\u0010$\u001a\u00020%X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030\u001dR\u00020\u00000\u001cX\u0082\u0004¢\u0006\u0002\n\u0000Rf\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u000e2'\u0010-\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u00020\u00138VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b5\u0010!R\u0014\u00106\u001a\u0002078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Landroidx/compose/ui/unit/Density;", "key1", "", "key2", "keys", "", "pointerInputHandler", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "_pointerInputHandler", "Lkotlin/jvm/functions/Function2;", "boundsSize", "Landroidx/compose/ui/unit/IntSize;", "J", "currentEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "density", "", "getDensity", "()F", "dispatchingPointerHandlers", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "getExtendedTouchPadding-NH-jbRc", "()J", "fontScale", "getFontScale", "interceptOutOfBoundsChildEvents", "", "getInterceptOutOfBoundsChildEvents", "()Z", "setInterceptOutOfBoundsChildEvents", "(Z)V", "[Ljava/lang/Object;", "lastPointerEvent", "pointerHandlers", "value", "getPointerInputHandler", "()Lkotlin/jvm/functions/Function2;", "setPointerInputHandler", "(Lkotlin/jvm/functions/Function2;)V", "pointerInputJob", "Lkotlinx/coroutines/Job;", "size", "getSize-YbymL2g", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "awaitPointerEventScope", "R", "block", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchPointerEvent", "pointerEvent", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "forEachCurrentPointerHandler", "Lkotlin/Function1;", "onCancelPointerInput", "onDensityChange", "onDetach", "onPointerEvent", "bounds", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onViewConfigurationChange", "resetPointerInputHandler", "update", "update$ui_release", "PointerEventHandlerCoroutine", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SuspendingPointerInputModifierNodeImpl extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode, androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density {
    public static final int $stable = 0;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> _pointerInputHandler;
    private long boundsSize;
    private androidx.compose.ui.input.pointer.PointerEvent currentEvent;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine<?>> dispatchingPointerHandlers;
    private boolean interceptOutOfBoundsChildEvents;
    private java.lang.Object key1;
    private java.lang.Object key2;
    private java.lang.Object[] keys;
    private androidx.compose.ui.input.pointer.PointerEvent lastPointerEvent;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine<?>> pointerHandlers;
    private kotlinx.coroutines.Job pointerInputJob;

    /* compiled from: SuspendingPointerInputFilter.kt */
    @kotlin.Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0006J\u0016\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*J\u0016\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\bJ\u001b\u0010-\u001a\u00020(2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0016¢\u0006\u0002\u00100JE\u00101\u001a\u0002H2\"\u0004\b\u0001\u001022\u0006\u00103\u001a\u0002042'\u00105\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H20\u0004\u0012\u0006\u0012\u0004\u0018\u00010706¢\u0006\u0002\b8H\u0096@¢\u0006\u0002\u00109JG\u0010:\u001a\u0004\u0018\u0001H2\"\u0004\b\u0001\u001022\u0006\u00103\u001a\u0002042'\u00105\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H20\u0004\u0012\u0006\u0012\u0004\u0018\u00010706¢\u0006\u0002\b8H\u0096@¢\u0006\u0002\u00109J\u0017\u0010;\u001a\u00020<*\u00020=H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010;\u001a\u00020<*\u00020@H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020=*\u00020@H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001a\u0010C\u001a\u00020=*\u00020\u0012H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ\u001a\u0010C\u001a\u00020=*\u00020<H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bF\u0010HJ\u0017\u0010I\u001a\u00020J*\u00020\u0016H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u0012*\u00020=H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bN\u0010GJ\u0017\u0010M\u001a\u00020\u0012*\u00020@H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bO\u0010EJ\r\u0010P\u001a\u00020Q*\u00020RH\u0097\u0001J\u0017\u0010S\u001a\u00020\u0016*\u00020JH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bT\u0010LJ\u0017\u0010U\u001a\u00020@*\u00020=H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\u001a\u0010U\u001a\u00020@*\u00020\u0012H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bX\u0010WJ\u001a\u0010U\u001a\u00020@*\u00020<H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bX\u0010YR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018R\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", "R", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/coroutines/Continuation;", "completion", "(Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;Lkotlin/coroutines/Continuation;)V", "awaitPass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "currentEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "getCurrentEvent", "()Landroidx/compose/ui/input/pointer/PointerEvent;", "density", "", "getDensity", "()F", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "getExtendedTouchPadding-NH-jbRc", "()J", "fontScale", "getFontScale", "pointerAwaiter", "Lkotlinx/coroutines/CancellableContinuation;", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "awaitPointerEvent", "pass", "(Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "cause", "", "offerPointerEvent", "event", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "withTimeout", "T", "timeMillis", "", "block", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeoutOrNull", "roundToPx", "", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class PointerEventHandlerCoroutine<R> implements androidx.compose.ui.input.pointer.AwaitPointerEventScope, androidx.compose.ui.unit.Density, kotlin.coroutines.Continuation<R> {
        private final /* synthetic */ androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl $$delegate_0;
        private androidx.compose.ui.input.pointer.PointerEventPass awaitPass;
        private final kotlin.coroutines.Continuation<R> completion;
        private final kotlin.coroutines.CoroutineContext context;
        private kotlinx.coroutines.CancellableContinuation<? super androidx.compose.ui.input.pointer.PointerEvent> pointerAwaiter;
        final /* synthetic */ androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl this$0;

        public PointerEventHandlerCoroutine(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r1, kotlin.coroutines.Continuation<? super R> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.completion = r2
                r0.$$delegate_0 = r1
                androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                r0.awaitPass = r1
                kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
                r0.context = r1
                return
        }

        public static final /* synthetic */ kotlinx.coroutines.CancellableContinuation access$getPointerAwaiter$p(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r0) {
                kotlinx.coroutines.CancellableContinuation<? super androidx.compose.ui.input.pointer.PointerEvent> r0 = r0.pointerAwaiter
                return r0
        }

        public static final /* synthetic */ void access$setAwaitPass$p(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r0, androidx.compose.ui.input.pointer.PointerEventPass r1) {
                r0.awaitPass = r1
                return
        }

        public static final /* synthetic */ void access$setPointerAwaiter$p(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine r0, kotlinx.coroutines.CancellableContinuation r1) {
                r0.pointerAwaiter = r1
                return
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public java.lang.Object awaitPointerEvent(androidx.compose.ui.input.pointer.PointerEventPass r4, kotlin.coroutines.Continuation<? super androidx.compose.ui.input.pointer.PointerEvent> r5) {
                r3 = this;
                kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
                kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r5)
                r2 = 1
                r0.<init>(r1, r2)
                r0.initCancellability()
                r1 = r0
                kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
                access$setAwaitPass$p(r3, r4)
                access$setPointerAwaiter$p(r3, r1)
                java.lang.Object r4 = r0.getResult()
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                if (r4 != r0) goto L23
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
            L23:
                return r4
        }

        public final void cancel(java.lang.Throwable r2) {
                r1 = this;
                kotlinx.coroutines.CancellableContinuation<? super androidx.compose.ui.input.pointer.PointerEvent> r0 = r1.pointerAwaiter
                if (r0 == 0) goto L7
                r0.cancel(r2)
            L7:
                r2 = 0
                r1.pointerAwaiter = r2
                return
        }

        @Override // kotlin.coroutines.Continuation
        public kotlin.coroutines.CoroutineContext getContext() {
                r1 = this;
                kotlin.coroutines.CoroutineContext r0 = r1.context
                return r0
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public androidx.compose.ui.input.pointer.PointerEvent getCurrentEvent() {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.this$0
                androidx.compose.ui.input.pointer.PointerEvent r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.access$getCurrentEvent$p(r0)
                return r0
        }

        @Override // androidx.compose.ui.unit.Density
        public float getDensity() {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r0 = r0.getDensity()
                return r0
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        /* renamed from: getExtendedTouchPadding-NH-jbRc */
        public long mo4956getExtendedTouchPaddingNHjbRc() {
                r2 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r2.this$0
                long r0 = r0.mo364getExtendedTouchPaddingNHjbRc()
                return r0
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public float getFontScale() {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r0 = r0.getFontScale()
                return r0
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        /* renamed from: getSize-YbymL2g */
        public long mo4957getSizeYbymL2g() {
                r2 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r2.this$0
                long r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.access$getBoundsSize$p(r0)
                return r0
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.this$0
                androidx.compose.ui.platform.ViewConfiguration r0 = r0.getViewConfiguration()
                return r0
        }

        public final void offerPointerEvent(androidx.compose.ui.input.pointer.PointerEvent r2, androidx.compose.ui.input.pointer.PointerEventPass r3) {
                r1 = this;
                androidx.compose.ui.input.pointer.PointerEventPass r0 = r1.awaitPass
                if (r3 != r0) goto L16
                kotlinx.coroutines.CancellableContinuation<? super androidx.compose.ui.input.pointer.PointerEvent> r3 = r1.pointerAwaiter
                if (r3 == 0) goto L16
                r0 = 0
                r1.pointerAwaiter = r0
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                kotlin.Result$Companion r0 = kotlin.Result.Companion
                java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
                r3.resumeWith(r2)
            L16:
                return
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(java.lang.Object r3) {
                r2 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r2.this$0
                androidx.compose.runtime.collection.MutableVector r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.access$getPointerHandlers$p(r0)
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r1 = r2.this$0
                monitor-enter(r0)
                androidx.compose.runtime.collection.MutableVector r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.access$getPointerHandlers$p(r1)     // Catch: java.lang.Throwable -> L19
                r1.remove(r2)     // Catch: java.lang.Throwable -> L19
                kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)
                kotlin.coroutines.Continuation<R> r0 = r2.completion
                r0.resumeWith(r3)
                return
            L19:
                r3 = move-exception
                monitor-exit(r0)
                throw r3
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx--R2X_6o */
        public int mo366roundToPxR2X_6o(long r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                int r2 = r0.mo366roundToPxR2X_6o(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: roundToPx-0680j_4 */
        public int mo367roundToPx0680j_4(float r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                int r2 = r0.mo367roundToPx0680j_4(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* renamed from: toDp-GaN1DYA */
        public float mo368toDpGaN1DYA(long r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r2 = r0.mo368toDpGaN1DYA(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public float mo369toDpu2uoSUM(float r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r2 = r0.mo369toDpu2uoSUM(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDp-u2uoSUM */
        public float mo370toDpu2uoSUM(int r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r2 = r0.mo370toDpu2uoSUM(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toDpSize-k-rfVVM */
        public long mo371toDpSizekrfVVM(long r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                long r2 = r0.mo371toDpSizekrfVVM(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx--R2X_6o */
        public float mo372toPxR2X_6o(long r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r2 = r0.mo372toPxR2X_6o(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toPx-0680j_4 */
        public float mo373toPx0680j_4(float r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                float r2 = r0.mo373toPx0680j_4(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSize-XkaWNTQ */
        public long mo374toSizeXkaWNTQ(long r2) {
                r1 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r1.$$delegate_0
                long r2 = r0.mo374toSizeXkaWNTQ(r2)
                return r2
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* renamed from: toSp-0xMU5do */
        public long mo375toSp0xMU5do(float r3) {
                r2 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r2.$$delegate_0
                long r0 = r0.mo375toSp0xMU5do(r3)
                return r0
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-kPz2Gy4 */
        public long mo376toSpkPz2Gy4(float r3) {
                r2 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r2.$$delegate_0
                long r0 = r0.mo376toSpkPz2Gy4(r3)
                return r0
        }

        @Override // androidx.compose.ui.unit.Density
        /* renamed from: toSp-kPz2Gy4 */
        public long mo377toSpkPz2Gy4(int r3) {
                r2 = this;
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0 = r2.$$delegate_0
                long r0 = r0.mo377toSpkPz2Gy4(r3)
                return r0
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public <T> java.lang.Object withTimeout(long r11, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super T> r14) {
                r10 = this;
                boolean r0 = r14 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1
                if (r0 == 0) goto L14
                r0 = r14
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r14 = r0.label
                int r14 = r14 - r2
                r0.label = r14
                goto L19
            L14:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1
                r0.<init>(r10, r14)
            L19:
                java.lang.Object r14 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r11 = r0.L$0
                kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L2e
                goto L7d
            L2e:
                r12 = move-exception
                goto L85
            L30:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L38:
                kotlin.ResultKt.throwOnFailure(r14)
                r4 = 0
                int r14 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r14 > 0) goto L5b
                kotlinx.coroutines.CancellableContinuation<? super androidx.compose.ui.input.pointer.PointerEvent> r14 = r10.pointerAwaiter
                if (r14 == 0) goto L5b
                kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
                kotlin.Result$Companion r2 = kotlin.Result.Companion
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                r2.<init>(r11)
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
                java.lang.Object r2 = kotlin.Result.m6622constructorimpl(r2)
                r14.resumeWith(r2)
            L5b:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r14 = r10.this$0
                kotlinx.coroutines.CoroutineScope r4 = r14.getCoroutineScope()
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1 r14 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1
                r2 = 0
                r14.<init>(r11, r10, r2)
                r7 = r14
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
                r0.L$0 = r11     // Catch: java.lang.Throwable -> L2e
                r0.label = r3     // Catch: java.lang.Throwable -> L2e
                java.lang.Object r14 = r13.invoke(r10, r0)     // Catch: java.lang.Throwable -> L2e
                if (r14 != r1) goto L7d
                return r1
            L7d:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r12 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.INSTANCE
                java.util.concurrent.CancellationException r12 = (java.util.concurrent.CancellationException) r12
                r11.cancel(r12)
                return r14
            L85:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r13 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.INSTANCE
                java.util.concurrent.CancellationException r13 = (java.util.concurrent.CancellationException) r13
                r11.cancel(r13)
                throw r12
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public <T> java.lang.Object withTimeoutOrNull(long r5, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super T> r8) {
                r4 = this;
                boolean r0 = r8 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1
                if (r0 == 0) goto L14
                r0 = r8
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r8 = r0.label
                int r8 = r8 - r2
                r0.label = r8
                goto L19
            L14:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1
                r0.<init>(r4, r8)
            L19:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L32
                if (r2 != r3) goto L2a
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                goto L3f
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                kotlin.ResultKt.throwOnFailure(r8)
                r0.label = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                java.lang.Object r8 = r4.withTimeout(r5, r7, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                if (r8 != r1) goto L3f
                return r1
            L3e:
                r8 = 0
            L3f:
                return r8
        }
    }

    /* compiled from: SuspendingPointerInputFilter.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.input.pointer.PointerEventPass[] r0 = androidx.compose.ui.input.pointer.PointerEventPass.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Initial     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Final     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Main     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public SuspendingPointerInputModifierNodeImpl(java.lang.Object r1, java.lang.Object r2, java.lang.Object[] r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4) {
            r0 = this;
            r0.<init>()
            r0.key1 = r1
            r0.key2 = r2
            r0.keys = r3
            r0._pointerInputHandler = r4
            androidx.compose.ui.input.pointer.PointerEvent r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.access$getEmptyPointerEvent$p()
            r0.currentEvent = r1
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            r2 = 16
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine[] r3 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine[r2]
            r4 = 0
            r1.<init>(r3, r4)
            r0.pointerHandlers = r1
            androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine[] r2 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine[r2]
            r1.<init>(r2, r4)
            r0.dispatchingPointerHandlers = r1
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            r0.boundsSize = r1
            return
    }

    public /* synthetic */ SuspendingPointerInputModifierNodeImpl(java.lang.Object r2, java.lang.Object r3, java.lang.Object[] r4, kotlin.jvm.functions.Function2 r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r6 = r6 & 4
            if (r6 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ long access$getBoundsSize$p(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r2) {
            long r0 = r2.boundsSize
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.input.pointer.PointerEvent access$getCurrentEvent$p(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0) {
            androidx.compose.ui.input.pointer.PointerEvent r0 = r0.currentEvent
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getPointerHandlers$p(androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r0) {
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r0 = r0.pointerHandlers
            return r0
    }

    private final void dispatchPointerEvent(androidx.compose.ui.input.pointer.PointerEvent r5, androidx.compose.ui.input.pointer.PointerEventPass r6) {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r0 = r4.pointerHandlers
            monitor-enter(r0)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r1 = r4.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L5f
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r2 = r4.pointerHandlers     // Catch: java.lang.Throwable -> L5f
            int r3 = r1.getSize()     // Catch: java.lang.Throwable -> L5f
            r1.addAll(r3, r2)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r0)
            int[] r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L58
            int r1 = r6.ordinal()     // Catch: java.lang.Throwable -> L58
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L58
            r1 = 1
            if (r0 == r1) goto L3a
            r2 = 2
            if (r0 == r2) goto L3a
            r2 = 3
            if (r0 == r2) goto L21
            goto L52
        L21:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r0 = r4.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L58
            int r2 = r0.getSize()     // Catch: java.lang.Throwable -> L58
            if (r2 <= 0) goto L52
            int r2 = r2 - r1
            java.lang.Object[] r0 = r0.getContent()     // Catch: java.lang.Throwable -> L58
        L2e:
            r1 = r0[r2]     // Catch: java.lang.Throwable -> L58
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r1     // Catch: java.lang.Throwable -> L58
            r1.offerPointerEvent(r5, r6)     // Catch: java.lang.Throwable -> L58
            int r2 = r2 + (-1)
            if (r2 >= 0) goto L2e
            goto L52
        L3a:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r0 = r4.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L58
            int r1 = r0.getSize()     // Catch: java.lang.Throwable -> L58
            if (r1 <= 0) goto L52
            java.lang.Object[] r0 = r0.getContent()     // Catch: java.lang.Throwable -> L58
            r2 = 0
        L47:
            r3 = r0[r2]     // Catch: java.lang.Throwable -> L58
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r3 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine) r3     // Catch: java.lang.Throwable -> L58
            r3.offerPointerEvent(r5, r6)     // Catch: java.lang.Throwable -> L58
            int r2 = r2 + 1
            if (r2 < r1) goto L47
        L52:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r5 = r4.dispatchingPointerHandlers
            r5.clear()
            return
        L58:
            r5 = move-exception
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r6 = r4.dispatchingPointerHandlers
            r6.clear()
            throw r5
        L5f:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    private final void forEachCurrentPointerHandler(androidx.compose.ui.input.pointer.PointerEventPass r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine<?>, kotlin.Unit> r7) {
            r5 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r0 = r5.pointerHandlers
            monitor-enter(r0)
            r1 = 1
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r2 = r5.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L6d
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r3 = r5.pointerHandlers     // Catch: java.lang.Throwable -> L6d
            int r4 = r2.getSize()     // Catch: java.lang.Throwable -> L6d
            r2.addAll(r4, r3)     // Catch: java.lang.Throwable -> L6d
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            int[] r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L60
            int r6 = r6.ordinal()     // Catch: java.lang.Throwable -> L60
            r6 = r0[r6]     // Catch: java.lang.Throwable -> L60
            if (r6 == r1) goto L3e
            r0 = 2
            if (r6 == r0) goto L3e
            r0 = 3
            if (r6 == r0) goto L27
            goto L54
        L27:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r6 = r5.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L60
            int r0 = r6.getSize()     // Catch: java.lang.Throwable -> L60
            if (r0 <= 0) goto L54
            int r0 = r0 - r1
            java.lang.Object[] r6 = r6.getContent()     // Catch: java.lang.Throwable -> L60
        L34:
            r2 = r6[r0]     // Catch: java.lang.Throwable -> L60
            r7.invoke(r2)     // Catch: java.lang.Throwable -> L60
            int r0 = r0 + (-1)
            if (r0 >= 0) goto L34
            goto L54
        L3e:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r6 = r5.dispatchingPointerHandlers     // Catch: java.lang.Throwable -> L60
            int r0 = r6.getSize()     // Catch: java.lang.Throwable -> L60
            if (r0 <= 0) goto L54
            java.lang.Object[] r6 = r6.getContent()     // Catch: java.lang.Throwable -> L60
            r2 = 0
        L4b:
            r3 = r6[r2]     // Catch: java.lang.Throwable -> L60
            r7.invoke(r3)     // Catch: java.lang.Throwable -> L60
            int r2 = r2 + 1
            if (r2 < r0) goto L4b
        L54:
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r6 = r5.dispatchingPointerHandlers
            r6.clear()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L60:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine<?>> r7 = r5.dispatchingPointerHandlers
            r7.clear()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r6
        L6d:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r6
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public <R> java.lang.Object awaitPointerEventScope(kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super R> r7) {
            r5 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r7)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine r2 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine
            r3 = r1
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r2.<init>(r5, r3)
            androidx.compose.runtime.collection.MutableVector r3 = access$getPointerHandlers$p(r5)
            monitor-enter(r3)
            androidx.compose.runtime.collection.MutableVector r4 = access$getPointerHandlers$p(r5)     // Catch: java.lang.Throwable -> L51
            r4.add(r2)     // Catch: java.lang.Throwable -> L51
            r4 = r2
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Throwable -> L51
            kotlin.coroutines.Continuation r6 = kotlin.coroutines.ContinuationKt.createCoroutine(r6, r2, r4)     // Catch: java.lang.Throwable -> L51
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            java.lang.Object r4 = kotlin.Result.m6622constructorimpl(r4)     // Catch: java.lang.Throwable -> L51
            r6.resumeWith(r4)     // Catch: java.lang.Throwable -> L51
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L51
            monitor-exit(r3)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2 r6 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2
            r6.<init>(r2)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r1.invokeOnCancellation(r6)
            java.lang.Object r6 = r0.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r6 != r0) goto L50
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L50:
            return r6
        L51:
            r6 = move-exception
            monitor-exit(r3)
            throw r6
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* renamed from: getExtendedTouchPadding-NH-jbRc */
    public long mo364getExtendedTouchPaddingNHjbRc() {
            r7 = this;
            androidx.compose.ui.platform.ViewConfiguration r0 = r7.getViewConfiguration()
            long r0 = r0.mo5331getMinimumTouchTargetSizeMYxV2XQ()
            long r0 = r7.mo374toSizeXkaWNTQ(r0)
            long r2 = r7.mo365getSizeYbymL2g()
            float r4 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            int r5 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r2)
            float r5 = (float) r5
            float r4 = r4 - r5
            r5 = 0
            float r4 = java.lang.Math.max(r5, r4)
            r6 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r6
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r2)
            float r1 = (float) r1
            float r0 = r0 - r1
            float r0 = java.lang.Math.max(r5, r0)
            float r0 = r0 / r6
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r4, r0)
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public boolean getInterceptOutOfBoundsChildEvents() {
            r1 = this;
            boolean r0 = r1.interceptOutOfBoundsChildEvents
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
    public kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> getPointerInputHandler() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r1._pointerInputHandler
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* renamed from: getSize-YbymL2g */
    public long mo365getSizeYbymL2g() {
            r2 = this;
            long r0 = r2.boundsSize
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.ui.platform.ViewConfiguration r0 = r0.getViewConfiguration()
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r26 = this;
            r0 = r26
            androidx.compose.ui.input.pointer.PointerEvent r1 = r0.lastPointerEvent
            if (r1 != 0) goto L7
            return
        L7:
            java.util.List r2 = r1.getChanges()
            int r3 = r2.size()
            r4 = 0
            r5 = r4
        L11:
            if (r5 >= r3) goto L8f
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.ui.input.pointer.PointerInputChange r6 = (androidx.compose.ui.input.pointer.PointerInputChange) r6
            boolean r6 = r6.getPressed()
            if (r6 == 0) goto L8c
            java.util.List r1 = r1.getChanges()
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            int r3 = r1.size()
        L30:
            if (r4 >= r3) goto L70
            java.lang.Object r5 = r1.get(r4)
            androidx.compose.ui.input.pointer.PointerInputChange r5 = (androidx.compose.ui.input.pointer.PointerInputChange) r5
            long r7 = r5.m5044getIdJ3iCeTQ()
            long r11 = r5.m5046getPositionF1C5BW0()
            long r9 = r5.getUptimeMillis()
            float r14 = r5.getPressure()
            long r17 = r5.m5046getPositionF1C5BW0()
            long r15 = r5.getUptimeMillis()
            boolean r19 = r5.getPressed()
            boolean r20 = r5.getPressed()
            androidx.compose.ui.input.pointer.PointerInputChange r5 = new androidx.compose.ui.input.pointer.PointerInputChange
            r6 = r5
            r24 = 1536(0x600, float:2.152E-42)
            r25 = 0
            r13 = 0
            r21 = 0
            r22 = 0
            r6.<init>(r7, r9, r11, r13, r14, r15, r17, r19, r20, r21, r22, r24, r25)
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            r6.add(r5)
            int r4 = r4 + 1
            goto L30
        L70:
            java.util.List r2 = (java.util.List) r2
            androidx.compose.ui.input.pointer.PointerEvent r1 = new androidx.compose.ui.input.pointer.PointerEvent
            r1.<init>(r2)
            r0.currentEvent = r1
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r0.dispatchPointerEvent(r1, r2)
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0.dispatchPointerEvent(r1, r2)
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.dispatchPointerEvent(r1, r2)
            r1 = 0
            r0.lastPointerEvent = r1
            return
        L8c:
            int r5 = r5 + 1
            goto L11
        L8f:
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onDensityChange() {
            r0 = this;
            r0.resetPointerInputHandler()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r0 = this;
            r0.resetPointerInputHandler()
            super.onDetach()
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r7, androidx.compose.ui.input.pointer.PointerEventPass r8, long r9) {
            r6 = this;
            r6.boundsSize = r9
            androidx.compose.ui.input.pointer.PointerEventPass r9 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            if (r8 != r9) goto L8
            r6.currentEvent = r7
        L8:
            kotlinx.coroutines.Job r9 = r6.pointerInputJob
            r10 = 0
            if (r9 != 0) goto L24
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            kotlinx.coroutines.CoroutineStart r2 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1 r9 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$onPointerEvent$1
            r9.<init>(r6, r10)
            r3 = r9
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 1
            r5 = 0
            r1 = 0
            kotlinx.coroutines.Job r9 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            r6.pointerInputJob = r9
        L24:
            r6.dispatchPointerEvent(r7, r8)
            java.util.List r8 = r7.getChanges()
            int r9 = r8.size()
            r0 = 0
            r1 = r0
        L31:
            if (r1 >= r9) goto L43
            java.lang.Object r2 = r8.get(r1)
            androidx.compose.ui.input.pointer.PointerInputChange r2 = (androidx.compose.ui.input.pointer.PointerInputChange) r2
            boolean r2 = androidx.compose.ui.input.pointer.PointerEventKt.changedToUpIgnoreConsumed(r2)
            if (r2 != 0) goto L40
            goto L44
        L40:
            int r1 = r1 + 1
            goto L31
        L43:
            r0 = 1
        L44:
            if (r0 != 0) goto L47
            goto L48
        L47:
            r7 = r10
        L48:
            r6.lastPointerEvent = r7
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onViewConfigurationChange() {
            r0 = this;
            r0.resetPointerInputHandler()
            return
    }

    @Override // androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
    public void resetPointerInputHandler() {
            r2 = this;
            kotlinx.coroutines.Job r0 = r2.pointerInputJob
            if (r0 == 0) goto L11
            androidx.compose.ui.input.pointer.PointerInputResetException r1 = new androidx.compose.ui.input.pointer.PointerInputResetException
            r1.<init>()
            java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
            r0.cancel(r1)
            r0 = 0
            r2.pointerInputJob = r0
        L11:
            return
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public void setInterceptOutOfBoundsChildEvents(boolean r1) {
            r0 = this;
            r0.interceptOutOfBoundsChildEvents = r1
            return
    }

    @Override // androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
    public void setPointerInputHandler(kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.resetPointerInputHandler()
            r0._pointerInputHandler = r1
            return
    }

    public final void update$ui_release(java.lang.Object r3, java.lang.Object r4, java.lang.Object[] r5, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.PointerInputScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6) {
            r2 = this;
            java.lang.Object r0 = r2.key1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r1 = 1
            r0 = r0 ^ r1
            r2.key1 = r3
            java.lang.Object r3 = r2.key2
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L13
            r0 = r1
        L13:
            r2.key2 = r4
            java.lang.Object[] r3 = r2.keys
            if (r3 == 0) goto L1c
            if (r5 != 0) goto L1c
            r0 = r1
        L1c:
            if (r3 != 0) goto L21
            if (r5 == 0) goto L21
            r0 = r1
        L21:
            if (r3 == 0) goto L2c
            if (r5 == 0) goto L2c
            boolean r3 = java.util.Arrays.equals(r5, r3)
            if (r3 != 0) goto L2c
            goto L2d
        L2c:
            r1 = r0
        L2d:
            r2.keys = r5
            if (r1 == 0) goto L34
            r2.resetPointerInputHandler()
        L34:
            r2._pointerInputHandler = r6
            return
    }
}
