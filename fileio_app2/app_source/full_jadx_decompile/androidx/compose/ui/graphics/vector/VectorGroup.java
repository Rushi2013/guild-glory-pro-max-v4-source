package androidx.compose.ui.graphics.vector;
/* compiled from: ImageVector.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010(\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002Bw\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e¢\u0006\u0002\u0010\u0011J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\u0011\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\u001dH\u0086\u0002J\b\u0010(\u001a\u00020\u001dH\u0016J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010*H\u0096\u0002R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017¨\u0006+"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorGroup;", "Landroidx/compose/ui/graphics/vector/VectorNode;", "", "name", "", "rotation", "", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "clipPathData", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "children", "(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V", "getClipPathData", "()Ljava/util/List;", "getName", "()Ljava/lang/String;", "getPivotX", "()F", "getPivotY", "getRotation", "getScaleX", "getScaleY", "size", "", "getSize", "()I", "getTranslationX", "getTranslationY", "equals", "", "other", "", "get", "index", "hashCode", "iterator", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorGroup extends androidx.compose.ui.graphics.vector.VectorNode implements java.lang.Iterable<androidx.compose.ui.graphics.vector.VectorNode>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 0;
    private final java.util.List<androidx.compose.ui.graphics.vector.VectorNode> children;
    private final java.util.List<androidx.compose.ui.graphics.vector.PathNode> clipPathData;
    private final java.lang.String name;
    private final float pivotX;
    private final float pivotY;
    private final float rotation;
    private final float scaleX;
    private final float scaleY;
    private final float translationX;
    private final float translationY;

    static {
            return
    }

    public VectorGroup() {
            r13 = this;
            r11 = 1023(0x3ff, float:1.434E-42)
            r12 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public VectorGroup(java.lang.String r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, java.util.List<? extends androidx.compose.ui.graphics.vector.PathNode> r10, java.util.List<? extends androidx.compose.ui.graphics.vector.VectorNode> r11) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.name = r2
            r1.rotation = r3
            r1.pivotX = r4
            r1.pivotY = r5
            r1.scaleX = r6
            r1.scaleY = r7
            r1.translationX = r8
            r1.translationY = r9
            r1.clipPathData = r10
            r1.children = r11
            return
    }

    public /* synthetic */ VectorGroup(java.lang.String r11, float r12, float r13, float r14, float r15, float r16, float r17, float r18, java.util.List r19, java.util.List r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
            r10 = this;
            r0 = r21
            r1 = r0 & 1
            if (r1 == 0) goto L9
            java.lang.String r1 = ""
            goto La
        L9:
            r1 = r11
        La:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L11
            r2 = r3
            goto L12
        L11:
            r2 = r12
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = r3
            goto L19
        L18:
            r4 = r13
        L19:
            r5 = r0 & 8
            if (r5 == 0) goto L1f
            r5 = r3
            goto L20
        L1f:
            r5 = r14
        L20:
            r6 = r0 & 16
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L28
            r6 = r7
            goto L29
        L28:
            r6 = r15
        L29:
            r8 = r0 & 32
            if (r8 == 0) goto L2e
            goto L30
        L2e:
            r7 = r16
        L30:
            r8 = r0 & 64
            if (r8 == 0) goto L36
            r8 = r3
            goto L38
        L36:
            r8 = r17
        L38:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L3d
            goto L3f
        L3d:
            r3 = r18
        L3f:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L48
            java.util.List r9 = androidx.compose.ui.graphics.vector.VectorKt.getEmptyPath()
            goto L4a
        L48:
            r9 = r19
        L4a:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L53
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            goto L55
        L53:
            r0 = r20
        L55:
            r11 = r10
            r12 = r1
            r13 = r2
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r3
            r20 = r9
            r21 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
    }

    public static final /* synthetic */ java.util.List access$getChildren$p(androidx.compose.ui.graphics.vector.VectorGroup r0) {
            java.util.List<androidx.compose.ui.graphics.vector.VectorNode> r0 = r0.children
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L68
            boolean r2 = r5 instanceof androidx.compose.ui.graphics.vector.VectorGroup
            if (r2 != 0) goto Lc
            goto L68
        Lc:
            java.lang.String r2 = r4.name
            androidx.compose.ui.graphics.vector.VectorGroup r5 = (androidx.compose.ui.graphics.vector.VectorGroup) r5
            java.lang.String r3 = r5.name
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L19
            return r1
        L19:
            float r2 = r4.rotation
            float r3 = r5.rotation
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.pivotX
            float r3 = r5.pivotX
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.pivotY
            float r3 = r5.pivotY
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.scaleX
            float r3 = r5.scaleX
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.scaleY
            float r3 = r5.scaleY
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.translationX
            float r3 = r5.translationX
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.translationY
            float r3 = r5.translationY
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            java.util.List<androidx.compose.ui.graphics.vector.PathNode> r2 = r4.clipPathData
            java.util.List<androidx.compose.ui.graphics.vector.PathNode> r3 = r5.clipPathData
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            java.util.List<androidx.compose.ui.graphics.vector.VectorNode> r2 = r4.children
            java.util.List<androidx.compose.ui.graphics.vector.VectorNode> r5 = r5.children
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r5 != 0) goto L67
            return r1
        L67:
            return r0
        L68:
            return r1
    }

    public final androidx.compose.ui.graphics.vector.VectorNode get(int r2) {
            r1 = this;
            java.util.List<androidx.compose.ui.graphics.vector.VectorNode> r0 = r1.children
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.graphics.vector.VectorNode r2 = (androidx.compose.ui.graphics.vector.VectorNode) r2
            return r2
    }

    public final java.util.List<androidx.compose.ui.graphics.vector.PathNode> getClipPathData() {
            r1 = this;
            java.util.List<androidx.compose.ui.graphics.vector.PathNode> r0 = r1.clipPathData
            return r0
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.name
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

    public final int getSize() {
            r1 = this;
            java.util.List<androidx.compose.ui.graphics.vector.VectorNode> r0 = r1.children
            int r0 = r0.size()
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

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.name
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r2.rotation
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.pivotX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.pivotY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.scaleX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.scaleY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.translationX
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.translationY
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.graphics.vector.PathNode> r1 = r2.clipPathData
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List<androidx.compose.ui.graphics.vector.VectorNode> r1 = r2.children
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode> iterator() {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorGroup$iterator$1 r0 = new androidx.compose.ui.graphics.vector.VectorGroup$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }
}
