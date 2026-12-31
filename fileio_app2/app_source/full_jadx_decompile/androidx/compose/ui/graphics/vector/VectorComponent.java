package androidx.compose.ui.graphics.vector;
/* compiled from: Vector.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00106\u001a\u00020\u000eH\u0002J\b\u00107\u001a\u00020\"H\u0016J\f\u00108\u001a\u00020\u000e*\u00020\rH\u0016J\u001c\u00108\u001a\u00020\u000e*\u00020\r2\u0006\u00109\u001a\u00020-2\b\u0010:\u001a\u0004\u0018\u00010\u0011R\u001a\u0010\u0005\u001a\u00020\u00068@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020(X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R1\u00100\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020(8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b5\u0010\u0018\u001a\u0004\b1\u00102\"\u0004\b3\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "root", "Landroidx/compose/ui/graphics/vector/GroupComponent;", "(Landroidx/compose/ui/graphics/vector/GroupComponent;)V", "cacheBitmapConfig", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "getCacheBitmapConfig-_sVssgQ$ui_release", "()I", "cacheDrawScope", "Landroidx/compose/ui/graphics/vector/DrawCache;", "drawVectorBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "<set-?>", "Landroidx/compose/ui/graphics/ColorFilter;", "intrinsicColorFilter", "getIntrinsicColorFilter$ui_release", "()Landroidx/compose/ui/graphics/ColorFilter;", "setIntrinsicColorFilter$ui_release", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "intrinsicColorFilter$delegate", "Landroidx/compose/runtime/MutableState;", "invalidateCallback", "Lkotlin/Function0;", "getInvalidateCallback$ui_release", "()Lkotlin/jvm/functions/Function0;", "setInvalidateCallback$ui_release", "(Lkotlin/jvm/functions/Function0;)V", "isDirty", "", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "previousDrawSize", "Landroidx/compose/ui/geometry/Size;", "J", "getRoot", "()Landroidx/compose/ui/graphics/vector/GroupComponent;", "rootScaleX", "", "rootScaleY", "tintFilter", "viewportSize", "getViewportSize-NH-jbRc$ui_release", "()J", "setViewportSize-uvyYCjk$ui_release", "(J)V", "viewportSize$delegate", "doInvalidate", "toString", "draw", "alpha", "colorFilter", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorComponent extends androidx.compose.ui.graphics.vector.VNode {
    public static final int $stable = 8;
    private final androidx.compose.ui.graphics.vector.DrawCache cacheDrawScope;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> drawVectorBlock;
    private final androidx.compose.runtime.MutableState intrinsicColorFilter$delegate;
    private kotlin.jvm.functions.Function0<kotlin.Unit> invalidateCallback;
    private boolean isDirty;
    private java.lang.String name;
    private long previousDrawSize;
    private final androidx.compose.ui.graphics.vector.GroupComponent root;
    private float rootScaleX;
    private float rootScaleY;
    private androidx.compose.ui.graphics.ColorFilter tintFilter;
    private final androidx.compose.runtime.MutableState viewportSize$delegate;


    static {
            return
    }

    public VectorComponent(androidx.compose.ui.graphics.vector.GroupComponent r4) {
            r3 = this;
            r0 = 0
            r3.<init>(r0)
            r3.root = r4
            androidx.compose.ui.graphics.vector.VectorComponent$1 r1 = new androidx.compose.ui.graphics.vector.VectorComponent$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r4.setInvalidateListener$ui_release(r1)
            java.lang.String r4 = ""
            r3.name = r4
            r4 = 1
            r3.isDirty = r4
            androidx.compose.ui.graphics.vector.DrawCache r4 = new androidx.compose.ui.graphics.vector.DrawCache
            r4.<init>()
            r3.cacheDrawScope = r4
            androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1 r4 = androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1.INSTANCE
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r3.invalidateCallback = r4
            r4 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r4, r0)
            r3.intrinsicColorFilter$delegate = r1
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3677getZeroNHjbRc()
            androidx.compose.ui.geometry.Size r1 = androidx.compose.ui.geometry.Size.m3656boximpl(r1)
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r0, r4, r0)
            r3.viewportSize$delegate = r4
            androidx.compose.ui.geometry.Size$Companion r4 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r4.m3676getUnspecifiedNHjbRc()
            r3.previousDrawSize = r0
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.rootScaleX = r4
            r3.rootScaleY = r4
            androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1 r4 = new androidx.compose.ui.graphics.vector.VectorComponent$drawVectorBlock$1
            r4.<init>(r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r3.drawVectorBlock = r4
            return
    }

    public static final /* synthetic */ void access$doInvalidate(androidx.compose.ui.graphics.vector.VectorComponent r0) {
            r0.doInvalidate()
            return
    }

    public static final /* synthetic */ float access$getRootScaleX$p(androidx.compose.ui.graphics.vector.VectorComponent r0) {
            float r0 = r0.rootScaleX
            return r0
    }

    public static final /* synthetic */ float access$getRootScaleY$p(androidx.compose.ui.graphics.vector.VectorComponent r0) {
            float r0 = r0.rootScaleY
            return r0
    }

    private final void doInvalidate() {
            r1 = this;
            r0 = 1
            r1.isDirty = r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.invalidateCallback
            r0.invoke()
            return
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public void draw(androidx.compose.ui.graphics.drawscope.DrawScope r3) {
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            r2.draw(r3, r0, r1)
            return
    }

    public final void draw(androidx.compose.ui.graphics.drawscope.DrawScope r10, float r11, androidx.compose.ui.graphics.ColorFilter r12) {
            r9 = this;
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r9.root
            boolean r0 = r0.isTintable()
            if (r0 == 0) goto L2b
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r9.root
            long r0 = r0.m4525getTintColor0d7_KjU()
            r2 = 16
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2b
            androidx.compose.ui.graphics.ColorFilter r0 = r9.getIntrinsicColorFilter$ui_release()
            boolean r0 = androidx.compose.ui.graphics.vector.VectorKt.tintableWithAlphaMask(r0)
            if (r0 == 0) goto L2b
            boolean r0 = androidx.compose.ui.graphics.vector.VectorKt.tintableWithAlphaMask(r12)
            if (r0 == 0) goto L2b
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4060getAlpha8_sVssgQ()
            goto L31
        L2b:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4061getArgb8888_sVssgQ()
        L31:
            r2 = r0
            boolean r0 = r9.isDirty
            if (r0 != 0) goto L4c
            long r0 = r9.previousDrawSize
            long r3 = r10.mo4396getSizeNHjbRc()
            boolean r0 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r0, r3)
            if (r0 == 0) goto L4c
            int r0 = r9.m4540getCacheBitmapConfig_sVssgQ$ui_release()
            boolean r0 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r0 != 0) goto Lca
        L4c:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4060getAlpha8_sVssgQ()
            boolean r0 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r2, r0)
            if (r0 == 0) goto L68
            androidx.compose.ui.graphics.ColorFilter$Companion r3 = androidx.compose.ui.graphics.ColorFilter.Companion
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r9.root
            long r4 = r0.m4525getTintColor0d7_KjU()
            r7 = 2
            r8 = 0
            r6 = 0
            androidx.compose.ui.graphics.ColorFilter r0 = androidx.compose.ui.graphics.ColorFilter.Companion.m3881tintxETnrds$default(r3, r4, r6, r7, r8)
            goto L69
        L68:
            r0 = 0
        L69:
            r9.tintFilter = r0
            long r0 = r10.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            long r3 = r9.m4541getViewportSizeNHjbRc$ui_release()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r0 = r0 / r1
            r9.rootScaleX = r0
            long r0 = r10.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            long r3 = r9.m4541getViewportSizeNHjbRc$ui_release()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r0 = r0 / r1
            r9.rootScaleY = r0
            androidx.compose.ui.graphics.vector.DrawCache r1 = r9.cacheDrawScope
            long r3 = r10.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            double r3 = (double) r0
            double r3 = java.lang.Math.ceil(r3)
            float r0 = (float) r3
            int r0 = (int) r0
            long r3 = r10.mo4396getSizeNHjbRc()
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            float r3 = (float) r3
            int r3 = (int) r3
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r3)
            r5 = r10
            androidx.compose.ui.unit.Density r5 = (androidx.compose.ui.unit.Density) r5
            androidx.compose.ui.unit.LayoutDirection r6 = r10.getLayoutDirection()
            kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r7 = r9.drawVectorBlock
            r1.m4523drawCachedImageFqjB98A(r2, r3, r5, r6, r7)
            r0 = 0
            r9.isDirty = r0
            long r0 = r10.mo4396getSizeNHjbRc()
            r9.previousDrawSize = r0
        Lca:
            if (r12 == 0) goto Lcd
            goto Lda
        Lcd:
            androidx.compose.ui.graphics.ColorFilter r12 = r9.getIntrinsicColorFilter$ui_release()
            if (r12 == 0) goto Ld8
            androidx.compose.ui.graphics.ColorFilter r12 = r9.getIntrinsicColorFilter$ui_release()
            goto Lda
        Ld8:
            androidx.compose.ui.graphics.ColorFilter r12 = r9.tintFilter
        Lda:
            androidx.compose.ui.graphics.vector.DrawCache r0 = r9.cacheDrawScope
            r0.drawInto(r10, r11, r12)
            return
    }

    /* renamed from: getCacheBitmapConfig-_sVssgQ$ui_release  reason: not valid java name */
    public final int m4540getCacheBitmapConfig_sVssgQ$ui_release() {
            r1 = this;
            androidx.compose.ui.graphics.vector.DrawCache r0 = r1.cacheDrawScope
            androidx.compose.ui.graphics.ImageBitmap r0 = r0.getMCachedImage()
            if (r0 == 0) goto Ld
            int r0 = r0.mo3707getConfig_sVssgQ()
            goto L13
        Ld:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r0 = r0.m4061getArgb8888_sVssgQ()
        L13:
            return r0
    }

    public final androidx.compose.ui.graphics.ColorFilter getIntrinsicColorFilter$ui_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.intrinsicColorFilter$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.graphics.ColorFilter r0 = (androidx.compose.ui.graphics.ColorFilter) r0
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getInvalidateCallback$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.invalidateCallback
            return r0
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.name
            return r0
    }

    public final androidx.compose.ui.graphics.vector.GroupComponent getRoot() {
            r1 = this;
            androidx.compose.ui.graphics.vector.GroupComponent r0 = r1.root
            return r0
    }

    /* renamed from: getViewportSize-NH-jbRc$ui_release  reason: not valid java name */
    public final long m4541getViewportSizeNHjbRc$ui_release() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.viewportSize$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Size r0 = (androidx.compose.ui.geometry.Size) r0
            long r0 = r0.m3673unboximpl()
            return r0
    }

    public final void setIntrinsicColorFilter$ui_release(androidx.compose.ui.graphics.ColorFilter r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.intrinsicColorFilter$delegate
            r0.setValue(r2)
            return
    }

    public final void setInvalidateCallback$ui_release(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.invalidateCallback = r1
            return
    }

    public final void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    /* renamed from: setViewportSize-uvyYCjk$ui_release  reason: not valid java name */
    public final void m4542setViewportSizeuvyYCjk$ui_release(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.viewportSize$delegate
            androidx.compose.ui.geometry.Size r2 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
            r0.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Params: \tname: "
            r0.<init>(r1)
            java.lang.String r1 = r3.name
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = "\n\tviewportWidth: "
            r1.append(r2)
            long r1 = r3.m4541getViewportSizeNHjbRc$ui_release()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = "\n\tviewportHeight: "
            r1.append(r2)
            long r1 = r3.m4541getViewportSizeNHjbRc$ui_release()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = "\n"
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }
}
