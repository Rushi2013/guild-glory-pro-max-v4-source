package androidx.compose.foundation.text.input.internal;
/* compiled from: ChangeTracker.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001 B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0002\u0010\u0003J*\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\u0006\u0010\u0012\u001a\u00020\rJ\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0017J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u001e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "initialChanges", "(Landroidx/compose/foundation/text/input/internal/ChangeTracker;)V", "_changes", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/text/input/internal/ChangeTracker$Change;", "_changesTemp", "changeCount", "", "getChangeCount", "()I", "appendNewChange", "", "mergedOverlappingChange", "preMin", "preMax", "postDelta", "clearChanges", "getOriginalRange", "Landroidx/compose/ui/text/TextRange;", "changeIndex", "getOriginalRange--jx7JFs", "(I)J", "getRange", "getRange--jx7JFs", "toString", "", "trackChange", "preStart", "preEnd", "postLength", "Change", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ChangeTracker implements androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList {
    public static final int $stable = 8;
    private androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker.Change> _changes;
    private androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker.Change> _changesTemp;

    /* compiled from: ChangeTracker.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/input/internal/ChangeTracker$Change;", "", "preStart", "", "preEnd", "originalStart", "originalEnd", "(IIII)V", "getOriginalEnd", "()I", "setOriginalEnd", "(I)V", "getOriginalStart", "setOriginalStart", "getPreEnd", "setPreEnd", "getPreStart", "setPreStart", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Change {
        private int originalEnd;
        private int originalStart;
        private int preEnd;
        private int preStart;

        public Change(int r1, int r2, int r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.preStart = r1
                r0.preEnd = r2
                r0.originalStart = r3
                r0.originalEnd = r4
                return
        }

        public static /* synthetic */ androidx.compose.foundation.text.input.internal.ChangeTracker.Change copy$default(androidx.compose.foundation.text.input.internal.ChangeTracker.Change r0, int r1, int r2, int r3, int r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                int r1 = r0.preStart
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                int r2 = r0.preEnd
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                int r3 = r0.originalStart
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                int r4 = r0.originalEnd
            L18:
                androidx.compose.foundation.text.input.internal.ChangeTracker$Change r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final int component1() {
                r1 = this;
                int r0 = r1.preStart
                return r0
        }

        public final int component2() {
                r1 = this;
                int r0 = r1.preEnd
                return r0
        }

        public final int component3() {
                r1 = this;
                int r0 = r1.originalStart
                return r0
        }

        public final int component4() {
                r1 = this;
                int r0 = r1.originalEnd
                return r0
        }

        public final androidx.compose.foundation.text.input.internal.ChangeTracker.Change copy(int r2, int r3, int r4, int r5) {
                r1 = this;
                androidx.compose.foundation.text.input.internal.ChangeTracker$Change r0 = new androidx.compose.foundation.text.input.internal.ChangeTracker$Change
                r0.<init>(r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.ChangeTracker.Change
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.text.input.internal.ChangeTracker$Change r5 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r5
                int r1 = r4.preStart
                int r3 = r5.preStart
                if (r1 == r3) goto L13
                return r2
            L13:
                int r1 = r4.preEnd
                int r3 = r5.preEnd
                if (r1 == r3) goto L1a
                return r2
            L1a:
                int r1 = r4.originalStart
                int r3 = r5.originalStart
                if (r1 == r3) goto L21
                return r2
            L21:
                int r1 = r4.originalEnd
                int r5 = r5.originalEnd
                if (r1 == r5) goto L28
                return r2
            L28:
                return r0
        }

        public final int getOriginalEnd() {
                r1 = this;
                int r0 = r1.originalEnd
                return r0
        }

        public final int getOriginalStart() {
                r1 = this;
                int r0 = r1.originalStart
                return r0
        }

        public final int getPreEnd() {
                r1 = this;
                int r0 = r1.preEnd
                return r0
        }

        public final int getPreStart() {
                r1 = this;
                int r0 = r1.preStart
                return r0
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.preStart
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                int r1 = r2.preEnd
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.originalStart
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                int r0 = r0 * 31
                int r1 = r2.originalEnd
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public final void setOriginalEnd(int r1) {
                r0 = this;
                r0.originalEnd = r1
                return
        }

        public final void setOriginalStart(int r1) {
                r0 = this;
                r0.originalStart = r1
                return
        }

        public final void setPreEnd(int r1) {
                r0 = this;
                r0.preEnd = r1
                return
        }

        public final void setPreStart(int r1) {
                r0 = this;
                r0.preStart = r1
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Change(preStart="
                r0.<init>(r1)
                int r1 = r2.preStart
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", preEnd="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.preEnd
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", originalStart="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.originalStart
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", originalEnd="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.originalEnd
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public ChangeTracker() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public ChangeTracker(androidx.compose.foundation.text.input.internal.ChangeTracker r9) {
            r8 = this;
            r8.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change[] r2 = new androidx.compose.foundation.text.input.internal.ChangeTracker.Change[r1]
            r3 = 0
            r0.<init>(r2, r3)
            r8._changes = r0
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change[] r1 = new androidx.compose.foundation.text.input.internal.ChangeTracker.Change[r1]
            r0.<init>(r1, r3)
            r8._changesTemp = r0
            if (r9 == 0) goto L4a
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r9 = r9._changes
            if (r9 == 0) goto L4a
            int r0 = r9.getSize()
            if (r0 <= 0) goto L4a
            java.lang.Object[] r9 = r9.getContent()
        L28:
            r1 = r9[r3]
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r1 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r1
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r2 = r8._changes
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r4 = new androidx.compose.foundation.text.input.internal.ChangeTracker$Change
            int r5 = r1.getPreStart()
            int r6 = r1.getPreEnd()
            int r7 = r1.getOriginalStart()
            int r1 = r1.getOriginalEnd()
            r4.<init>(r5, r6, r7, r1)
            r2.add(r4)
            int r3 = r3 + 1
            if (r3 < r0) goto L28
        L4a:
            return
    }

    public /* synthetic */ ChangeTracker(androidx.compose.foundation.text.input.internal.ChangeTracker r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    private final void appendNewChange(androidx.compose.foundation.text.input.internal.ChangeTracker.Change r3, int r4, int r5, int r6) {
            r2 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r0 = r2._changesTemp
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto La
            r0 = 0
            goto L1c
        La:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r0 = r2._changesTemp
            java.lang.Object r0 = r0.last()
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r0 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r0
            int r1 = r0.getPreEnd()
            int r0 = r0.getOriginalEnd()
            int r0 = r1 - r0
        L1c:
            if (r3 != 0) goto L2b
            int r3 = r4 - r0
            int r0 = r5 - r4
            int r0 = r0 + r3
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r1 = new androidx.compose.foundation.text.input.internal.ChangeTracker$Change
            int r5 = r5 + r6
            r1.<init>(r4, r5, r3, r0)
            r3 = r1
            goto L55
        L2b:
            int r0 = r3.getPreStart()
            if (r0 <= r4) goto L37
            r3.setPreStart(r4)
            r3.setOriginalStart(r4)
        L37:
            int r4 = r3.getPreEnd()
            if (r5 <= r4) goto L4d
            int r4 = r3.getPreEnd()
            int r0 = r3.getOriginalEnd()
            int r4 = r4 - r0
            r3.setPreEnd(r5)
            int r5 = r5 - r4
            r3.setOriginalEnd(r5)
        L4d:
            int r4 = r3.getPreEnd()
            int r4 = r4 + r6
            r3.setPreEnd(r4)
        L55:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r4 = r2._changesTemp
            r4.add(r3)
            return
    }

    public final void clearChanges() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r0 = r1._changes
            r0.clear()
            return
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    public int getChangeCount() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r0 = r1._changes
            int r0 = r0.getSize()
            return r0
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* renamed from: getOriginalRange--jx7JFs */
    public long mo1105getOriginalRangejx7JFs(int r3) {
            r2 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r0 = r2._changes
            java.lang.Object[] r0 = r0.getContent()
            r3 = r0[r3]
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r3 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r3
            int r0 = r3.getOriginalStart()
            int r3 = r3.getOriginalEnd()
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r3)
            return r0
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* renamed from: getRange--jx7JFs */
    public long mo1106getRangejx7JFs(int r3) {
            r2 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r0 = r2._changes
            java.lang.Object[] r0 = r0.getContent()
            r3 = r0[r3]
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r3 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r3
            int r0 = r3.getPreStart()
            int r3 = r3.getPreEnd()
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r3)
            return r0
    }

    public java.lang.String toString() {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChangeList(changes=["
            r0.<init>(r1)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r1 = r8._changes
            int r2 = r1.getSize()
            if (r2 <= 0) goto L6d
            java.lang.Object[] r1 = r1.getContent()
            r3 = 0
        L14:
            r4 = r1[r3]
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r4 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "("
            r5.<init>(r6)
            int r6 = r4.getOriginalStart()
            java.lang.StringBuilder r5 = r5.append(r6)
            r6 = 44
            java.lang.StringBuilder r5 = r5.append(r6)
            int r7 = r4.getOriginalEnd()
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.String r7 = ")->("
            java.lang.StringBuilder r5 = r5.append(r7)
            int r7 = r4.getPreStart()
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r6)
            int r4 = r4.getPreEnd()
            java.lang.StringBuilder r4 = r5.append(r4)
            r5 = 41
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.append(r4)
            int r4 = r8.getChangeCount()
            int r4 = r4 + (-1)
            if (r3 >= r4) goto L69
            java.lang.String r4 = ", "
            r0.append(r4)
        L69:
            int r3 = r3 + 1
            if (r3 < r2) goto L14
        L6d:
            java.lang.String r1 = "])"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }

    public final void trackChange(int r6, int r7, int r8) {
            r5 = this;
            if (r6 != r7) goto L5
            if (r8 != 0) goto L5
            return
        L5:
            int r0 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r6, r7)
            int r7 = r6 - r0
            int r8 = r8 - r7
            r7 = 0
            r1 = 0
            r2 = r1
            r1 = r7
        L14:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r3 = r5._changes
            int r3 = r3.getSize()
            if (r7 >= r3) goto L70
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r3 = r5._changes
            java.lang.Object[] r3 = r3.getContent()
            r3 = r3[r7]
            androidx.compose.foundation.text.input.internal.ChangeTracker$Change r3 = (androidx.compose.foundation.text.input.internal.ChangeTracker.Change) r3
            int r4 = r3.getPreStart()
            if (r0 > r4) goto L2f
            if (r4 > r6) goto L2f
            goto L37
        L2f:
            int r4 = r3.getPreEnd()
            if (r0 > r4) goto L4c
            if (r4 > r6) goto L4c
        L37:
            if (r2 != 0) goto L3b
            r2 = r3
            goto L49
        L3b:
            int r4 = r3.getPreEnd()
            r2.setPreEnd(r4)
            int r3 = r3.getOriginalEnd()
            r2.setOriginalEnd(r3)
        L49:
            int r7 = r7 + 1
            goto L14
        L4c:
            int r4 = r3.getPreStart()
            if (r4 <= r6) goto L58
            if (r1 != 0) goto L58
            r5.appendNewChange(r2, r0, r6, r8)
            r1 = 1
        L58:
            if (r1 == 0) goto L6a
            int r4 = r3.getPreStart()
            int r4 = r4 + r8
            r3.setPreStart(r4)
            int r4 = r3.getPreEnd()
            int r4 = r4 + r8
            r3.setPreEnd(r4)
        L6a:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r4 = r5._changesTemp
            r4.add(r3)
            goto L49
        L70:
            if (r1 != 0) goto L75
            r5.appendNewChange(r2, r0, r6, r8)
        L75:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r6 = r5._changes
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.internal.ChangeTracker$Change> r7 = r5._changesTemp
            r5._changes = r7
            r5._changesTemp = r6
            r6.clear()
            return
    }
}
