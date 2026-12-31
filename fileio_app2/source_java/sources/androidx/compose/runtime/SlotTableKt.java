package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u0010\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\u001a\"\u0010\u0016\u001a\u00020\u0017*\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u001b\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u001e\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u001f\u001a\u00020 *\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010!\u001a\u00020 *\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\"\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00010$*\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020\u0001H\u0002\u001a7\u0010&\u001a\u00020\u0001\"\u0004\b\u0000\u0010'*\u0012\u0012\u0004\u0012\u0002H'0(j\b\u0012\u0004\u0012\u0002H'`)2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H'\u0012\u0004\u0012\u00020 0+H\u0082\b\u001a>\u0010,\u001a\u0004\u0018\u0001H'\"\u0004\b\u0000\u0010'*\u0012\u0012\u0004\u0012\u0002H'0(j\b\u0012\u0004\u0012\u0002H'`)2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H'\u0012\u0004\u0012\u00020 0+H\u0082\b¢\u0006\u0002\u0010-\u001a.\u0010.\u001a\u0004\u0018\u00010/*\u0012\u0012\u0004\u0012\u00020/0(j\b\u0012\u0004\u0012\u00020/`)2\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u0001H\u0002\u001a;\u00102\u001a\u00020/*\u0012\u0012\u0004\u0012\u00020/0(j\b\u0012\u0004\u0012\u00020/`)2\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00012\f\u00103\u001a\b\u0012\u0004\u0012\u00020/04H\u0082\b\u001a\u0014\u00105\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u00106\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010$*\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020\u0001H\u0002\u001a\u0014\u00108\u001a\u00020 *\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u00109\u001a\u00020 *\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010:\u001a\u00020 *\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001aD\u0010;\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020 2\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u0001H\u0002\u001a\u0014\u0010<\u001a\u00020 *\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010$*\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020\u0001H\u0002\u001a,\u0010A\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020/0(j\b\u0012\u0004\u0012\u00020/`)2\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u0001H\u0002\u001a\u0014\u0010B\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00010$*\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020\u0001H\u0002\u001a\u0014\u0010D\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010E\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010?\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00010$*\u00020\u001c2\b\b\u0002\u0010%\u001a\u00020\u0001H\u0002\u001a,\u0010G\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020/0(j\b\u0012\u0004\u0012\u00020/`)2\u0006\u0010H\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u0001H\u0002\u001a \u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010$*\u00020\u001c2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010KH\u0002\u001a\u0014\u0010L\u001a\u00020\u0001*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0001H\u0002\u001a\u0014\u0010M\u001a\u00020N*\u00020N2\u0006\u0010O\u001a\u00020\u0001H\u0002\u001a\u001c\u0010P\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020 H\u0002\u001a\u001c\u0010Q\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0001H\u0002\u001a\u001c\u0010S\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0001H\u0002\u001a\u001c\u0010T\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\u001a\u001c\u0010U\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020 H\u0002\u001a\u001c\u0010V\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\u001a\u001c\u0010W\u001a\u00020\u0017*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Aux_Mask", "", "Aux_Shift", "ContainsMark_Mask", "DataAnchor_Offset", "GroupInfo_Offset", "Group_Fields_Size", "Key_Offset", "LIVE_EDIT_INVALID_KEY", "Mark_Mask", "MinGroupGrowthSize", "MinSlotsGrowthSize", "NodeBit_Mask", "NodeCount_Mask", "ObjectKey_Mask", "ObjectKey_Shift", "ParentAnchor_Offset", "Size_Offset", "Slots_Shift", "parentAnchorPivot", "countOneBits", "value", "add", "", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntSet;", "key", "addAux", "", "address", "auxIndex", "containsAnyMark", "", "containsMark", "dataAnchor", "dataAnchors", "", "len", "fastIndexOf", "T", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "predicate", "Lkotlin/Function1;", "fastLastOrNull", "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "find", "Landroidx/compose/runtime/Anchor;", "index", "effectiveSize", "getOrAdd", "block", "Lkotlin/Function0;", "groupInfo", "groupSize", "groupSizes", "hasAux", "hasMark", "hasObjectKey", "initGroup", "isNode", "hasDataKey", "hasData", "parentAnchor", "keys", "locationOf", "nodeCount", "nodeCounts", "nodeIndex", "objectKeyIndex", "parentAnchors", "search", "location", "slice", "indices", "", "slotAnchor", "summarize", "", "size", "updateContainsMark", "updateDataAnchor", "anchor", "updateGroupKey", "updateGroupSize", "updateMark", "updateNodeCount", "updateParentAnchor", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SlotTableKt {
    private static final int Aux_Mask = 268435456;
    private static final int Aux_Shift = 28;
    private static final int ContainsMark_Mask = 67108864;
    private static final int DataAnchor_Offset = 4;
    private static final int GroupInfo_Offset = 1;
    private static final int Group_Fields_Size = 5;
    private static final int Key_Offset = 0;
    private static final int LIVE_EDIT_INVALID_KEY = -3;
    private static final int Mark_Mask = 134217728;
    private static final int MinGroupGrowthSize = 32;
    private static final int MinSlotsGrowthSize = 32;
    private static final int NodeBit_Mask = 1073741824;
    private static final int NodeCount_Mask = 67108863;
    private static final int ObjectKey_Mask = 536870912;
    private static final int ObjectKey_Shift = 29;
    private static final int ParentAnchor_Offset = 2;
    private static final int Size_Offset = 3;
    private static final int Slots_Shift = 28;
    private static final int parentAnchorPivot = -2;

    public static final /* synthetic */ void access$add(androidx.collection.MutableIntObjectMap r0, int r1, int r2) {
            add(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$addAux(int[] r0, int r1) {
            addAux(r0, r1)
            return
    }

    public static final /* synthetic */ int access$auxIndex(int[] r0, int r1) {
            int r0 = auxIndex(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$containsAnyMark(int[] r0, int r1) {
            boolean r0 = containsAnyMark(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$containsMark(int[] r0, int r1) {
            boolean r0 = containsMark(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$countOneBits(int r0) {
            int r0 = countOneBits(r0)
            return r0
    }

    public static final /* synthetic */ int access$dataAnchor(int[] r0, int r1) {
            int r0 = dataAnchor(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$dataAnchors(int[] r0, int r1) {
            java.util.List r0 = dataAnchors(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.Anchor access$find(java.util.ArrayList r0, int r1, int r2) {
            androidx.compose.runtime.Anchor r0 = find(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$groupInfo(int[] r0, int r1) {
            int r0 = groupInfo(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$groupSize(int[] r0, int r1) {
            int r0 = groupSize(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$groupSizes(int[] r0, int r1) {
            java.util.List r0 = groupSizes(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$hasAux(int[] r0, int r1) {
            boolean r0 = hasAux(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$hasMark(int[] r0, int r1) {
            boolean r0 = hasMark(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$hasObjectKey(int[] r0, int r1) {
            boolean r0 = hasObjectKey(r0, r1)
            return r0
    }

    public static final /* synthetic */ void access$initGroup(int[] r0, int r1, int r2, boolean r3, boolean r4, boolean r5, int r6, int r7) {
            initGroup(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ boolean access$isNode(int[] r0, int r1) {
            boolean r0 = isNode(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$key(int[] r0, int r1) {
            int r0 = key(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$keys(int[] r0, int r1) {
            java.util.List r0 = keys(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$locationOf(java.util.ArrayList r0, int r1, int r2) {
            int r0 = locationOf(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$nodeCount(int[] r0, int r1) {
            int r0 = nodeCount(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$nodeCounts(int[] r0, int r1) {
            java.util.List r0 = nodeCounts(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$nodeIndex(int[] r0, int r1) {
            int r0 = nodeIndex(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$objectKeyIndex(int[] r0, int r1) {
            int r0 = objectKeyIndex(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$parentAnchor(int[] r0, int r1) {
            int r0 = parentAnchor(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$parentAnchors(int[] r0, int r1) {
            java.util.List r0 = parentAnchors(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$search(java.util.ArrayList r0, int r1, int r2) {
            int r0 = search(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$slotAnchor(int[] r0, int r1) {
            int r0 = slotAnchor(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$summarize(java.lang.String r0, int r1) {
            java.lang.String r0 = summarize(r0, r1)
            return r0
    }

    public static final /* synthetic */ void access$updateContainsMark(int[] r0, int r1, boolean r2) {
            updateContainsMark(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateDataAnchor(int[] r0, int r1, int r2) {
            updateDataAnchor(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateGroupKey(int[] r0, int r1, int r2) {
            updateGroupKey(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateGroupSize(int[] r0, int r1, int r2) {
            updateGroupSize(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateMark(int[] r0, int r1, boolean r2) {
            updateMark(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateNodeCount(int[] r0, int r1, int r2) {
            updateNodeCount(r0, r1, r2)
            return
    }

    public static final /* synthetic */ void access$updateParentAnchor(int[] r0, int r1, int r2) {
            updateParentAnchor(r0, r1, r2)
            return
    }

    private static final void add(androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r4, int r5, int r6) {
            java.lang.Object r0 = r4.get(r5)
            androidx.collection.MutableIntSet r0 = (androidx.collection.MutableIntSet) r0
            if (r0 != 0) goto L13
            androidx.collection.MutableIntSet r0 = new androidx.collection.MutableIntSet
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.set(r5, r0)
        L13:
            r0.add(r6)
            return
    }

    private static final void addAux(int[] r2, int r3) {
            int r3 = r3 * 5
            int r3 = r3 + 1
            r0 = r2[r3]
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r0 = r0 | r1
            r2[r3] = r0
            return
    }

    private static final int auxIndex(int[] r1, int r2) {
            int r2 = r2 * 5
            int r0 = r1.length
            if (r2 < r0) goto L7
            int r1 = r1.length
            goto L16
        L7:
            int r0 = r2 + 4
            r0 = r1[r0]
            int r2 = r2 + 1
            r1 = r1[r2]
            int r1 = r1 >> 29
            int r1 = countOneBits(r1)
            int r1 = r1 + r0
        L16:
            return r1
    }

    private static final boolean containsAnyMark(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 201326592(0xc000000, float:9.8607613E-32)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final boolean containsMark(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final int countOneBits(int r2) {
            r0 = 2
            r1 = 1
            switch(r2) {
                case 0: goto L9;
                case 1: goto L7;
                case 2: goto L7;
                case 3: goto La;
                case 4: goto L7;
                case 5: goto La;
                case 6: goto La;
                default: goto L5;
            }
        L5:
            r0 = 3
            goto La
        L7:
            r0 = r1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    private static final int dataAnchor(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 4
            r0 = r0[r1]
            return r0
    }

    private static final java.util.List<java.lang.Integer> dataAnchors(int[] r1, int r2) {
            r0 = 4
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r0, r2)
            kotlin.ranges.IntProgression r2 = (kotlin.ranges.IntProgression) r2
            r0 = 5
            kotlin.ranges.IntProgression r2 = kotlin.ranges.RangesKt.step(r2, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r1 = slice(r1, r2)
            return r1
    }

    static /* synthetic */ java.util.List dataAnchors$default(int[] r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            int r1 = r0.length
        L5:
            java.util.List r0 = dataAnchors(r0, r1)
            return r0
    }

    private static final <T> int fastIndexOf(java.util.ArrayList<T> r3, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r4) {
            int r0 = r3.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L1b
            java.lang.Object r2 = r3.get(r1)
            java.lang.Object r2 = r4.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L18
            return r1
        L18:
            int r1 = r1 + 1
            goto L5
        L1b:
            r3 = -1
            return r3
    }

    private static final <T> T fastLastOrNull(java.util.ArrayList<T> r3, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r4) {
            int r0 = r3.size()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L1c
            java.lang.Object r1 = r3.get(r0)
            java.lang.Object r2 = r4.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L19
            return r1
        L19:
            int r0 = r0 + (-1)
            goto L6
        L1c:
            r3 = 0
            return r3
    }

    private static final androidx.compose.runtime.Anchor find(java.util.ArrayList<androidx.compose.runtime.Anchor> r0, int r1, int r2) {
            int r1 = search(r0, r1, r2)
            if (r1 < 0) goto Ld
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.runtime.Anchor r0 = (androidx.compose.runtime.Anchor) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    private static final androidx.compose.runtime.Anchor getOrAdd(java.util.ArrayList<androidx.compose.runtime.Anchor> r0, int r1, int r2, kotlin.jvm.functions.Function0<androidx.compose.runtime.Anchor> r3) {
            int r1 = access$search(r0, r1, r2)
            if (r1 >= 0) goto L13
            java.lang.Object r2 = r3.invoke()
            androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
            int r1 = r1 + 1
            int r1 = -r1
            r0.add(r1, r2)
            goto L1a
        L13:
            java.lang.Object r0 = r0.get(r1)
            r2 = r0
            androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
        L1a:
            return r2
    }

    private static final int groupInfo(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 1
            r0 = r0[r1]
            return r0
    }

    private static final int groupSize(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 3
            r0 = r0[r1]
            return r0
    }

    private static final java.util.List<java.lang.Integer> groupSizes(int[] r1, int r2) {
            r0 = 3
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r0, r2)
            kotlin.ranges.IntProgression r2 = (kotlin.ranges.IntProgression) r2
            r0 = 5
            kotlin.ranges.IntProgression r2 = kotlin.ranges.RangesKt.step(r2, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r1 = slice(r1, r2)
            return r1
    }

    static /* synthetic */ java.util.List groupSizes$default(int[] r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            int r1 = r0.length
        L5:
            java.util.List r0 = groupSizes(r0, r1)
            return r0
    }

    private static final boolean hasAux(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final boolean hasMark(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final boolean hasObjectKey(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final void initGroup(int[] r1, int r2, int r3, boolean r4, boolean r5, boolean r6, int r7, int r8) {
            r0 = 0
            if (r4 == 0) goto L6
            r4 = 1073741824(0x40000000, float:2.0)
            goto L7
        L6:
            r4 = r0
        L7:
            if (r5 == 0) goto Lc
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld
        Lc:
            r5 = r0
        Ld:
            if (r6 == 0) goto L12
            r6 = 268435456(0x10000000, float:2.524355E-29)
            goto L13
        L12:
            r6 = r0
        L13:
            int r2 = r2 * 5
            r1[r2] = r3
            int r3 = r2 + 1
            r4 = r4 | r5
            r4 = r4 | r6
            r1[r3] = r4
            int r3 = r2 + 2
            r1[r3] = r7
            int r3 = r2 + 3
            r1[r3] = r0
            int r2 = r2 + 4
            r1[r2] = r8
            return
    }

    private static final boolean isNode(int[] r1, int r2) {
            int r2 = r2 * 5
            r0 = 1
            int r2 = r2 + r0
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    private static final int key(int[] r0, int r1) {
            int r1 = r1 * 5
            r0 = r0[r1]
            return r0
    }

    private static final java.util.List<java.lang.Integer> keys(int[] r1, int r2) {
            r0 = 0
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r0, r2)
            kotlin.ranges.IntProgression r2 = (kotlin.ranges.IntProgression) r2
            r0 = 5
            kotlin.ranges.IntProgression r2 = kotlin.ranges.RangesKt.step(r2, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r1 = slice(r1, r2)
            return r1
    }

    static /* synthetic */ java.util.List keys$default(int[] r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            int r1 = r0.length
        L5:
            java.util.List r0 = keys(r0, r1)
            return r0
    }

    private static final int locationOf(java.util.ArrayList<androidx.compose.runtime.Anchor> r0, int r1, int r2) {
            int r0 = search(r0, r1, r2)
            if (r0 < 0) goto L7
            goto La
        L7:
            int r0 = r0 + 1
            int r0 = -r0
        La:
            return r0
    }

    private static final int nodeCount(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 1
            r0 = r0[r1]
            r1 = 67108863(0x3ffffff, float:1.5046327E-36)
            r0 = r0 & r1
            return r0
    }

    private static final java.util.List<java.lang.Integer> nodeCounts(int[] r5, int r6) {
            r0 = 1
            kotlin.ranges.IntRange r6 = kotlin.ranges.RangesKt.until(r0, r6)
            kotlin.ranges.IntProgression r6 = (kotlin.ranges.IntProgression) r6
            r0 = 5
            kotlin.ranges.IntProgression r6 = kotlin.ranges.RangesKt.step(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.List r5 = slice(r5, r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r5.size()
            r6.<init>(r0)
            int r0 = r5.size()
            r1 = 0
        L20:
            if (r1 >= r0) goto L3d
            java.lang.Object r2 = r5.get(r1)
            r3 = r6
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r4 = 67108863(0x3ffffff, float:1.5046327E-36)
            r2 = r2 & r4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.add(r2)
            int r1 = r1 + 1
            goto L20
        L3d:
            java.util.List r6 = (java.util.List) r6
            return r6
    }

    static /* synthetic */ java.util.List nodeCounts$default(int[] r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            int r1 = r0.length
        L5:
            java.util.List r0 = nodeCounts(r0, r1)
            return r0
    }

    private static final int nodeIndex(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 4
            r0 = r0[r1]
            return r0
    }

    private static final int objectKeyIndex(int[] r1, int r2) {
            int r2 = r2 * 5
            int r0 = r2 + 4
            r0 = r1[r0]
            int r2 = r2 + 1
            r1 = r1[r2]
            int r1 = r1 >> 30
            int r1 = countOneBits(r1)
            int r0 = r0 + r1
            return r0
    }

    private static final int parentAnchor(int[] r0, int r1) {
            int r1 = r1 * 5
            int r1 = r1 + 2
            r0 = r0[r1]
            return r0
    }

    private static final java.util.List<java.lang.Integer> parentAnchors(int[] r1, int r2) {
            r0 = 2
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r0, r2)
            kotlin.ranges.IntProgression r2 = (kotlin.ranges.IntProgression) r2
            r0 = 5
            kotlin.ranges.IntProgression r2 = kotlin.ranges.RangesKt.step(r2, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r1 = slice(r1, r2)
            return r1
    }

    static /* synthetic */ java.util.List parentAnchors$default(int[] r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            int r1 = r0.length
        L5:
            java.util.List r0 = parentAnchors(r0, r1)
            return r0
    }

    private static final int search(java.util.ArrayList<androidx.compose.runtime.Anchor> r4, int r5, int r6) {
            int r0 = r4.size()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 > r0) goto L29
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            java.lang.Object r3 = r4.get(r2)
            androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
            int r3 = r3.getLocation$runtime_release()
            if (r3 >= 0) goto L1a
            int r3 = r3 + r6
        L1a:
            int r3 = kotlin.jvm.internal.Intrinsics.compare(r3, r5)
            if (r3 >= 0) goto L23
            int r1 = r2 + 1
            goto L7
        L23:
            if (r3 <= 0) goto L28
            int r0 = r2 + (-1)
            goto L7
        L28:
            return r2
        L29:
            int r1 = r1 + 1
            int r4 = -r1
            return r4
    }

    private static final java.util.List<java.lang.Integer> slice(int[] r2, java.lang.Iterable<java.lang.Integer> r3) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r2[r1]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto Lb
        L25:
            return r0
    }

    private static final int slotAnchor(int[] r1, int r2) {
            int r2 = r2 * 5
            int r0 = r2 + 4
            r0 = r1[r0]
            int r2 = r2 + 1
            r1 = r1[r2]
            int r1 = r1 >> 28
            int r1 = countOneBits(r1)
            int r0 = r0 + r1
            return r0
    }

    private static final java.lang.String summarize(java.lang.String r12, int r13) {
            r4 = 4
            r5 = 0
            java.lang.String r1 = "androidx."
            java.lang.String r2 = "a."
            r3 = 0
            r0 = r12
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            r10 = 4
            r11 = 0
            java.lang.String r7 = "compose."
            java.lang.String r8 = "c."
            r9 = 0
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "runtime."
            java.lang.String r2 = "r."
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            java.lang.String r7 = "internal."
            java.lang.String r8 = "ι."
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "ui."
            java.lang.String r2 = "u."
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            java.lang.String r7 = "Modifier"
            java.lang.String r8 = "μ"
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "material."
            java.lang.String r2 = "m."
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            java.lang.String r7 = "Function"
            java.lang.String r8 = "λ"
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            java.lang.String r1 = "OpaqueKey"
            java.lang.String r2 = "κ"
            java.lang.String r6 = kotlin.text.StringsKt.replace$default(r0, r1, r2, r3, r4, r5)
            java.lang.String r7 = "MutableState"
            java.lang.String r8 = "σ"
            java.lang.String r12 = kotlin.text.StringsKt.replace$default(r6, r7, r8, r9, r10, r11)
            int r0 = r12.length()
            int r13 = java.lang.Math.min(r13, r0)
            r0 = 0
            java.lang.String r12 = r12.substring(r0, r13)
            java.lang.String r13 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r13)
            return r12
    }

    private static final void updateContainsMark(int[] r1, int r2, boolean r3) {
            int r2 = r2 * 5
            int r2 = r2 + 1
            if (r3 == 0) goto Le
            r3 = r1[r2]
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r3 = r3 | r0
            r1[r2] = r3
            goto L16
        Le:
            r3 = r1[r2]
            r0 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
            r3 = r3 & r0
            r1[r2] = r3
        L16:
            return
    }

    private static final void updateDataAnchor(int[] r0, int r1, int r2) {
            int r1 = r1 * 5
            int r1 = r1 + 4
            r0[r1] = r2
            return
    }

    private static final void updateGroupKey(int[] r0, int r1, int r2) {
            int r1 = r1 * 5
            r0[r1] = r2
            return
    }

    private static final void updateGroupSize(int[] r1, int r2, int r3) {
            if (r3 < 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r0)
            int r2 = r2 * 5
            int r2 = r2 + 3
            r1[r2] = r3
            return
    }

    private static final void updateMark(int[] r1, int r2, boolean r3) {
            int r2 = r2 * 5
            int r2 = r2 + 1
            if (r3 == 0) goto Le
            r3 = r1[r2]
            r0 = 134217728(0x8000000, float:3.85186E-34)
            r3 = r3 | r0
            r1[r2] = r3
            goto L16
        Le:
            r3 = r1[r2]
            r0 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
            r3 = r3 & r0
            r1[r2] = r3
        L16:
            return
    }

    private static final void updateNodeCount(int[] r2, int r3, int r4) {
            r0 = 1
            if (r4 < 0) goto La
            r1 = 67108863(0x3ffffff, float:1.5046327E-36)
            if (r4 >= r1) goto La
            r1 = r0
            goto Lb
        La:
            r1 = 0
        Lb:
            androidx.compose.runtime.ComposerKt.runtimeCheck(r1)
            int r3 = r3 * 5
            int r3 = r3 + r0
            r0 = r2[r3]
            r1 = -67108864(0xfffffffffc000000, float:-2.658456E36)
            r0 = r0 & r1
            r4 = r4 | r0
            r2[r3] = r4
            return
    }

    private static final void updateParentAnchor(int[] r0, int r1, int r2) {
            int r1 = r1 * 5
            int r1 = r1 + 2
            r0[r1] = r2
            return
    }
}
