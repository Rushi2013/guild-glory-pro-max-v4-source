package androidx.compose.ui.graphics.vector;
/* compiled from: VectorPainter.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u0019H\u0014J\u0012\u0010B\u001a\u00020\u00062\b\u0010C\u001a\u0004\u0018\u00010\u001bH\u0014J\f\u0010D\u001a\u00020E*\u00020FH\u0014R+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u000f8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001b8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020%8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010'R+\u0010(\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001d8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010+R$\u0010/\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020.8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R1\u00104\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020%8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b8\u0010\r\u001a\u0004\b5\u0010'\"\u0004\b6\u00107R\u0014\u00109\u001a\u00020:X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R*\u0010=\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020%8@@@X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b>\u0010'\"\u0004\b?\u00107\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "root", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "(Landroidx/compose/ui/graphics/vector/GroupComponent;)V", "<set-?>", "", "autoMirror", "getAutoMirror$ui_release", "()Z", "setAutoMirror$ui_release", "(Z)V", "autoMirror$delegate", "Landroidx/compose/runtime/MutableState;", "bitmapConfig", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "getBitmapConfig-_sVssgQ$ui_release", "()I", "composition", "Landroidx/compose/runtime/Composition;", "getComposition$ui_release", "()Landroidx/compose/runtime/Composition;", "setComposition$ui_release", "(Landroidx/compose/runtime/Composition;)V", "currentAlpha", "", "currentColorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "drawCount", "", "value", "intrinsicColorFilter", "getIntrinsicColorFilter$ui_release", "()Landroidx/compose/ui/graphics/ColorFilter;", "setIntrinsicColorFilter$ui_release", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "invalidateCount", "getInvalidateCount", "setInvalidateCount", "(I)V", "invalidateCount$delegate", "Landroidx/compose/runtime/MutableIntState;", "", "name", "getName$ui_release", "()Ljava/lang/String;", "setName$ui_release", "(Ljava/lang/String;)V", "size", "getSize-NH-jbRc$ui_release", "setSize-uvyYCjk$ui_release", "(J)V", "size$delegate", "vector", "Landroidx/compose/ui/graphics/vector/VectorComponent;", "getVector$ui_release", "()Landroidx/compose/ui/graphics/vector/VectorComponent;", "viewportSize", "getViewportSize-NH-jbRc$ui_release", "setViewportSize-uvyYCjk$ui_release", "applyAlpha", "alpha", "applyColorFilter", "colorFilter", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorPainter extends androidx.compose.ui.graphics.painter.Painter {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState autoMirror$delegate;
    private androidx.compose.runtime.Composition composition;
    private float currentAlpha;
    private androidx.compose.ui.graphics.ColorFilter currentColorFilter;
    private int drawCount;
    private final androidx.compose.runtime.MutableIntState invalidateCount$delegate;
    private final androidx.compose.runtime.MutableState size$delegate;
    private final androidx.compose.ui.graphics.vector.VectorComponent vector;

    static {
            return
    }

    public VectorPainter() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public VectorPainter(androidx.compose.ui.graphics.vector.GroupComponent r5) {
            r4 = this;
            r4.<init>()
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3677getZeroNHjbRc()
            androidx.compose.ui.geometry.Size r0 = androidx.compose.ui.geometry.Size.m3656boximpl(r0)
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r4.size$delegate = r0
            r0 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r1, r2, r1)
            r4.autoMirror$delegate = r1
            androidx.compose.ui.graphics.vector.VectorComponent r1 = new androidx.compose.ui.graphics.vector.VectorComponent
            r1.<init>(r5)
            androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1 r5 = new androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            r5.<init>(r4)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r1.setInvalidateCallback$ui_release(r5)
            r4.vector = r1
            androidx.compose.runtime.MutableIntState r5 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r0)
            r4.invalidateCount$delegate = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            r4.currentAlpha = r5
            r5 = -1
            r4.drawCount = r5
            return
    }

    public /* synthetic */ VectorPainter(androidx.compose.ui.graphics.vector.GroupComponent r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            androidx.compose.ui.graphics.vector.GroupComponent r1 = new androidx.compose.ui.graphics.vector.GroupComponent
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ int access$getDrawCount$p(androidx.compose.ui.graphics.vector.VectorPainter r0) {
            int r0 = r0.drawCount
            return r0
    }

    public static final /* synthetic */ int access$getInvalidateCount(androidx.compose.ui.graphics.vector.VectorPainter r0) {
            int r0 = r0.getInvalidateCount()
            return r0
    }

    public static final /* synthetic */ void access$setInvalidateCount(androidx.compose.ui.graphics.vector.VectorPainter r0, int r1) {
            r0.setInvalidateCount(r1)
            return
    }

    private final int getInvalidateCount() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.invalidateCount$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final void setInvalidateCount(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.invalidateCount$delegate
            r0.setIntValue(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float r1) {
            r0 = this;
            r0.currentAlpha = r1
            r1 = 1
            return r1
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyColorFilter(androidx.compose.ui.graphics.ColorFilter r1) {
            r0 = this;
            r0.currentColorFilter = r1
            r1 = 1
            return r1
    }

    public final boolean getAutoMirror$ui_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.autoMirror$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    /* renamed from: getBitmapConfig-_sVssgQ$ui_release  reason: not valid java name */
    public final int m4548getBitmapConfig_sVssgQ$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            int r0 = r0.m4540getCacheBitmapConfig_sVssgQ$ui_release()
            return r0
    }

    public final androidx.compose.runtime.Composition getComposition$ui_release() {
            r1 = this;
            androidx.compose.runtime.Composition r0 = r1.composition
            return r0
    }

    public final androidx.compose.ui.graphics.ColorFilter getIntrinsicColorFilter$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            androidx.compose.ui.graphics.ColorFilter r0 = r0.getIntrinsicColorFilter$ui_release()
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc */
    public long mo4516getIntrinsicSizeNHjbRc() {
            r2 = this;
            long r0 = r2.m4549getSizeNHjbRc$ui_release()
            return r0
    }

    public final java.lang.String getName$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            java.lang.String r0 = r0.getName()
            return r0
    }

    /* renamed from: getSize-NH-jbRc$ui_release  reason: not valid java name */
    public final long m4549getSizeNHjbRc$ui_release() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.size$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Size r0 = (androidx.compose.ui.geometry.Size) r0
            long r0 = r0.m3673unboximpl()
            return r0
    }

    public final androidx.compose.ui.graphics.vector.VectorComponent getVector$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            return r0
    }

    /* renamed from: getViewportSize-NH-jbRc$ui_release  reason: not valid java name */
    public final long m4550getViewportSizeNHjbRc$ui_release() {
            r2 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r2.vector
            long r0 = r0.m4541getViewportSizeNHjbRc$ui_release()
            return r0
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(androidx.compose.ui.graphics.drawscope.DrawScope r11) {
            r10 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r10.vector
            androidx.compose.ui.graphics.ColorFilter r1 = r10.currentColorFilter
            if (r1 != 0) goto La
            androidx.compose.ui.graphics.ColorFilter r1 = r0.getIntrinsicColorFilter$ui_release()
        La:
            boolean r2 = r10.getAutoMirror$ui_release()
            if (r2 == 0) goto L52
            androidx.compose.ui.unit.LayoutDirection r2 = r11.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r3 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r2 != r3) goto L52
            long r2 = r11.mo4395getCenterF1C5BW0()
            androidx.compose.ui.graphics.drawscope.DrawContext r4 = r11.getDrawContext()
            long r5 = r4.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r7 = r4.getCanvas()
            r7.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r7 = r4.getTransform()     // Catch: java.lang.Throwable -> L46
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9 = 1065353216(0x3f800000, float:1.0)
            r7.mo4324scale0AR0LA0(r8, r9, r2)     // Catch: java.lang.Throwable -> L46
            float r2 = r10.currentAlpha     // Catch: java.lang.Throwable -> L46
            r0.draw(r11, r2, r1)     // Catch: java.lang.Throwable -> L46
            androidx.compose.ui.graphics.Canvas r11 = r4.getCanvas()
            r11.restore()
            r4.mo4318setSizeuvyYCjk(r5)
            goto L57
        L46:
            r11 = move-exception
            androidx.compose.ui.graphics.Canvas r0 = r4.getCanvas()
            r0.restore()
            r4.mo4318setSizeuvyYCjk(r5)
            throw r11
        L52:
            float r2 = r10.currentAlpha
            r0.draw(r11, r2, r1)
        L57:
            int r11 = r10.getInvalidateCount()
            r10.drawCount = r11
            return
    }

    public final void setAutoMirror$ui_release(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.autoMirror$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setComposition$ui_release(androidx.compose.runtime.Composition r1) {
            r0 = this;
            r0.composition = r1
            return
    }

    public final void setIntrinsicColorFilter$ui_release(androidx.compose.ui.graphics.ColorFilter r2) {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            r0.setIntrinsicColorFilter$ui_release(r2)
            return
    }

    public final void setName$ui_release(java.lang.String r2) {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            r0.setName(r2)
            return
    }

    /* renamed from: setSize-uvyYCjk$ui_release  reason: not valid java name */
    public final void m4551setSizeuvyYCjk$ui_release(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.size$delegate
            androidx.compose.ui.geometry.Size r2 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
            r0.setValue(r2)
            return
    }

    /* renamed from: setViewportSize-uvyYCjk$ui_release  reason: not valid java name */
    public final void m4552setViewportSizeuvyYCjk$ui_release(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorComponent r0 = r1.vector
            r0.m4542setViewportSizeuvyYCjk$ui_release(r2)
            return
    }
}
