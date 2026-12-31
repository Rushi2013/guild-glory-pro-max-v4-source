package androidx.compose.ui.graphics.vector;
/* compiled from: Vector.kt */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010I\u001a\u00020\u00142\u0006\u0010J\u001a\u00020&2\u0006\u0010K\u001a\u00020\u0001J\b\u0010L\u001a\u00020\u0014H\u0002J\u0012\u0010M\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010OH\u0002J\u001a\u0010P\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020;H\u0002ø\u0001\u0000¢\u0006\u0004\bR\u0010SJ\u0010\u0010T\u001a\u00020\u00142\u0006\u0010U\u001a\u00020\u0001H\u0002J\u001e\u0010V\u001a\u00020\u00142\u0006\u0010W\u001a\u00020&2\u0006\u0010X\u001a\u00020&2\u0006\u0010Y\u001a\u00020&J\u0016\u0010Z\u001a\u00020\u00142\u0006\u0010J\u001a\u00020&2\u0006\u0010Y\u001a\u00020&J\b\u0010[\u001a\u00020\u001fH\u0016J\b\u0010\\\u001a\u00020\u0014H\u0002J\b\u0010]\u001a\u00020\u0014H\u0002J\f\u0010^\u001a\u00020\u0014*\u00020_H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R(\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R$\u0010*\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010/\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010,\"\u0004\b1\u0010.R$\u00102\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R$\u00105\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R$\u00108\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010,\"\u0004\b:\u0010.R&\u0010<\u001a\u00020;2\u0006\u0010\u001c\u001a\u00020;@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010?\u001a\u0004\b=\u0010>R$\u0010@\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010,\"\u0004\bB\u0010.R$\u0010C\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020)@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010,\"\u0004\bE\u0010.R\u0014\u0010F\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u001eR\u001a\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006`"}, d2 = {"Landroidx/compose/ui/graphics/vector/GroupComponent;", "Landroidx/compose/ui/graphics/vector/VNode;", "()V", "children", "", "clipPath", "Landroidx/compose/ui/graphics/Path;", "value", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "clipPathData", "getClipPathData", "()Ljava/util/List;", "setClipPathData", "(Ljava/util/List;)V", "groupMatrix", "Landroidx/compose/ui/graphics/Matrix;", "[F", "invalidateListener", "Lkotlin/Function1;", "", "getInvalidateListener$ui_release", "()Lkotlin/jvm/functions/Function1;", "setInvalidateListener$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "isClipPathDirty", "", "isMatrixDirty", "<set-?>", "isTintable", "()Z", "", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "numChildren", "", "getNumChildren", "()I", "", "pivotX", "getPivotX", "()F", "setPivotX", "(F)V", "pivotY", "getPivotY", "setPivotY", "rotation", "getRotation", "setRotation", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "Landroidx/compose/ui/graphics/Color;", "tintColor", "getTintColor-0d7_KjU", "()J", "J", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "willClipPath", "getWillClipPath", "wrappedListener", "insertAt", "index", "instance", "markNotTintable", "markTintForBrush", "brush", "Landroidx/compose/ui/graphics/Brush;", "markTintForColor", "color", "markTintForColor-8_81llA", "(J)V", "markTintForVNode", "node", "move", "from", "to", "count", "remove", "toString", "updateClipPath", "updateMatrix", "draw", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GroupComponent extends androidx.compose.ui.graphics.vector.VNode {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.ui.graphics.vector.VNode> children;
    private androidx.compose.ui.graphics.Path clipPath;
    private java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> clipPathData;
    private float[] groupMatrix;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> invalidateListener;
    private boolean isClipPathDirty;
    private boolean isMatrixDirty;
    private boolean isTintable;
    private java.lang.String name;
    private float pivotX;
    private float pivotY;
    private float rotation;
    private float scaleX;
    private float scaleY;
    private long tintColor;
    private float translationX;
    private float translationY;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> wrappedListener;

    static {
            return
    }

    public GroupComponent() {
            r3 = this;
            r0 = 0
            r3.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r3.children = r0
            r0 = 1
            r3.isTintable = r0
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r3.tintColor = r1
            java.util.List r1 = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath()
            r3.clipPathData = r1
            r3.isClipPathDirty = r0
            androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1 r1 = new androidx.compose.ui.graphics.vector.GroupComponent$wrappedListener$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r3.wrappedListener = r1
            java.lang.String r1 = ""
            r3.name = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r3.scaleX = r1
            r3.scaleY = r1
            r3.isMatrixDirty = r0
            return
    }

    public static final /* synthetic */ void access$markTintForVNode(androidx.compose.ui.graphics.vector.GroupComponent r0, androidx.compose.ui.graphics.vector.VNode r1) {
            r0.markTintForVNode(r1)
            return
    }

    private final boolean getWillClipPath() {
            r1 = this;
            java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r0 = r1.clipPathData
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    private final void markNotTintable() {
            r2 = this;
            r0 = 0
            r2.isTintable = r0
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            r2.tintColor = r0
            return
    }

    private final void markTintForBrush(androidx.compose.ui.graphics.Brush r3) {
            r2 = this;
            boolean r0 = r2.isTintable
            if (r0 != 0) goto L5
            return
        L5:
            if (r3 == 0) goto L18
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.SolidColor
            if (r0 == 0) goto L15
            androidx.compose.ui.graphics.SolidColor r3 = (androidx.compose.ui.graphics.SolidColor) r3
            long r0 = r3.m4175getValue0d7_KjU()
            r2.m4524markTintForColor8_81llA(r0)
            goto L18
        L15:
            r2.markNotTintable()
        L18:
            return
    }

    /* renamed from: markTintForColor-8_81llA  reason: not valid java name */
    private final void m4524markTintForColor8_81llA(long r5) {
            r4 = this;
            boolean r0 = r4.isTintable
            if (r0 != 0) goto L5
            return
        L5:
            r0 = 16
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 == 0) goto L1d
            long r2 = r4.tintColor
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r4.tintColor = r5
            goto L1d
        L14:
            boolean r5 = androidx.compose.ui.graphics.vector.VectorKt.m4547rgbEqualOWjLjI(r2, r5)
            if (r5 != 0) goto L1d
            r4.markNotTintable()
        L1d:
            return
    }

    private final void markTintForVNode(androidx.compose.ui.graphics.vector.VNode r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.vector.PathComponent
            if (r0 == 0) goto L15
            androidx.compose.ui.graphics.vector.PathComponent r3 = (androidx.compose.ui.graphics.vector.PathComponent) r3
            androidx.compose.ui.graphics.Brush r0 = r3.getFill()
            r2.markTintForBrush(r0)
            androidx.compose.ui.graphics.Brush r3 = r3.getStroke()
            r2.markTintForBrush(r3)
            goto L2c
        L15:
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.vector.GroupComponent
            if (r0 == 0) goto L2c
            androidx.compose.ui.graphics.vector.GroupComponent r3 = (androidx.compose.ui.graphics.vector.GroupComponent) r3
            boolean r0 = r3.isTintable
            if (r0 == 0) goto L29
            boolean r0 = r2.isTintable
            if (r0 == 0) goto L29
            long r0 = r3.tintColor
            r2.m4524markTintForColor8_81llA(r0)
            goto L2c
        L29:
            r2.markNotTintable()
        L2c:
            return
    }

    private final void updateClipPath() {
            r2 = this;
            boolean r0 = r2.getWillClipPath()
            if (r0 == 0) goto L15
            androidx.compose.ui.graphics.Path r0 = r2.clipPath
            if (r0 != 0) goto L10
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            r2.clipPath = r0
        L10:
            java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r1 = r2.clipPathData
            androidx.compose.ui.graphics.vector.PathParserKt.toPath(r1, r0)
        L15:
            return
    }

    private final void updateMatrix() {
            r7 = this;
            float[] r0 = r7.groupMatrix
            if (r0 != 0) goto Ld
            r0 = 1
            r1 = 0
            float[] r0 = androidx.compose.ui.graphics.Matrix.m4071constructorimpl$default(r1, r0, r1)
            r7.groupMatrix = r0
            goto L10
        Ld:
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r0)
        L10:
            float r1 = r7.translationX
            float r2 = r7.pivotX
            float r2 = r2 + r1
            float r1 = r7.translationY
            float r3 = r7.pivotY
            float r3 = r3 + r1
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r0
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r1, r2, r3, r4, r5, r6)
            float r1 = r7.rotation
            androidx.compose.ui.graphics.Matrix.m4083rotateZimpl(r0, r1)
            float r1 = r7.scaleX
            float r2 = r7.scaleY
            r3 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.ui.graphics.Matrix.m4084scaleimpl(r0, r1, r2, r3)
            float r1 = r7.pivotX
            float r2 = -r1
            float r1 = r7.pivotY
            float r3 = -r1
            r1 = r0
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public void draw(androidx.compose.ui.graphics.drawscope.DrawScope r9) {
            r8 = this;
            boolean r0 = r8.isMatrixDirty
            r1 = 0
            if (r0 == 0) goto La
            r8.updateMatrix()
            r8.isMatrixDirty = r1
        La:
            boolean r0 = r8.isClipPathDirty
            if (r0 == 0) goto L13
            r8.updateClipPath()
            r8.isClipPathDirty = r1
        L13:
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r9.getDrawContext()
            long r2 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r4 = r0.getCanvas()
            r4.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L67
            float[] r5 = r8.groupMatrix     // Catch: java.lang.Throwable -> L67
            r6 = 0
            if (r5 == 0) goto L3a
            if (r5 == 0) goto L32
            androidx.compose.ui.graphics.Matrix r5 = androidx.compose.ui.graphics.Matrix.m4069boximpl(r5)     // Catch: java.lang.Throwable -> L67
            goto L33
        L32:
            r5 = r6
        L33:
            float[] r5 = r5.m4092unboximpl()     // Catch: java.lang.Throwable -> L67
            r4.mo4325transform58bKbWc(r5)     // Catch: java.lang.Throwable -> L67
        L3a:
            androidx.compose.ui.graphics.Path r5 = r8.clipPath     // Catch: java.lang.Throwable -> L67
            boolean r7 = r8.getWillClipPath()     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L48
            if (r5 == 0) goto L48
            r7 = 2
            androidx.compose.ui.graphics.drawscope.DrawTransform.m4452clipPathmtrdDE$default(r4, r5, r1, r7, r6)     // Catch: java.lang.Throwable -> L67
        L48:
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r4 = r8.children     // Catch: java.lang.Throwable -> L67
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L67
        L4e:
            if (r1 >= r5) goto L5c
            java.lang.Object r6 = r4.get(r1)     // Catch: java.lang.Throwable -> L67
            androidx.compose.ui.graphics.vector.VNode r6 = (androidx.compose.ui.graphics.vector.VNode) r6     // Catch: java.lang.Throwable -> L67
            r6.draw(r9)     // Catch: java.lang.Throwable -> L67
            int r1 = r1 + 1
            goto L4e
        L5c:
            androidx.compose.ui.graphics.Canvas r9 = r0.getCanvas()
            r9.restore()
            r0.mo4318setSizeuvyYCjk(r2)
            return
        L67:
            r9 = move-exception
            androidx.compose.ui.graphics.Canvas r1 = r0.getCanvas()
            r1.restore()
            r0.mo4318setSizeuvyYCjk(r2)
            throw r9
    }

    public final java.util.List<androidx.compose.ui.graphics.vector.PathNode> getClipPathData() {
            r1 = this;
            java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r0 = r1.clipPathData
            return r0
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> getInvalidateListener$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> r0 = r1.invalidateListener
            return r0
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.name
            return r0
    }

    public final int getNumChildren() {
            r1 = this;
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r0 = r1.children
            int r0 = r0.size()
            return r0
    }

    public final float getPivotX() {
            r1 = this;
            float r0 = r1.pivotX
            return r0
    }

    public final float getPivotY() {
            r1 = this;
            float r0 = r1.pivotY
            return r0
    }

    public final float getRotation() {
            r1 = this;
            float r0 = r1.rotation
            return r0
    }

    public final float getScaleX() {
            r1 = this;
            float r0 = r1.scaleX
            return r0
    }

    public final float getScaleY() {
            r1 = this;
            float r0 = r1.scaleY
            return r0
    }

    /* renamed from: getTintColor-0d7_KjU  reason: not valid java name */
    public final long m4525getTintColor0d7_KjU() {
            r2 = this;
            long r0 = r2.tintColor
            return r0
    }

    public final float getTranslationX() {
            r1 = this;
            float r0 = r1.translationX
            return r0
    }

    public final float getTranslationY() {
            r1 = this;
            float r0 = r1.translationY
            return r0
    }

    public final void insertAt(int r2, androidx.compose.ui.graphics.vector.VNode r3) {
            r1 = this;
            int r0 = r1.getNumChildren()
            if (r2 >= r0) goto Lc
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r0 = r1.children
            r0.set(r2, r3)
            goto L11
        Lc:
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r2 = r1.children
            r2.add(r3)
        L11:
            r1.markTintForVNode(r3)
            kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> r2 = r1.wrappedListener
            r3.setInvalidateListener$ui_release(r2)
            r1.invalidate()
            return
    }

    public final boolean isTintable() {
            r1 = this;
            boolean r0 = r1.isTintable
            return r0
    }

    public final void move(int r5, int r6, int r7) {
            r4 = this;
            r0 = 0
            if (r5 <= r6) goto L1c
        L3:
            if (r0 >= r7) goto L35
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r1 = r4.children
            java.lang.Object r1 = r1.get(r5)
            androidx.compose.ui.graphics.vector.VNode r1 = (androidx.compose.ui.graphics.vector.VNode) r1
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r2 = r4.children
            r2.remove(r5)
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r2 = r4.children
            r2.add(r6, r1)
            int r6 = r6 + 1
            int r0 = r0 + 1
            goto L3
        L1c:
            if (r0 >= r7) goto L35
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r1 = r4.children
            java.lang.Object r1 = r1.get(r5)
            androidx.compose.ui.graphics.vector.VNode r1 = (androidx.compose.ui.graphics.vector.VNode) r1
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r2 = r4.children
            r2.remove(r5)
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r2 = r4.children
            int r3 = r6 + (-1)
            r2.add(r3, r1)
            int r0 = r0 + 1
            goto L1c
        L35:
            r4.invalidate()
            return
    }

    public final void remove(int r4, int r5) {
            r3 = this;
            r0 = 0
        L1:
            if (r0 >= r5) goto L1f
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r1 = r3.children
            int r1 = r1.size()
            if (r4 >= r1) goto L1c
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r1 = r3.children
            java.lang.Object r1 = r1.get(r4)
            androidx.compose.ui.graphics.vector.VNode r1 = (androidx.compose.ui.graphics.vector.VNode) r1
            r2 = 0
            r1.setInvalidateListener$ui_release(r2)
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r1 = r3.children
            r1.remove(r4)
        L1c:
            int r0 = r0 + 1
            goto L1
        L1f:
            r3.invalidate()
            return
    }

    public final void setClipPathData(java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r1) {
            r0 = this;
            r0.clipPathData = r1
            r1 = 1
            r0.isClipPathDirty = r1
            r0.invalidate()
            return
    }

    @Override // androidx.compose.ui.graphics.vector.VNode
    public void setInvalidateListener$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.vector.VNode, kotlin.Unit> r1) {
            r0 = this;
            r0.invalidateListener = r1
            return
    }

    public final void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            r0.invalidate()
            return
    }

    public final void setPivotX(float r1) {
            r0 = this;
            r0.pivotX = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public final void setPivotY(float r1) {
            r0 = this;
            r0.pivotY = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public final void setRotation(float r1) {
            r0 = this;
            r0.rotation = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public final void setScaleX(float r1) {
            r0 = this;
            r0.scaleX = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public final void setScaleY(float r1) {
            r0 = this;
            r0.scaleY = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public final void setTranslationX(float r1) {
            r0 = this;
            r0.translationX = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public final void setTranslationY(float r1) {
            r0 = this;
            r0.translationY = r1
            r1 = 1
            r0.isMatrixDirty = r1
            r0.invalidate()
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VGroup: "
            r0.<init>(r1)
            java.lang.String r1 = r6.name
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.List<androidx.compose.ui.graphics.vector.VNode> r1 = r6.children
            int r2 = r1.size()
            r3 = 0
        L14:
            if (r3 >= r2) goto L32
            java.lang.Object r4 = r1.get(r3)
            androidx.compose.ui.graphics.vector.VNode r4 = (androidx.compose.ui.graphics.vector.VNode) r4
            java.lang.String r5 = "\t"
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r5 = "\n"
            r4.append(r5)
            int r3 = r3 + 1
            goto L14
        L32:
            java.lang.String r0 = r0.toString()
            return r0
    }
}
