package androidx.compose.material3.internal;
/* compiled from: AnchoredDraggable.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\u0017\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\rJ\u001f\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001e"}, d2 = {"Landroidx/compose/material3/internal/MapDraggableAnchors;", "T", "Landroidx/compose/material3/internal/DraggableAnchors;", "anchors", "", "", "(Ljava/util/Map;)V", "size", "", "getSize", "()I", "closestAnchor", "position", "(F)Ljava/lang/Object;", "searchUpwards", "", "(FZ)Ljava/lang/Object;", "equals", "other", "", "hasAnchorFor", "value", "(Ljava/lang/Object;)Z", "hashCode", "maxAnchor", "minAnchor", "positionOf", "(Ljava/lang/Object;)F", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MapDraggableAnchors<T> implements androidx.compose.material3.internal.DraggableAnchors<T> {
    private final java.util.Map<T, java.lang.Float> anchors;

    public MapDraggableAnchors(java.util.Map<T, java.lang.Float> r1) {
            r0 = this;
            r0.<init>()
            r0.anchors = r1
            return
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public T closestAnchor(float r8) {
            r7 = this;
            java.util.Map<T, java.lang.Float> r0 = r7.anchors
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 != 0) goto L15
            r1 = r2
            goto L58
        L15:
            java.lang.Object r1 = r0.next()
            boolean r3 = r0.hasNext()
            if (r3 != 0) goto L20
            goto L58
        L20:
            r3 = r1
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = r8 - r3
            float r3 = java.lang.Math.abs(r3)
        L33:
            java.lang.Object r4 = r0.next()
            r5 = r4
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = r8 - r5
            float r5 = java.lang.Math.abs(r5)
            int r6 = java.lang.Float.compare(r3, r5)
            if (r6 <= 0) goto L52
            r1 = r4
            r3 = r5
        L52:
            boolean r4 = r0.hasNext()
            if (r4 != 0) goto L33
        L58:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 == 0) goto L60
            java.lang.Object r2 = r1.getKey()
        L60:
            return r2
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public T closestAnchor(float r10, boolean r11) {
            r9 = this;
            java.util.Map<T, java.lang.Float> r0 = r9.anchors
            java.util.Set r0 = r0.entrySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 != 0) goto L15
            r1 = r2
            goto L65
        L15:
            java.lang.Object r1 = r0.next()
            boolean r3 = r0.hasNext()
            if (r3 != 0) goto L20
            goto L65
        L20:
            r3 = r1
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            if (r11 == 0) goto L31
            float r3 = r3 - r10
            goto L33
        L31:
            float r3 = r10 - r3
        L33:
            r4 = 0
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r6 = 2139095040(0x7f800000, float:Infinity)
            if (r5 >= 0) goto L3b
            r3 = r6
        L3b:
            java.lang.Object r5 = r0.next()
            r7 = r5
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            if (r11 == 0) goto L50
            float r7 = r7 - r10
            goto L52
        L50:
            float r7 = r10 - r7
        L52:
            int r8 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r8 >= 0) goto L57
            r7 = r6
        L57:
            int r8 = java.lang.Float.compare(r3, r7)
            if (r8 <= 0) goto L5f
            r1 = r5
            r3 = r7
        L5f:
            boolean r5 = r0.hasNext()
            if (r5 != 0) goto L3b
        L65:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r1 == 0) goto L6d
            java.lang.Object r2 = r1.getKey()
        L6d:
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.material3.internal.MapDraggableAnchors
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            androidx.compose.material3.internal.MapDraggableAnchors r2 = (androidx.compose.material3.internal.MapDraggableAnchors) r2
            java.util.Map<T, java.lang.Float> r2 = r2.anchors
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public int getSize() {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            int r0 = r0.size()
            return r0
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public boolean hasAnchorFor(T r2) {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            boolean r2 = r0.containsKey(r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public float maxAnchor() {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Float r0 = kotlin.collections.CollectionsKt.maxOrNull(r0)
            if (r0 == 0) goto L13
            float r0 = r0.floatValue()
            goto L15
        L13:
            r0 = 2143289344(0x7fc00000, float:NaN)
        L15:
            return r0
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public float minAnchor() {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Float r0 = kotlin.collections.CollectionsKt.minOrNull(r0)
            if (r0 == 0) goto L13
            float r0 = r0.floatValue()
            goto L15
        L13:
            r0 = 2143289344(0x7fc00000, float:NaN)
        L15:
            return r0
    }

    @Override // androidx.compose.material3.internal.DraggableAnchors
    public float positionOf(T r2) {
            r1 = this;
            java.util.Map<T, java.lang.Float> r0 = r1.anchors
            java.lang.Object r2 = r0.get(r2)
            java.lang.Float r2 = (java.lang.Float) r2
            if (r2 == 0) goto Lf
            float r2 = r2.floatValue()
            goto L11
        Lf:
            r2 = 2143289344(0x7fc00000, float:NaN)
        L11:
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MapDraggableAnchors("
            r0.<init>(r1)
            java.util.Map<T, java.lang.Float> r1 = r2.anchors
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
