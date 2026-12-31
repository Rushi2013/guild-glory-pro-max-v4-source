package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotIdSet.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0002J:\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002'\u0010\u0011\u001a#\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0012H\u0086\bJ\u001d\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00170\u0019H\u0086\bJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u0002J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0096\u0002J\u000e\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0002J\b\u0010\"\u001a\u00020#H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "", "", "upperSet", "", "lowerSet", "lowerBound", "belowBound", "", "(JJI[I)V", "and", "bits", "andNot", "clear", "bit", "fastFold", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "acc", "fastForEach", "", "block", "Lkotlin/Function1;", "get", "", "iterator", "", "lowest", "default", "or", "set", "toString", "", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotIdSet implements java.lang.Iterable<java.lang.Integer>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.snapshots.SnapshotIdSet.Companion Companion = null;
    private static final androidx.compose.runtime.snapshots.SnapshotIdSet EMPTY = null;
    private final int[] belowBound;
    private final int lowerBound;
    private final long lowerSet;
    private final long upperSet;

    /* compiled from: SnapshotIdSet.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet$Companion;", "", "()V", "EMPTY", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "getEMPTY", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.snapshots.SnapshotIdSet getEMPTY() {
                r1 = this;
                androidx.compose.runtime.snapshots.SnapshotIdSet r0 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getEMPTY$cp()
                return r0
        }
    }

    static {
            androidx.compose.runtime.snapshots.SnapshotIdSet$Companion r0 = new androidx.compose.runtime.snapshots.SnapshotIdSet$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.snapshots.SnapshotIdSet.Companion = r0
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            r7 = 0
            r8 = 0
            r3 = 0
            r5 = 0
            r2 = r0
            r2.<init>(r3, r5, r7, r8)
            androidx.compose.runtime.snapshots.SnapshotIdSet.EMPTY = r0
            return
    }

    private SnapshotIdSet(long r1, long r3, int r5, int[] r6) {
            r0 = this;
            r0.<init>()
            r0.upperSet = r1
            r0.lowerSet = r3
            r0.lowerBound = r5
            r0.belowBound = r6
            return
    }

    public static final /* synthetic */ int[] access$getBelowBound$p(androidx.compose.runtime.snapshots.SnapshotIdSet r0) {
            int[] r0 = r0.belowBound
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotIdSet access$getEMPTY$cp() {
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = androidx.compose.runtime.snapshots.SnapshotIdSet.EMPTY
            return r0
    }

    public static final /* synthetic */ int access$getLowerBound$p(androidx.compose.runtime.snapshots.SnapshotIdSet r0) {
            int r0 = r0.lowerBound
            return r0
    }

    public static final /* synthetic */ long access$getLowerSet$p(androidx.compose.runtime.snapshots.SnapshotIdSet r2) {
            long r0 = r2.lowerSet
            return r0
    }

    public static final /* synthetic */ long access$getUpperSet$p(androidx.compose.runtime.snapshots.SnapshotIdSet r2) {
            long r0 = r2.upperSet
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotIdSet and(androidx.compose.runtime.snapshots.SnapshotIdSet r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = androidx.compose.runtime.snapshots.SnapshotIdSet.EMPTY
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r3 == 0) goto Ld
            return r2
        Ld:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r3 == 0) goto L14
            return r2
        L14:
            int r3 = r1.lowerBound
            int r9 = r0.lowerBound
            if (r3 != r9) goto L47
            int[] r3 = r1.belowBound
            int[] r10 = r0.belowBound
            if (r3 != r10) goto L47
            long r6 = r0.upperSet
            long r11 = r1.upperSet
            long r13 = r6 & r11
            long r4 = r0.lowerSet
            r3 = r2
            long r1 = r1.lowerSet
            long r17 = r4 & r1
            r15 = 0
            int r8 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r8 != 0) goto L3a
            int r8 = (r17 > r15 ? 1 : (r17 == r15 ? 0 : -1))
            if (r8 != 0) goto L3a
            if (r10 != 0) goto L3a
            goto L44
        L3a:
            androidx.compose.runtime.snapshots.SnapshotIdSet r3 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r6 = r6 & r11
            long r1 = r1 & r4
            r4 = r3
            r5 = r6
            r7 = r1
            r4.<init>(r5, r7, r9, r10)
        L44:
            r2 = r3
            goto L135
        L47:
            r3 = r2
            int[] r2 = r0.belowBound
            r4 = 1
            r6 = 64
            r7 = 0
            if (r2 != 0) goto Lc4
            int[] r2 = access$getBelowBound$p(r19)
            if (r2 == 0) goto L6a
            int r8 = r2.length
            r9 = r7
        L59:
            if (r9 >= r8) goto L6a
            r10 = r2[r9]
            boolean r11 = r1.get(r10)
            if (r11 == 0) goto L67
            androidx.compose.runtime.snapshots.SnapshotIdSet r3 = r3.set(r10)
        L67:
            int r9 = r9 + 1
            goto L59
        L6a:
            r2 = r3
            long r8 = access$getLowerSet$p(r19)
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L97
            r3 = r7
        L76:
            if (r3 >= r6) goto L97
            long r8 = access$getLowerSet$p(r19)
            long r12 = r4 << r3
            long r8 = r8 & r12
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L92
            int r8 = access$getLowerBound$p(r19)
            int r8 = r8 + r3
            boolean r9 = r1.get(r8)
            if (r9 == 0) goto L92
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r2.set(r8)
        L92:
            int r3 = r3 + 1
            r10 = 0
            goto L76
        L97:
            long r8 = access$getUpperSet$p(r19)
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L135
        La1:
            if (r7 >= r6) goto L135
            long r8 = access$getUpperSet$p(r19)
            long r12 = r4 << r7
            long r8 = r8 & r12
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto Lbf
            int r3 = r7 + 64
            int r8 = access$getLowerBound$p(r19)
            int r3 = r3 + r8
            boolean r8 = r1.get(r3)
            if (r8 == 0) goto Lbf
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r2.set(r3)
        Lbf:
            int r7 = r7 + 1
            r10 = 0
            goto La1
        Lc4:
            int[] r2 = access$getBelowBound$p(r20)
            if (r2 == 0) goto Ldd
            int r8 = r2.length
            r9 = r7
        Lcc:
            if (r9 >= r8) goto Ldd
            r10 = r2[r9]
            boolean r11 = r0.get(r10)
            if (r11 == 0) goto Lda
            androidx.compose.runtime.snapshots.SnapshotIdSet r3 = r3.set(r10)
        Lda:
            int r9 = r9 + 1
            goto Lcc
        Ldd:
            r2 = r3
            long r8 = access$getLowerSet$p(r20)
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L10a
            r3 = r7
        Le9:
            if (r3 >= r6) goto L10a
            long r8 = access$getLowerSet$p(r20)
            long r12 = r4 << r3
            long r8 = r8 & r12
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L105
            int r8 = access$getLowerBound$p(r20)
            int r8 = r8 + r3
            boolean r9 = r0.get(r8)
            if (r9 == 0) goto L105
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r2.set(r8)
        L105:
            int r3 = r3 + 1
            r10 = 0
            goto Le9
        L10a:
            long r8 = access$getUpperSet$p(r20)
            r10 = 0
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L135
        L114:
            if (r7 >= r6) goto L135
            long r8 = access$getUpperSet$p(r20)
            long r12 = r4 << r7
            long r8 = r8 & r12
            int r3 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r3 == 0) goto L132
            int r3 = r7 + 64
            int r8 = access$getLowerBound$p(r20)
            int r3 = r3 + r8
            boolean r8 = r0.get(r3)
            if (r8 == 0) goto L132
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r2.set(r3)
        L132:
            int r7 = r7 + 1
            goto L114
        L135:
            return r2
    }

    public final androidx.compose.runtime.snapshots.SnapshotIdSet andNot(androidx.compose.runtime.snapshots.SnapshotIdSet r13) {
            r12 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = androidx.compose.runtime.snapshots.SnapshotIdSet.EMPTY
            if (r13 != r0) goto L5
            return r12
        L5:
            if (r12 != r0) goto L8
            return r0
        L8:
            int r0 = r13.lowerBound
            int r6 = r12.lowerBound
            if (r0 != r6) goto L29
            int[] r0 = r13.belowBound
            int[] r7 = r12.belowBound
            if (r0 != r7) goto L29
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r1 = r12.upperSet
            long r3 = r13.upperSet
            long r3 = ~r3
            long r2 = r1 & r3
            long r4 = r12.lowerSet
            long r8 = r13.lowerSet
            long r8 = ~r8
            long r4 = r4 & r8
            r1 = r0
            r1.<init>(r2, r4, r6, r7)
            goto L98
        L29:
            int[] r0 = access$getBelowBound$p(r13)
            r1 = 0
            if (r0 == 0) goto L41
            int r2 = r0.length
            r4 = r12
            r3 = r1
        L33:
            if (r3 >= r2) goto L42
            r5 = r0[r3]
            r6 = r4
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r6
            androidx.compose.runtime.snapshots.SnapshotIdSet r4 = r4.clear(r5)
            int r3 = r3 + 1
            goto L33
        L41:
            r4 = r12
        L42:
            long r2 = access$getLowerSet$p(r13)
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r2 = 1
            r7 = 64
            if (r0 == 0) goto L6d
            r0 = r1
        L51:
            if (r0 >= r7) goto L6d
            long r8 = access$getLowerSet$p(r13)
            long r10 = r2 << r0
            long r8 = r8 & r10
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 == 0) goto L6a
            int r8 = access$getLowerBound$p(r13)
            int r8 = r8 + r0
            r9 = r4
            androidx.compose.runtime.snapshots.SnapshotIdSet r9 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r9
            androidx.compose.runtime.snapshots.SnapshotIdSet r4 = r4.clear(r8)
        L6a:
            int r0 = r0 + 1
            goto L51
        L6d:
            long r8 = access$getUpperSet$p(r13)
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 == 0) goto L94
        L75:
            if (r1 >= r7) goto L94
            long r8 = access$getUpperSet$p(r13)
            long r10 = r2 << r1
            long r8 = r8 & r10
            int r0 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r0 == 0) goto L91
            int r0 = r1 + 64
            int r8 = access$getLowerBound$p(r13)
            int r0 = r0 + r8
            r8 = r4
            androidx.compose.runtime.snapshots.SnapshotIdSet r8 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r8
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r4.clear(r0)
            r4 = r0
        L91:
            int r1 = r1 + 1
            goto L75
        L94:
            r0 = r4
            r13 = r0
            androidx.compose.runtime.snapshots.SnapshotIdSet r13 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r13
        L98:
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotIdSet clear(int r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            int r6 = r0.lowerBound
            int r2 = r1 - r6
            r3 = 0
            r7 = 1
            r5 = 64
            if (r2 < 0) goto L2c
            if (r2 >= r5) goto L2c
            long r1 = r7 << r2
            long r7 = r0.lowerSet
            long r9 = r7 & r1
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 == 0) goto L8b
            androidx.compose.runtime.snapshots.SnapshotIdSet r9 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r3 = r0.upperSet
            long r1 = ~r1
            long r7 = r7 & r1
            int[] r10 = r0.belowBound
            r1 = r9
            r2 = r3
            r4 = r7
            r7 = r10
            r1.<init>(r2, r4, r6, r7)
            return r9
        L2c:
            if (r2 < r5) goto L4b
            r9 = 128(0x80, float:1.8E-43)
            if (r2 >= r9) goto L4b
            int r2 = r2 - r5
            long r1 = r7 << r2
            long r7 = r0.upperSet
            long r9 = r7 & r1
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 == 0) goto L8b
            androidx.compose.runtime.snapshots.SnapshotIdSet r9 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r1 = ~r1
            long r2 = r7 & r1
            long r4 = r0.lowerSet
            int[] r7 = r0.belowBound
            r1 = r9
            r1.<init>(r2, r4, r6, r7)
            return r9
        L4b:
            if (r2 >= 0) goto L8b
            int[] r2 = r0.belowBound
            if (r2 == 0) goto L8b
            int r1 = androidx.compose.runtime.snapshots.SnapshotIdSetKt.binarySearch(r2, r1)
            if (r1 < 0) goto L8b
            int r3 = r2.length
            int r4 = r3 + (-1)
            if (r4 != 0) goto L6a
            androidx.compose.runtime.snapshots.SnapshotIdSet r1 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r6 = r0.upperSet
            long r8 = r0.lowerSet
            int r10 = r0.lowerBound
            r11 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r11)
            return r1
        L6a:
            int[] r5 = new int[r4]
            if (r1 <= 0) goto L72
            r6 = 0
            kotlin.collections.ArraysKt.copyInto(r2, r5, r6, r6, r1)
        L72:
            if (r1 >= r4) goto L79
            int r4 = r1 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r5, r1, r4, r3)
        L79:
            androidx.compose.runtime.snapshots.SnapshotIdSet r1 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r13 = r0.upperSet
            long r2 = r0.lowerSet
            int r4 = r0.lowerBound
            r12 = r1
            r15 = r2
            r17 = r4
            r18 = r5
            r12.<init>(r13, r15, r17, r18)
            return r1
        L8b:
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotIdSet fastFold(androidx.compose.runtime.snapshots.SnapshotIdSet r12, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.snapshots.SnapshotIdSet, ? super java.lang.Integer, androidx.compose.runtime.snapshots.SnapshotIdSet> r13) {
            r11 = this;
            int[] r0 = access$getBelowBound$p(r11)
            r1 = 0
            if (r0 == 0) goto L18
            int r2 = r0.length
            r3 = r1
        L9:
            if (r3 >= r2) goto L18
            r4 = r0[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r12 = r13.invoke(r12, r4)
            int r3 = r3 + 1
            goto L9
        L18:
            long r2 = access$getLowerSet$p(r11)
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r2 = 1
            r6 = 64
            if (r0 == 0) goto L44
            r0 = r1
        L27:
            if (r0 >= r6) goto L44
            long r7 = access$getLowerSet$p(r11)
            long r9 = r2 << r0
            long r7 = r7 & r9
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L41
            int r7 = access$getLowerBound$p(r11)
            int r7 = r7 + r0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r12 = r13.invoke(r12, r7)
        L41:
            int r0 = r0 + 1
            goto L27
        L44:
            long r7 = access$getUpperSet$p(r11)
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L6b
        L4c:
            if (r1 >= r6) goto L6b
            long r7 = access$getUpperSet$p(r11)
            long r9 = r2 << r1
            long r7 = r7 & r9
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L68
            int r0 = r1 + 64
            int r7 = access$getLowerBound$p(r11)
            int r0 = r0 + r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r12 = r13.invoke(r12, r0)
        L68:
            int r1 = r1 + 1
            goto L4c
        L6b:
            androidx.compose.runtime.snapshots.SnapshotIdSet r12 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r12
            return r12
    }

    public final void fastForEach(kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r12) {
            r11 = this;
            int[] r0 = access$getBelowBound$p(r11)
            r1 = 0
            if (r0 == 0) goto L17
            int r2 = r0.length
            r3 = r1
        L9:
            if (r3 >= r2) goto L17
            r4 = r0[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r12.invoke(r4)
            int r3 = r3 + 1
            goto L9
        L17:
            long r2 = access$getLowerSet$p(r11)
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r2 = 1
            r6 = 64
            if (r0 == 0) goto L42
            r0 = r1
        L26:
            if (r0 >= r6) goto L42
            long r7 = access$getLowerSet$p(r11)
            long r9 = r2 << r0
            long r7 = r7 & r9
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L3f
            int r7 = access$getLowerBound$p(r11)
            int r7 = r7 + r0
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r12.invoke(r7)
        L3f:
            int r0 = r0 + 1
            goto L26
        L42:
            long r7 = access$getUpperSet$p(r11)
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L68
        L4a:
            if (r1 >= r6) goto L68
            long r7 = access$getUpperSet$p(r11)
            long r9 = r2 << r1
            long r7 = r7 & r9
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 == 0) goto L65
            int r0 = r1 + 64
            int r7 = access$getLowerBound$p(r11)
            int r0 = r0 + r7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12.invoke(r0)
        L65:
            int r1 = r1 + 1
            goto L4a
        L68:
            return
    }

    public final boolean get(int r11) {
            r10 = this;
            int r0 = r10.lowerBound
            int r0 = r11 - r0
            r1 = 0
            r3 = 1
            r5 = 1
            r6 = 64
            r7 = 0
            if (r0 < 0) goto L1b
            if (r0 >= r6) goto L1b
            long r3 = r3 << r0
            long r8 = r10.lowerSet
            long r3 = r3 & r8
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L19
            goto L1a
        L19:
            r5 = r7
        L1a:
            return r5
        L1b:
            if (r0 < r6) goto L2d
            r8 = 128(0x80, float:1.8E-43)
            if (r0 >= r8) goto L2d
            int r0 = r0 - r6
            long r3 = r3 << r0
            long r8 = r10.upperSet
            long r3 = r3 & r8
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L2b
            goto L2c
        L2b:
            r5 = r7
        L2c:
            return r5
        L2d:
            if (r0 <= 0) goto L30
            return r7
        L30:
            int[] r0 = r10.belowBound
            if (r0 == 0) goto L3d
            int r11 = androidx.compose.runtime.snapshots.SnapshotIdSetKt.binarySearch(r0, r11)
            if (r11 < 0) goto L3b
            goto L3c
        L3b:
            r5 = r7
        L3c:
            r7 = r5
        L3d:
            return r7
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<java.lang.Integer> iterator() {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1 r0 = new androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.sequence(r0)
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final int lowest(int r6) {
            r5 = this;
            int[] r0 = r5.belowBound
            if (r0 == 0) goto L8
            r6 = 0
            r6 = r0[r6]
            return r6
        L8:
            long r0 = r5.lowerSet
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L18
            int r6 = r5.lowerBound
            int r0 = java.lang.Long.numberOfTrailingZeros(r0)
            int r6 = r6 + r0
            return r6
        L18:
            long r0 = r5.upperSet
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L27
            int r6 = r5.lowerBound
            int r6 = r6 + 64
            int r0 = java.lang.Long.numberOfTrailingZeros(r0)
            int r6 = r6 + r0
        L27:
            return r6
    }

    public final androidx.compose.runtime.snapshots.SnapshotIdSet or(androidx.compose.runtime.snapshots.SnapshotIdSet r13) {
            r12 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = androidx.compose.runtime.snapshots.SnapshotIdSet.EMPTY
            if (r13 != r0) goto L5
            return r12
        L5:
            if (r12 != r0) goto L8
            return r13
        L8:
            int r0 = r13.lowerBound
            int r6 = r12.lowerBound
            if (r0 != r6) goto L27
            int[] r0 = r13.belowBound
            int[] r7 = r12.belowBound
            if (r0 != r7) goto L27
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r1 = r12.upperSet
            long r3 = r13.upperSet
            long r2 = r1 | r3
            long r4 = r12.lowerSet
            long r8 = r13.lowerSet
            long r4 = r4 | r8
            r1 = r0
            r1.<init>(r2, r4, r6, r7)
            goto Lf5
        L27:
            int[] r0 = r12.belowBound
            r1 = 1
            r3 = 64
            r4 = 0
            r5 = 0
            if (r0 != 0) goto L8d
            int[] r0 = access$getBelowBound$p(r12)
            if (r0 == 0) goto L45
            int r7 = r0.length
            r8 = r4
        L3a:
            if (r8 >= r7) goto L45
            r9 = r0[r8]
            androidx.compose.runtime.snapshots.SnapshotIdSet r13 = r13.set(r9)
            int r8 = r8 + 1
            goto L3a
        L45:
            long r7 = access$getLowerSet$p(r12)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L67
            r0 = r4
        L4e:
            if (r0 >= r3) goto L67
            long r7 = access$getLowerSet$p(r12)
            long r9 = r1 << r0
            long r7 = r7 & r9
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L64
            int r7 = access$getLowerBound$p(r12)
            int r7 = r7 + r0
            androidx.compose.runtime.snapshots.SnapshotIdSet r13 = r13.set(r7)
        L64:
            int r0 = r0 + 1
            goto L4e
        L67:
            long r7 = access$getUpperSet$p(r12)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L8a
        L6f:
            if (r4 >= r3) goto L8a
            long r7 = access$getUpperSet$p(r12)
            long r9 = r1 << r4
            long r7 = r7 & r9
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L87
            int r0 = r4 + 64
            int r7 = access$getLowerBound$p(r12)
            int r0 = r0 + r7
            androidx.compose.runtime.snapshots.SnapshotIdSet r13 = r13.set(r0)
        L87:
            int r4 = r4 + 1
            goto L6f
        L8a:
            r0 = r13
            goto Lf5
        L8d:
            int[] r0 = access$getBelowBound$p(r13)
            if (r0 == 0) goto La4
            int r7 = r0.length
            r9 = r12
            r8 = r4
        L96:
            if (r8 >= r7) goto La5
            r10 = r0[r8]
            r11 = r9
            androidx.compose.runtime.snapshots.SnapshotIdSet r11 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r11
            androidx.compose.runtime.snapshots.SnapshotIdSet r9 = r9.set(r10)
            int r8 = r8 + 1
            goto L96
        La4:
            r9 = r12
        La5:
            long r7 = access$getLowerSet$p(r13)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto Lca
            r0 = r4
        Lae:
            if (r0 >= r3) goto Lca
            long r7 = access$getLowerSet$p(r13)
            long r10 = r1 << r0
            long r7 = r7 & r10
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto Lc7
            int r7 = access$getLowerBound$p(r13)
            int r7 = r7 + r0
            r8 = r9
            androidx.compose.runtime.snapshots.SnapshotIdSet r8 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r8
            androidx.compose.runtime.snapshots.SnapshotIdSet r9 = r9.set(r7)
        Lc7:
            int r0 = r0 + 1
            goto Lae
        Lca:
            long r7 = access$getUpperSet$p(r13)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto Lf1
        Ld2:
            if (r4 >= r3) goto Lf1
            long r7 = access$getUpperSet$p(r13)
            long r10 = r1 << r4
            long r7 = r7 & r10
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto Lee
            int r0 = r4 + 64
            int r7 = access$getLowerBound$p(r13)
            int r0 = r0 + r7
            r7 = r9
            androidx.compose.runtime.snapshots.SnapshotIdSet r7 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r7
            androidx.compose.runtime.snapshots.SnapshotIdSet r0 = r9.set(r0)
            r9 = r0
        Lee:
            int r4 = r4 + 1
            goto Ld2
        Lf1:
            r0 = r9
            r13 = r0
            androidx.compose.runtime.snapshots.SnapshotIdSet r13 = (androidx.compose.runtime.snapshots.SnapshotIdSet) r13
        Lf5:
            return r0
    }

    public final androidx.compose.runtime.snapshots.SnapshotIdSet set(int r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            int r6 = r0.lowerBound
            int r2 = r1 - r6
            r3 = 1
            r7 = 0
            r5 = 64
            if (r2 < 0) goto L2a
            if (r2 >= r5) goto L2a
            long r1 = r3 << r2
            long r3 = r0.lowerSet
            long r9 = r3 & r1
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 != 0) goto Lfb
            androidx.compose.runtime.snapshots.SnapshotIdSet r8 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r9 = r0.upperSet
            long r4 = r3 | r1
            int[] r7 = r0.belowBound
            r1 = r8
            r2 = r9
            r1.<init>(r2, r4, r6, r7)
            return r8
        L2a:
            r9 = 128(0x80, float:1.8E-43)
            if (r2 < r5) goto L48
            if (r2 >= r9) goto L48
            int r2 = r2 - r5
            long r1 = r3 << r2
            long r3 = r0.upperSet
            long r9 = r3 & r1
            int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r5 != 0) goto Lfb
            androidx.compose.runtime.snapshots.SnapshotIdSet r8 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r2 = r3 | r1
            long r4 = r0.lowerSet
            int[] r7 = r0.belowBound
            r1 = r8
            r1.<init>(r2, r4, r6, r7)
            return r8
        L48:
            if (r2 < r9) goto Lc2
            boolean r2 = r19.get(r20)
            if (r2 != 0) goto Lfb
            long r11 = r0.upperSet
            long r13 = r0.lowerSet
            int r2 = r0.lowerBound
            int r6 = r1 + 1
            int r6 = r6 / r5
            int r6 = r6 * r5
            r9 = 0
            r14 = r13
            r12 = r11
        L5d:
            if (r2 >= r6) goto La7
            int r11 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r11 == 0) goto L9a
            if (r9 != 0) goto L80
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r9 = (java.util.List) r9
            int[] r11 = r0.belowBound
            if (r11 == 0) goto L80
            int r10 = r11.length
            r7 = 0
        L72:
            if (r7 >= r10) goto L80
            r8 = r11[r7]
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.add(r8)
            int r7 = r7 + 1
            goto L72
        L80:
            r7 = 0
        L81:
            if (r7 >= r5) goto L98
            long r10 = r3 << r7
            long r10 = r10 & r14
            r17 = 0
            int r8 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r8 == 0) goto L95
            int r8 = r7 + r2
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.add(r8)
        L95:
            int r7 = r7 + 1
            goto L81
        L98:
            r7 = 0
        L9a:
            int r10 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r10 != 0) goto La2
            r16 = r6
            r14 = r7
            goto La9
        La2:
            int r2 = r2 + 64
            r14 = r12
            r12 = r7
            goto L5d
        La7:
            r16 = r2
        La9:
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            if (r9 == 0) goto Lb5
            java.util.Collection r9 = (java.util.Collection) r9
            int[] r3 = kotlin.collections.CollectionsKt.toIntArray(r9)
            if (r3 != 0) goto Lb7
        Lb5:
            int[] r3 = r0.belowBound
        Lb7:
            r17 = r3
            r11 = r2
            r11.<init>(r12, r14, r16, r17)
            androidx.compose.runtime.snapshots.SnapshotIdSet r1 = r2.set(r1)
            return r1
        Lc2:
            int[] r2 = r0.belowBound
            if (r2 != 0) goto Ld5
            androidx.compose.runtime.snapshots.SnapshotIdSet r8 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r2 = r0.upperSet
            long r4 = r0.lowerSet
            int[] r7 = new int[]{r20}
            r1 = r8
            r1.<init>(r2, r4, r6, r7)
            return r8
        Ld5:
            int r3 = androidx.compose.runtime.snapshots.SnapshotIdSetKt.binarySearch(r2, r1)
            if (r3 >= 0) goto Lfb
            int r3 = r3 + 1
            int r3 = -r3
            int r4 = r2.length
            int r5 = r4 + 1
            int[] r12 = new int[r5]
            r5 = 0
            kotlin.collections.ArraysKt.copyInto(r2, r12, r5, r5, r3)
            int r5 = r3 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r12, r5, r3, r4)
            r12[r3] = r1
            androidx.compose.runtime.snapshots.SnapshotIdSet r1 = new androidx.compose.runtime.snapshots.SnapshotIdSet
            long r7 = r0.upperSet
            long r9 = r0.lowerSet
            int r11 = r0.lowerBound
            r6 = r1
            r6.<init>(r7, r9, r11, r12)
            return r1
        Lfb:
            return r0
    }

    public java.lang.String toString() {
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " ["
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r13
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L27:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r1.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.add(r3)
            goto L27
        L3f:
            r4 = r2
            java.util.List r4 = (java.util.List) r4
            r11 = 63
            r12 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r1 = androidx.compose.runtime.snapshots.ListUtilsKt.fastJoinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 93
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
