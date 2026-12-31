package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0007R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/PrioritySet;", "", "list", "", "", "(Ljava/util/List;)V", "add", "", "value", "isEmpty", "", "isNotEmpty", "peek", "takeMax", "validateHeap", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PrioritySet {
    public static final int $stable = 8;
    private final java.util.List<java.lang.Integer> list;

    static {
            return
    }

    public PrioritySet() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public PrioritySet(java.util.List<java.lang.Integer> r1) {
            r0 = this;
            r0.<init>()
            r0.list = r1
            return
    }

    public /* synthetic */ PrioritySet(java.util.List r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto Lb
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
        Lb:
            r0.<init>(r1)
            return
    }

    public final void add(int r5) {
            r4 = this;
            java.util.List<java.lang.Integer> r0 = r4.list
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2e
            java.util.List<java.lang.Integer> r0 = r4.list
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == r5) goto L2d
            java.util.List<java.lang.Integer> r0 = r4.list
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != r5) goto L2e
        L2d:
            return
        L2e:
            java.util.List<java.lang.Integer> r0 = r4.list
            int r0 = r0.size()
            java.util.List<java.lang.Integer> r1 = r4.list
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            r1.add(r2)
        L3d:
            if (r0 <= 0) goto L5e
            int r1 = r0 + 1
            int r1 = r1 >>> 1
            int r1 = r1 + (-1)
            java.util.List<java.lang.Integer> r2 = r4.list
            java.lang.Object r2 = r2.get(r1)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r5 <= r2) goto L5e
            java.util.List<java.lang.Integer> r3 = r4.list
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.set(r0, r2)
            r0 = r1
            goto L3d
        L5e:
            java.util.List<java.lang.Integer> r1 = r4.list
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.set(r0, r5)
            return
    }

    public final boolean isEmpty() {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1.list
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final boolean isNotEmpty() {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1.list
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
    }

    public final int peek() {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1.list
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final int takeMax() {
            r11 = this;
            java.util.List<java.lang.Integer> r0 = r11.list
            int r0 = r0.size()
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto Lc
            r0 = r1
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L14
            java.lang.String r0 = "Set is empty"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L14:
            java.util.List<java.lang.Integer> r0 = r11.list
            java.lang.Object r0 = r0.get(r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
        L20:
            java.util.List<java.lang.Integer> r3 = r11.list
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto Lb5
            java.util.List<java.lang.Integer> r3 = r11.list
            java.lang.Object r3 = r3.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 != r0) goto Lb5
            java.util.List<java.lang.Integer> r3 = r11.list
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r3)
            r3.set(r2, r4)
            java.util.List<java.lang.Integer> r3 = r11.list
            int r4 = r3.size()
            int r4 = r4 - r1
            r3.remove(r4)
            java.util.List<java.lang.Integer> r3 = r11.list
            int r3 = r3.size()
            java.util.List<java.lang.Integer> r4 = r11.list
            int r4 = r4.size()
            int r4 = r4 >>> r1
            r5 = r2
        L59:
            if (r5 >= r4) goto L20
            java.util.List<java.lang.Integer> r6 = r11.list
            java.lang.Object r6 = r6.get(r5)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r7 = r5 + 1
            int r7 = r7 * 2
            int r8 = r7 + (-1)
            java.util.List<java.lang.Integer> r9 = r11.list
            java.lang.Object r9 = r9.get(r8)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            if (r7 >= r3) goto L9f
            java.util.List<java.lang.Integer> r10 = r11.list
            java.lang.Object r10 = r10.get(r7)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 <= r9) goto L9f
            if (r10 <= r6) goto L20
            java.util.List<java.lang.Integer> r8 = r11.list
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r8.set(r5, r9)
            java.util.List<java.lang.Integer> r5 = r11.list
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.set(r7, r6)
            r5 = r7
            goto L59
        L9f:
            if (r9 <= r6) goto L20
            java.util.List<java.lang.Integer> r7 = r11.list
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r7.set(r5, r9)
            java.util.List<java.lang.Integer> r5 = r11.list
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.set(r8, r6)
            r5 = r8
            goto L59
        Lb5:
            return r0
    }

    public final void validateHeap() {
            r9 = this;
            java.util.List<java.lang.Integer> r0 = r9.list
            int r0 = r0.size()
            int r1 = r0 / 2
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L5c
            int r4 = r3 + 1
            int r5 = r4 * 2
            int r6 = r5 + (-1)
            java.util.List<java.lang.Integer> r7 = r9.list
            java.lang.Object r7 = r7.get(r3)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.util.List<java.lang.Integer> r8 = r9.list
            java.lang.Object r6 = r8.get(r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r8 = 1
            if (r7 < r6) goto L2f
            r6 = r8
            goto L30
        L2f:
            r6 = r2
        L30:
            java.lang.String r7 = "Check failed."
            if (r6 != 0) goto L37
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r7)
        L37:
            if (r5 >= r0) goto L55
            java.util.List<java.lang.Integer> r6 = r9.list
            java.lang.Object r3 = r6.get(r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.util.List<java.lang.Integer> r6 = r9.list
            java.lang.Object r5 = r6.get(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r3 < r5) goto L54
            goto L55
        L54:
            r8 = r2
        L55:
            if (r8 != 0) goto L5a
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r7)
        L5a:
            r3 = r4
            goto La
        L5c:
            return
    }
}
