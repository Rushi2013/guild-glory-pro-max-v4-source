package androidx.compose.foundation.text.modifiers;
/* compiled from: SelectionController.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\u000e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eR\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectionController;", "Landroidx/compose/runtime/RememberObserver;", "selectableId", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "backgroundSelectionColor", "Landroidx/compose/ui/graphics/Color;", "params", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "(JLandroidx/compose/foundation/text/selection/SelectionRegistrar;JLandroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "selectable", "Landroidx/compose/foundation/text/selection/Selectable;", "draw", "", "drawScope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "onAbandoned", "onForgotten", "onRemembered", "updateGlobalPosition", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "updateTextLayout", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionController implements androidx.compose.runtime.RememberObserver {
    public static final int $stable = 8;
    private final long backgroundSelectionColor;
    private final androidx.compose.ui.Modifier modifier;
    private androidx.compose.foundation.text.modifiers.StaticTextSelectionParams params;
    private androidx.compose.foundation.text.selection.Selectable selectable;
    private final long selectableId;
    private final androidx.compose.foundation.text.selection.SelectionRegistrar selectionRegistrar;

    static {
            return
    }

    private SelectionController(long r1, androidx.compose.foundation.text.selection.SelectionRegistrar r3, long r4, androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r6) {
            r0 = this;
            r0.<init>()
            r0.selectableId = r1
            r0.selectionRegistrar = r3
            r0.backgroundSelectionColor = r4
            r0.params = r6
            androidx.compose.foundation.text.modifiers.SelectionController$modifier$1 r4 = new androidx.compose.foundation.text.modifiers.SelectionController$modifier$1
            r4.<init>(r0)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.text.modifiers.SelectionControllerKt.access$makeSelectionModifier(r3, r1, r4)
            androidx.compose.ui.input.pointer.PointerIcon r2 = androidx.compose.foundation.text.TextPointerIcon_androidKt.getTextPointerIcon()
            r3 = 2
            r4 = 0
            r5 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.PointerIconKt.pointerHoverIcon$default(r1, r2, r5, r3, r4)
            r0.modifier = r1
            return
    }

    public /* synthetic */ SelectionController(long r10, androidx.compose.foundation.text.selection.SelectionRegistrar r12, long r13, androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r9 = this;
            r0 = r16 & 8
            if (r0 == 0) goto Lc
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams$Companion r0 = androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.Companion
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r0.getEmpty()
            r7 = r0
            goto Ld
        Lc:
            r7 = r15
        Ld:
            r8 = 0
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r1.<init>(r2, r4, r5, r7, r8)
            return
    }

    public /* synthetic */ SelectionController(long r1, androidx.compose.foundation.text.selection.SelectionRegistrar r3, long r4, androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r3, r4, r6)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.modifiers.StaticTextSelectionParams access$getParams$p(androidx.compose.foundation.text.modifiers.SelectionController r0) {
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r0.params
            return r0
    }

    public final void draw(androidx.compose.ui.graphics.drawscope.DrawScope r14) {
            r13 = this;
            androidx.compose.foundation.text.selection.SelectionRegistrar r0 = r13.selectionRegistrar
            androidx.collection.LongObjectMap r0 = r0.getSubselections()
            long r1 = r13.selectableId
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.foundation.text.selection.Selection r0 = (androidx.compose.foundation.text.selection.Selection) r0
            if (r0 != 0) goto L11
            return
        L11:
            boolean r1 = r0.getHandlesCrossed()
            if (r1 != 0) goto L20
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r0.getStart()
            int r1 = r1.getOffset()
            goto L28
        L20:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r0.getEnd()
            int r1 = r1.getOffset()
        L28:
            boolean r2 = r0.getHandlesCrossed()
            if (r2 != 0) goto L37
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.getEnd()
            int r0 = r0.getOffset()
            goto L3f
        L37:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.getStart()
            int r0 = r0.getOffset()
        L3f:
            if (r1 != r0) goto L42
            return
        L42:
            androidx.compose.foundation.text.selection.Selectable r2 = r13.selectable
            if (r2 == 0) goto L4b
            int r2 = r2.getLastVisibleOffset()
            goto L4c
        L4b:
            r2 = 0
        L4c:
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r2)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r2)
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r2 = r13.params
            androidx.compose.ui.graphics.Path r4 = r2.getPathForRange(r1, r0)
            if (r4 != 0) goto L5d
            return
        L5d:
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r13.params
            boolean r0 = r0.getShouldClip()
            if (r0 == 0) goto Lb7
            long r0 = r14.mo4396getSizeNHjbRc()
            float r8 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            long r0 = r14.mo4396getSizeNHjbRc()
            float r9 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            androidx.compose.ui.graphics.ClipOp$Companion r0 = androidx.compose.ui.graphics.ClipOp.Companion
            int r10 = r0.m3829getIntersectrtfAjoo()
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r14.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r0.getTransform()     // Catch: java.lang.Throwable -> Lab
            r6 = 0
            r7 = 0
            r5.mo4320clipRectN_I0leg(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lab
            long r5 = r13.backgroundSelectionColor     // Catch: java.lang.Throwable -> Lab
            r11 = 60
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r3 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r3, r4, r5, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Lab
            androidx.compose.ui.graphics.Canvas r14 = r0.getCanvas()
            r14.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            goto Lc4
        Lab:
            r14 = move-exception
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            throw r14
        Lb7:
            long r5 = r13.backgroundSelectionColor
            r11 = 60
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r3 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r3, r4, r5, r7, r8, r9, r10, r11, r12)
        Lc4:
            return
    }

    public final androidx.compose.ui.Modifier getModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.modifier
            return r0
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r2 = this;
            androidx.compose.foundation.text.selection.Selectable r0 = r2.selectable
            if (r0 == 0) goto Lc
            androidx.compose.foundation.text.selection.SelectionRegistrar r1 = r2.selectionRegistrar
            r1.unsubscribe(r0)
            r0 = 0
            r2.selectable = r0
        Lc:
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r2 = this;
            androidx.compose.foundation.text.selection.Selectable r0 = r2.selectable
            if (r0 == 0) goto Lc
            androidx.compose.foundation.text.selection.SelectionRegistrar r1 = r2.selectionRegistrar
            r1.unsubscribe(r0)
            r0 = 0
            r2.selectable = r0
        Lc:
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r6 = this;
            androidx.compose.foundation.text.selection.SelectionRegistrar r0 = r6.selectionRegistrar
            androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate r1 = new androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate
            long r2 = r6.selectableId
            androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$1 r4 = new androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$1
            r4.<init>(r6)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$2 r5 = new androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$2
            r5.<init>(r6)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r1.<init>(r2, r4, r5)
            androidx.compose.foundation.text.selection.Selectable r1 = (androidx.compose.foundation.text.selection.Selectable) r1
            androidx.compose.foundation.text.selection.Selectable r0 = r0.subscribe(r1)
            r6.selectable = r0
            return
    }

    public final void updateGlobalPosition(androidx.compose.ui.layout.LayoutCoordinates r4) {
            r3 = this;
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r3.params
            r1 = 0
            r2 = 2
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r4 = androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.copy$default(r0, r4, r1, r2, r1)
            r3.params = r4
            androidx.compose.foundation.text.selection.SelectionRegistrar r4 = r3.selectionRegistrar
            long r0 = r3.selectableId
            r4.notifyPositionChange(r0)
            return
    }

    public final void updateTextLayout(androidx.compose.ui.text.TextLayoutResult r4) {
            r3 = this;
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r3.params
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getTextLayoutResult()
            if (r0 == 0) goto L25
            androidx.compose.ui.text.TextLayoutInput r0 = r0.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            androidx.compose.ui.text.TextLayoutInput r1 = r4.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r1 = r1.getText()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L25
            androidx.compose.foundation.text.selection.SelectionRegistrar r0 = r3.selectionRegistrar
            long r1 = r3.selectableId
            r0.notifySelectableChange(r1)
        L25:
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r0 = r3.params
            r1 = 1
            r2 = 0
            androidx.compose.foundation.text.modifiers.StaticTextSelectionParams r4 = androidx.compose.foundation.text.modifiers.StaticTextSelectionParams.copy$default(r0, r2, r4, r1, r2)
            r3.params = r4
            return
    }
}
