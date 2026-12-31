package androidx.compose.foundation.gestures;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0017\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\rJ\u001f\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J@\u0010\u0014\u001a\u00020\u001526\u0010\u0016\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00150\u0017H\u0016J\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\fH\u0016J\b\u0010 \u001a\u00020\fH\u0016J\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020$H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006%"}, d2 = {"Landroidx/compose/foundation/gestures/MapDraggableAnchors;", "T", "Landroidx/compose/foundation/gestures/DraggableAnchors;", "anchors", "Landroidx/collection/ObjectFloatMap;", "(Landroidx/collection/ObjectFloatMap;)V", "size", "", "getSize", "()I", "closestAnchor", "position", "", "(F)Ljava/lang/Object;", "searchUpwards", "", "(FZ)Ljava/lang/Object;", "equals", "other", "", "forEach", "", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "anchor", "hasAnchorFor", "value", "(Ljava/lang/Object;)Z", "hashCode", "maxAnchor", "minAnchor", "positionOf", "(Ljava/lang/Object;)F", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MapDraggableAnchors<T> implements androidx.compose.foundation.gestures.DraggableAnchors<T> {
    private final androidx.collection.ObjectFloatMap<T> anchors;

    public MapDraggableAnchors(androidx.collection.ObjectFloatMap<T> r1) {
            r0 = this;
            r0.<init>()
            r0.anchors = r1
            return
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public T closestAnchor(float r19) {
            r18 = this;
            r0 = r18
            androidx.collection.ObjectFloatMap<T> r1 = r0.anchors
            java.lang.Object[] r2 = r1.keys
            float[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L57
            r6 = 2139095040(0x7f800000, float:Infinity)
            r7 = 0
            r8 = r7
        L14:
            r9 = r1[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L52
            int r11 = r8 - r4
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L2e:
            if (r13 >= r11) goto L50
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L4c
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r2[r14]
            r14 = r3[r14]
            float r14 = r19 - r14
            float r14 = java.lang.Math.abs(r14)
            int r16 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r16 > 0) goto L4c
            r6 = r14
            r5 = r15
        L4c:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L2e
        L50:
            if (r11 != r12) goto L57
        L52:
            if (r8 == r4) goto L57
            int r8 = r8 + 1
            goto L14
        L57:
            return r5
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public T closestAnchor(float r20, boolean r21) {
            r19 = this;
            r0 = r19
            androidx.collection.ObjectFloatMap<T> r1 = r0.anchors
            java.lang.Object[] r2 = r1.keys
            float[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L61
            r6 = 2139095040(0x7f800000, float:Infinity)
            r7 = 0
            r9 = r6
            r8 = r7
        L15:
            r10 = r1[r8]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L5c
            int r12 = r8 - r4
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r7
        L2f:
            if (r14 >= r12) goto L5a
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L56
            int r15 = r8 << 3
            int r15 = r15 + r14
            r16 = r2[r15]
            r15 = r3[r15]
            if (r21 == 0) goto L46
            float r15 = r15 - r20
            goto L48
        L46:
            float r15 = r20 - r15
        L48:
            r17 = 0
            int r17 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r17 >= 0) goto L4f
            r15 = r6
        L4f:
            int r17 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r17 > 0) goto L56
            r9 = r15
            r5 = r16
        L56:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L2f
        L5a:
            if (r12 != r13) goto L61
        L5c:
            if (r8 == r4) goto L61
            int r8 = r8 + 1
            goto L15
        L61:
            return r5
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.gestures.MapDraggableAnchors
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.collection.ObjectFloatMap<T> r0 = r1.anchors
            androidx.compose.foundation.gestures.MapDraggableAnchors r2 = (androidx.compose.foundation.gestures.MapDraggableAnchors) r2
            androidx.collection.ObjectFloatMap<T> r2 = r2.anchors
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public void forEach(kotlin.jvm.functions.Function2<? super T, ? super java.lang.Float, kotlin.Unit> r17) {
            r16 = this;
            r0 = r16
            androidx.collection.ObjectFloatMap<T> r1 = r0.anchors
            java.lang.Object[] r2 = r1.keys
            float[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L59
            r5 = 0
            r6 = r5
        L11:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L52
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r5
        L2b:
            if (r11 >= r9) goto L4d
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L47
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            r14 = r17
            r14.invoke(r13, r12)
            goto L49
        L47:
            r14 = r17
        L49:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L2b
        L4d:
            r14 = r17
            if (r9 != r10) goto L59
            goto L54
        L52:
            r14 = r17
        L54:
            if (r6 == r4) goto L59
            int r6 = r6 + 1
            goto L11
        L59:
            return
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public int getSize() {
            r1 = this;
            androidx.collection.ObjectFloatMap<T> r0 = r1.anchors
            int r0 = r0.getSize()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public boolean hasAnchorFor(T r2) {
            r1 = this;
            androidx.collection.ObjectFloatMap<T> r0 = r1.anchors
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            androidx.collection.ObjectFloatMap<T> r0 = r1.anchors
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public float maxAnchor() {
            r1 = this;
            androidx.collection.ObjectFloatMap<T> r0 = r1.anchors
            float r0 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$maxValueOrNaN(r0)
            return r0
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public float minAnchor() {
            r1 = this;
            androidx.collection.ObjectFloatMap<T> r0 = r1.anchors
            float r0 = androidx.compose.foundation.gestures.AnchoredDraggableKt.access$minValueOrNaN(r0)
            return r0
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    public float positionOf(T r3) {
            r2 = this;
            androidx.collection.ObjectFloatMap<T> r0 = r2.anchors
            r1 = 2143289344(0x7fc00000, float:NaN)
            float r3 = r0.getOrDefault(r3, r1)
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MapDraggableAnchors("
            r0.<init>(r1)
            androidx.collection.ObjectFloatMap<T> r1 = r2.anchors
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
