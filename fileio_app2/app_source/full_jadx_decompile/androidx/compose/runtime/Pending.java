package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001J\u000e\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0004J\u000e\u0010\"\u001a\u00020#2\u0006\u0010!\u001a\u00020\u0004J\u0016\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0006J\u001e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006J\u0016\u0010+\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006J\u000e\u0010,\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0004J\u0016\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006J\u000e\u00100\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0004R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R-\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00138FX\u0086\u0084\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00061"}, d2 = {"Landroidx/compose/runtime/Pending;", "", "keyInfos", "", "Landroidx/compose/runtime/KeyInfo;", "startIndex", "", "(Ljava/util/List;I)V", "groupIndex", "getGroupIndex", "()I", "setGroupIndex", "(I)V", "groupInfos", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/runtime/GroupInfo;", "getKeyInfos", "()Ljava/util/List;", "keyMap", "Landroidx/compose/runtime/MutableScatterMultiMap;", "getKeyMap-SAeQiB4", "()Landroidx/collection/MutableScatterMap;", "keyMap$delegate", "Lkotlin/Lazy;", "getStartIndex", "used", "", "getUsed", "usedKeys", "getNext", "key", "dataKey", "nodePositionOf", "keyInfo", "recordUsed", "", "registerInsert", "", "insertIndex", "registerMoveNode", "from", "to", "count", "registerMoveSlot", "slotPositionOf", "updateNodeCount", "group", "newCount", "updatedNodeCountOf", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Pending {
    private int groupIndex;
    private final androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> groupInfos;
    private final java.util.List<androidx.compose.runtime.KeyInfo> keyInfos;
    private final kotlin.Lazy keyMap$delegate;
    private final int startIndex;
    private final java.util.List<androidx.compose.runtime.KeyInfo> usedKeys;

    public Pending(java.util.List<androidx.compose.runtime.KeyInfo> r7, int r8) {
            r6 = this;
            r6.<init>()
            r6.keyInfos = r7
            r6.startIndex = r8
            r7 = 1
            r0 = 0
            if (r8 < 0) goto Ld
            r8 = r7
            goto Le
        Ld:
            r8 = r0
        Le:
            if (r8 != 0) goto L15
            java.lang.String r8 = "Invalid start index"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r8)
        L15:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r8 = (java.util.List) r8
            r6.usedKeys = r8
            r8 = r6
            androidx.compose.runtime.Pending r8 = (androidx.compose.runtime.Pending) r8
            androidx.collection.MutableIntObjectMap r8 = new androidx.collection.MutableIntObjectMap
            r1 = 0
            r8.<init>(r0, r7, r1)
            java.util.List<androidx.compose.runtime.KeyInfo> r7 = r6.keyInfos
            int r7 = r7.size()
            r1 = r0
        L2e:
            if (r0 >= r7) goto L50
            java.util.List<androidx.compose.runtime.KeyInfo> r2 = r6.keyInfos
            java.lang.Object r2 = r2.get(r0)
            androidx.compose.runtime.KeyInfo r2 = (androidx.compose.runtime.KeyInfo) r2
            int r3 = r2.getLocation()
            androidx.compose.runtime.GroupInfo r4 = new androidx.compose.runtime.GroupInfo
            int r5 = r2.getNodes()
            r4.<init>(r0, r1, r5)
            r8.set(r3, r4)
            int r2 = r2.getNodes()
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L2e
        L50:
            r6.groupInfos = r8
            androidx.compose.runtime.Pending$keyMap$2 r7 = new androidx.compose.runtime.Pending$keyMap$2
            r7.<init>(r6)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            kotlin.Lazy r7 = kotlin.LazyKt.lazy(r7)
            r6.keyMap$delegate = r7
            return
    }

    public final int getGroupIndex() {
            r1 = this;
            int r0 = r1.groupIndex
            return r0
    }

    public final java.util.List<androidx.compose.runtime.KeyInfo> getKeyInfos() {
            r1 = this;
            java.util.List<androidx.compose.runtime.KeyInfo> r0 = r1.keyInfos
            return r0
    }

    /* renamed from: getKeyMap-SAeQiB4  reason: not valid java name */
    public final androidx.collection.MutableScatterMap<K, java.lang.Object> m3322getKeyMapSAeQiB4() {
            r1 = this;
            kotlin.Lazy r0 = r1.keyMap$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.MutableScatterMultiMap r0 = (androidx.compose.runtime.MutableScatterMultiMap) r0
            androidx.collection.MutableScatterMap r0 = r0.m3321unboximpl()
            return r0
    }

    public final androidx.compose.runtime.KeyInfo getNext(int r2, java.lang.Object r3) {
            r1 = this;
            if (r3 == 0) goto Lc
            androidx.compose.runtime.JoinedKey r0 = new androidx.compose.runtime.JoinedKey
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.<init>(r2, r3)
            goto L10
        Lc:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
        L10:
            androidx.collection.MutableScatterMap r2 = r1.m3322getKeyMapSAeQiB4()
            java.lang.Object r2 = androidx.compose.runtime.MutableScatterMultiMap.m3318popimpl(r2, r0)
            androidx.compose.runtime.KeyInfo r2 = (androidx.compose.runtime.KeyInfo) r2
            return r2
    }

    public final int getStartIndex() {
            r1 = this;
            int r0 = r1.startIndex
            return r0
    }

    public final java.util.List<androidx.compose.runtime.KeyInfo> getUsed() {
            r1 = this;
            java.util.List<androidx.compose.runtime.KeyInfo> r0 = r1.usedKeys
            return r0
    }

    public final int nodePositionOf(androidx.compose.runtime.KeyInfo r2) {
            r1 = this;
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r0 = r1.groupInfos
            int r2 = r2.getLocation()
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.runtime.GroupInfo r2 = (androidx.compose.runtime.GroupInfo) r2
            if (r2 == 0) goto L13
            int r2 = r2.getNodeIndex()
            goto L14
        L13:
            r2 = -1
        L14:
            return r2
    }

    public final boolean recordUsed(androidx.compose.runtime.KeyInfo r2) {
            r1 = this;
            java.util.List<androidx.compose.runtime.KeyInfo> r0 = r1.usedKeys
            boolean r2 = r0.add(r2)
            return r2
    }

    public final void registerInsert(androidx.compose.runtime.KeyInfo r5, int r6) {
            r4 = this;
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r0 = r4.groupInfos
            int r5 = r5.getLocation()
            androidx.compose.runtime.GroupInfo r1 = new androidx.compose.runtime.GroupInfo
            r2 = -1
            r3 = 0
            r1.<init>(r2, r6, r3)
            r0.set(r5, r1)
            return
    }

    public final void registerMoveNode(int r25, int r26, int r27) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 8
            if (r1 <= r2) goto L74
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r12 = r0.groupInfos
            androidx.collection.IntObjectMap r12 = (androidx.collection.IntObjectMap) r12
            java.lang.Object[] r13 = r12.values
            long[] r12 = r12.metadata
            int r14 = r12.length
            int r14 = r14 + (-2)
            if (r14 < 0) goto Le4
            r15 = 0
        L1e:
            r3 = r12[r15]
            long r5 = ~r3
            long r5 = r5 << r7
            long r5 = r5 & r3
            long r5 = r5 & r8
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 == 0) goto L6a
            int r5 = r15 - r14
            int r5 = ~r5
            int r5 = r5 >>> 31
            int r5 = 8 - r5
            r6 = 0
        L30:
            if (r6 >= r5) goto L68
            r18 = 255(0xff, double:1.26E-321)
            long r20 = r3 & r18
            r16 = 128(0x80, double:6.3E-322)
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L5f
            int r20 = r15 << 3
            int r20 = r20 + r6
            r20 = r13[r20]
            r10 = r20
            androidx.compose.runtime.GroupInfo r10 = (androidx.compose.runtime.GroupInfo) r10
            int r8 = r10.getNodeIndex()
            if (r1 > r8) goto L56
            int r9 = r1 + r27
            if (r8 >= r9) goto L56
            int r8 = r8 - r1
            int r8 = r8 + r2
            r10.setNodeIndex(r8)
            goto L5f
        L56:
            if (r2 > r8) goto L5f
            if (r8 >= r1) goto L5f
            int r8 = r8 + r27
            r10.setNodeIndex(r8)
        L5f:
            long r3 = r3 >> r11
            int r6 = r6 + 1
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L30
        L68:
            if (r5 != r11) goto Le4
        L6a:
            if (r15 == r14) goto Le4
            int r15 = r15 + 1
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L1e
        L74:
            if (r2 <= r1) goto Le4
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r3 = r0.groupInfos
            androidx.collection.IntObjectMap r3 = (androidx.collection.IntObjectMap) r3
            java.lang.Object[] r4 = r3.values
            long[] r3 = r3.metadata
            int r5 = r3.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto Le4
            r6 = 0
        L84:
            r8 = r3[r6]
            long r12 = ~r8
            long r12 = r12 << r7
            long r12 = r12 & r8
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r10 == 0) goto Lda
            int r10 = r6 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r12 = 0
        L9b:
            if (r12 >= r10) goto Ld3
            r18 = 255(0xff, double:1.26E-321)
            long r22 = r8 & r18
            r16 = 128(0x80, double:6.3E-322)
            int r13 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r13 >= 0) goto Lc9
            int r13 = r6 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            androidx.compose.runtime.GroupInfo r13 = (androidx.compose.runtime.GroupInfo) r13
            int r7 = r13.getNodeIndex()
            if (r1 > r7) goto Lbe
            int r14 = r1 + r27
            if (r7 >= r14) goto Lbe
            int r7 = r7 - r1
            int r7 = r7 + r2
            r13.setNodeIndex(r7)
            goto Lc9
        Lbe:
            int r14 = r1 + 1
            if (r14 > r7) goto Lc9
            if (r7 >= r2) goto Lc9
            int r7 = r7 - r27
            r13.setNodeIndex(r7)
        Lc9:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            r7 = 7
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L9b
        Ld3:
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            if (r10 != r11) goto Le4
            goto Lde
        Lda:
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        Lde:
            if (r6 == r5) goto Le4
            int r6 = r6 + 1
            r7 = 7
            goto L84
        Le4:
            return
    }

    public final void registerMoveSlot(int r25, int r26) {
            r24 = this;
            r0 = r24
            r1 = r25
            r2 = r26
            r7 = 7
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 8
            if (r1 <= r2) goto L6e
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r12 = r0.groupInfos
            androidx.collection.IntObjectMap r12 = (androidx.collection.IntObjectMap) r12
            java.lang.Object[] r13 = r12.values
            long[] r12 = r12.metadata
            int r14 = r12.length
            int r14 = r14 + (-2)
            if (r14 < 0) goto Ld8
            r15 = 0
        L1e:
            r3 = r12[r15]
            long r5 = ~r3
            long r5 = r5 << r7
            long r5 = r5 & r3
            long r5 = r5 & r8
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 == 0) goto L64
            int r5 = r15 - r14
            int r5 = ~r5
            int r5 = r5 >>> 31
            int r5 = 8 - r5
            r6 = 0
        L30:
            if (r6 >= r5) goto L62
            r18 = 255(0xff, double:1.26E-321)
            long r20 = r3 & r18
            r16 = 128(0x80, double:6.3E-322)
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L59
            int r20 = r15 << 3
            int r20 = r20 + r6
            r20 = r13[r20]
            r10 = r20
            androidx.compose.runtime.GroupInfo r10 = (androidx.compose.runtime.GroupInfo) r10
            int r8 = r10.getSlotIndex()
            if (r8 != r1) goto L50
            r10.setSlotIndex(r2)
            goto L59
        L50:
            if (r2 > r8) goto L59
            if (r8 >= r1) goto L59
            int r8 = r8 + 1
            r10.setSlotIndex(r8)
        L59:
            long r3 = r3 >> r11
            int r6 = r6 + 1
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L30
        L62:
            if (r5 != r11) goto Ld8
        L64:
            if (r15 == r14) goto Ld8
            int r15 = r15 + 1
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L1e
        L6e:
            if (r2 <= r1) goto Ld8
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r3 = r0.groupInfos
            androidx.collection.IntObjectMap r3 = (androidx.collection.IntObjectMap) r3
            java.lang.Object[] r4 = r3.values
            long[] r3 = r3.metadata
            int r5 = r3.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto Ld8
            r6 = 0
        L7e:
            r8 = r3[r6]
            long r12 = ~r8
            long r12 = r12 << r7
            long r12 = r12 & r8
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r10 == 0) goto Lce
            int r10 = r6 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r12 = 0
        L95:
            if (r12 >= r10) goto Lc7
            r18 = 255(0xff, double:1.26E-321)
            long r22 = r8 & r18
            r16 = 128(0x80, double:6.3E-322)
            int r13 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            if (r13 >= 0) goto Lbd
            int r13 = r6 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            androidx.compose.runtime.GroupInfo r13 = (androidx.compose.runtime.GroupInfo) r13
            int r7 = r13.getSlotIndex()
            if (r7 != r1) goto Lb2
            r13.setSlotIndex(r2)
            goto Lbd
        Lb2:
            int r14 = r1 + 1
            if (r14 > r7) goto Lbd
            if (r7 >= r2) goto Lbd
            int r7 = r7 + (-1)
            r13.setSlotIndex(r7)
        Lbd:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            r7 = 7
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L95
        Lc7:
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            if (r10 != r11) goto Ld8
            goto Ld2
        Lce:
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        Ld2:
            if (r6 == r5) goto Ld8
            int r6 = r6 + 1
            r7 = 7
            goto L7e
        Ld8:
            return
    }

    public final void setGroupIndex(int r1) {
            r0 = this;
            r0.groupIndex = r1
            return
    }

    public final int slotPositionOf(androidx.compose.runtime.KeyInfo r2) {
            r1 = this;
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r0 = r1.groupInfos
            int r2 = r2.getLocation()
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.runtime.GroupInfo r2 = (androidx.compose.runtime.GroupInfo) r2
            if (r2 == 0) goto L13
            int r2 = r2.getSlotIndex()
            goto L14
        L13:
            r2 = -1
        L14:
            return r2
    }

    public final boolean updateNodeCount(int r19, int r20) {
            r18 = this;
            r0 = r18
            r1 = r20
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r2 = r0.groupInfos
            r3 = r19
            java.lang.Object r2 = r2.get(r3)
            androidx.compose.runtime.GroupInfo r2 = (androidx.compose.runtime.GroupInfo) r2
            r3 = 0
            if (r2 == 0) goto L7d
            int r4 = r2.getNodeIndex()
            int r5 = r2.getNodeCount()
            int r5 = r1 - r5
            r2.setNodeCount(r1)
            if (r5 == 0) goto L7b
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r1 = r0.groupInfos
            androidx.collection.IntObjectMap r1 = (androidx.collection.IntObjectMap) r1
            java.lang.Object[] r6 = r1.values
            long[] r1 = r1.metadata
            int r7 = r1.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7b
            r8 = r3
        L2e:
            r9 = r1[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L76
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r3
        L48:
            if (r13 >= r11) goto L74
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L70
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r6[r14]
            androidx.compose.runtime.GroupInfo r14 = (androidx.compose.runtime.GroupInfo) r14
            int r15 = r14.getNodeIndex()
            if (r15 < r4) goto L70
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r2)
            if (r15 != 0) goto L70
            int r15 = r14.getNodeIndex()
            int r15 = r15 + r5
            if (r15 < 0) goto L70
            r14.setNodeIndex(r15)
        L70:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L48
        L74:
            if (r11 != r12) goto L7b
        L76:
            if (r8 == r7) goto L7b
            int r8 = r8 + 1
            goto L2e
        L7b:
            r1 = 1
            return r1
        L7d:
            return r3
    }

    public final int updatedNodeCountOf(androidx.compose.runtime.KeyInfo r3) {
            r2 = this;
            androidx.collection.MutableIntObjectMap<androidx.compose.runtime.GroupInfo> r0 = r2.groupInfos
            int r1 = r3.getLocation()
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.runtime.GroupInfo r0 = (androidx.compose.runtime.GroupInfo) r0
            if (r0 == 0) goto L13
            int r3 = r0.getNodeCount()
            goto L17
        L13:
            int r3 = r3.getNodes()
        L17:
            return r3
    }
}
