package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u001cJ\u000e\u0010<\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u0007J=\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u0001`/H\u0000¢\u0006\u0002\bAJ\u008f\u0001\u0010=\u001a\u00020>2\u0006\u00108\u001a\u00020B2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$2\u0006\u0010*\u001a\u00020\u001c2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u0001`/2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0000¢\u0006\u0004\bA\u0010CJ\u0006\u0010D\u001a\u00020>J\u0006\u0010E\u001a\u00020>J\u0006\u0010F\u001a\u00020!J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001c0HH\u0002J\u0012\u0010I\u001a\u0004\u0018\u00010\u00032\u0006\u0010J\u001a\u00020%H\u0016J\u0012\u0010K\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020\u001cH\u0002J\u0016\u0010N\u001a\u00020!2\u0006\u0010O\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u0007J\u000e\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001c0HH\u0002J\u001d\u0010Q\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010H2\u0006\u0010R\u001a\u00020\u001cH\u0000¢\u0006\u0002\bSJ\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030UH\u0096\u0002J\u000e\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001c0HH\u0002J\u000e\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001c0HH\u0002J\u0006\u0010X\u001a\u00020@J\u0006\u0010Y\u001a\u00020BJ\u000e\u0010Z\u001a\u00020!2\u0006\u0010:\u001a\u00020\u0007J\u000e\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0HH\u0002J7\u0010\\\u001a\u0002H]\"\u0004\b\u0000\u0010]2!\u0010^\u001a\u001d\u0012\u0013\u0012\u00110@¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b(?\u0012\u0004\u0012\u0002H]0_H\u0086\b¢\u0006\u0002\u0010bJ\u0087\u0001\u0010c\u001a\u00020>2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$2\u0006\u0010*\u001a\u00020\u001c2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u0001`/2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0000¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u0004\u0018\u00010%2\u0006\u0010M\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u001cH\u0000¢\u0006\u0002\bhJ\u001d\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0H2\u0006\u0010M\u001a\u00020\u001cH\u0000¢\u0006\u0002\bjJ\u0010\u0010k\u001a\u0004\u0018\u00010.2\u0006\u0010M\u001a\u00020\u001cJ\u0006\u0010l\u001a\u00020mJ\u0012\u0010n\u001a\u0004\u0018\u00010\u00072\u0006\u0010;\u001a\u00020\u001cH\u0002J\u0006\u0010o\u001a\u00020>J7\u0010p\u001a\u0002H]\"\u0004\b\u0000\u0010]2!\u0010^\u001a\u001d\u0012\u0013\u0012\u00110B¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b(8\u0012\u0004\u0012\u0002H]0_H\u0086\b¢\u0006\u0002\u0010bJ \u0010q\u001a\u00020\u001c*\u00060rj\u0002`s2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010t\u001a\u00020\u001cH\u0002R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0$@BX\u0086\u000e¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u001e\u0010*\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR:\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u00010-j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020.\u0018\u0001`/X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u00107R\u001e\u00108\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020!@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"¨\u0006u"}, d2 = {"Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/tooling/CompositionData;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "()V", "anchors", "Ljava/util/ArrayList;", "Landroidx/compose/runtime/Anchor;", "Lkotlin/collections/ArrayList;", "getAnchors$runtime_release", "()Ljava/util/ArrayList;", "setAnchors$runtime_release", "(Ljava/util/ArrayList;)V", "calledByMap", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/collection/MutableIntSet;", "getCalledByMap$runtime_release", "()Landroidx/collection/MutableIntObjectMap;", "setCalledByMap$runtime_release", "(Landroidx/collection/MutableIntObjectMap;)V", "compositionGroups", "getCompositionGroups", "()Ljava/lang/Iterable;", "<set-?>", "", "groups", "getGroups", "()[I", "", "groupsSize", "getGroupsSize", "()I", "isEmpty", "", "()Z", "readers", "", "", "slots", "getSlots", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "slotsSize", "getSlotsSize", "sourceInformationMap", "Ljava/util/HashMap;", "Landroidx/compose/runtime/GroupSourceInformation;", "Lkotlin/collections/HashMap;", "getSourceInformationMap$runtime_release", "()Ljava/util/HashMap;", "setSourceInformationMap$runtime_release", "(Ljava/util/HashMap;)V", "version", "getVersion$runtime_release", "setVersion$runtime_release", "(I)V", "writer", "getWriter$runtime_release", "anchor", "index", "anchorIndex", "close", "", "reader", "Landroidx/compose/runtime/SlotReader;", "close$runtime_release", "Landroidx/compose/runtime/SlotWriter;", "(Landroidx/compose/runtime/SlotWriter;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/MutableIntObjectMap;)V", "collectCalledByInformation", "collectSourceInformation", "containsMark", "dataIndexes", "", "find", "identityToFind", "findEffectiveRecomposeScope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "group", "groupContainsAnchor", "groupIndex", "groupSizes", "invalidateGroupsWithKey", "target", "invalidateGroupsWithKey$runtime_release", "iterator", "", "keys", "nodes", "openReader", "openWriter", "ownsAnchor", "parentIndexes", "read", "T", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "setTo", "setTo$runtime_release", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/MutableIntObjectMap;)V", "slot", "slotIndex", "slot$runtime_release", "slotsOf", "slotsOf$runtime_release", "sourceInformationOf", "toDebugString", "", "tryAnchor", "verifyWellFormed", "write", "emitGroup", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "level", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SlotTable implements androidx.compose.runtime.tooling.CompositionData, java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private java.util.ArrayList<androidx.compose.runtime.Anchor> anchors;
    private androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> calledByMap;
    private int[] groups;
    private int groupsSize;
    private int readers;
    private java.lang.Object[] slots;
    private int slotsSize;
    private java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> sourceInformationMap;
    private int version;
    private boolean writer;

    static {
            return
    }

    public SlotTable() {
            r2 = this;
            r2.<init>()
            r0 = 0
            int[] r1 = new int[r0]
            r2.groups = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.slots = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.anchors = r0
            return
    }

    private final java.util.List<java.lang.Integer> dataIndexes() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.groupsSize
            int r1 = r1 * 5
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchors(r0, r1)
            return r0
    }

    private final int emitGroup(java.lang.StringBuilder r10, int r11, int r12) {
            r9 = this;
            r0 = 0
            r1 = r0
        L2:
            if (r1 >= r12) goto Lc
            r2 = 32
            r10.append(r2)
            int r1 = r1 + 1
            goto L2
        Lc:
            java.lang.String r1 = "Group("
            r10.append(r1)
            r10.append(r11)
            java.lang.String r1 = ")"
            r10.append(r1)
            androidx.compose.runtime.GroupSourceInformation r1 = r9.sourceInformationOf(r11)
            if (r1 == 0) goto L65
            java.lang.String r1 = r1.getSourceInformation()
            if (r1 == 0) goto L65
            java.lang.String r2 = "C("
            r3 = 2
            r4 = 0
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r1, r2, r0, r3, r4)
            if (r2 != 0) goto L37
            java.lang.String r2 = "CC("
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r2, r0, r3, r4)
            if (r0 == 0) goto L65
        L37:
            r0 = r1
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r6 = 6
            r7 = 0
            java.lang.String r3 = "("
            r4 = 0
            r5 = 0
            r2 = r0
            int r2 = kotlin.text.StringsKt.indexOf$default(r2, r3, r4, r5, r6, r7)
            int r8 = r2 + 1
            r3 = 41
            r2 = r0
            int r0 = kotlin.text.StringsKt.indexOf$default(r2, r3, r4, r5, r6, r7)
            java.lang.String r2 = " "
            r10.append(r2)
            java.lang.String r0 = r1.substring(r8, r0)
            java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r10.append(r0)
            java.lang.String r0 = "()"
            r10.append(r0)
        L65:
            java.lang.String r0 = " key="
            r10.append(r0)
            int[] r0 = r9.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$key(r0, r11)
            r10.append(r0)
            int[] r0 = r9.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$groupSize(r0, r11)
            java.lang.String r1 = ", nodes="
            r10.append(r1)
            int[] r1 = r9.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r1, r11)
            r10.append(r1)
            java.lang.String r1 = ", size="
            r10.append(r1)
            r10.append(r0)
            int[] r1 = r9.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$hasMark(r1, r11)
            if (r1 == 0) goto L9c
            java.lang.String r1 = ", mark"
            r10.append(r1)
        L9c:
            int[] r1 = r9.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$containsMark(r1, r11)
            if (r1 == 0) goto La9
            java.lang.String r1 = ", contains mark"
            r10.append(r1)
        La9:
            int r1 = emitGroup$dataIndex(r9, r11)
            int r2 = r11 + 1
            int r3 = emitGroup$dataIndex(r9, r2)
            r4 = 10
            if (r1 < 0) goto L178
            if (r1 > r3) goto L178
            int r5 = r9.slotsSize
            if (r3 > r5) goto L178
            int[] r1 = r9.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r1, r11)
            if (r1 == 0) goto Le9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = " objectKey="
            r1.<init>(r5)
            java.lang.Object[] r5 = r9.slots
            int[] r6 = r9.groups
            int r6 = androidx.compose.runtime.SlotTableKt.access$objectKeyIndex(r6, r11)
            r5 = r5[r6]
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r5 = androidx.compose.runtime.SlotTableKt.access$summarize(r5, r4)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r10.append(r1)
        Le9:
            int[] r1 = r9.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$isNode(r1, r11)
            if (r1 == 0) goto L115
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = " node="
            r1.<init>(r5)
            java.lang.Object[] r5 = r9.slots
            int[] r6 = r9.groups
            int r6 = androidx.compose.runtime.SlotTableKt.access$nodeIndex(r6, r11)
            r5 = r5[r6]
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r5 = androidx.compose.runtime.SlotTableKt.access$summarize(r5, r4)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r10.append(r1)
        L115:
            int[] r1 = r9.groups
            boolean r1 = androidx.compose.runtime.SlotTableKt.access$hasAux(r1, r11)
            if (r1 == 0) goto L141
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = " aux="
            r1.<init>(r5)
            java.lang.Object[] r5 = r9.slots
            int[] r6 = r9.groups
            int r6 = androidx.compose.runtime.SlotTableKt.access$auxIndex(r6, r11)
            r5 = r5[r6]
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r5 = androidx.compose.runtime.SlotTableKt.access$summarize(r5, r4)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r10.append(r1)
        L141:
            int[] r1 = r9.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r1, r11)
            if (r1 >= r3) goto L19a
            java.lang.String r5 = ", slots=["
            r10.append(r5)
            r10.append(r1)
            java.lang.String r5 = ": "
            r10.append(r5)
            r5 = r1
        L157:
            if (r5 >= r3) goto L172
            if (r5 == r1) goto L160
            java.lang.String r6 = ", "
            r10.append(r6)
        L160:
            java.lang.Object[] r6 = r9.slots
            r6 = r6[r5]
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = androidx.compose.runtime.SlotTableKt.access$summarize(r6, r4)
            r10.append(r6)
            int r5 = r5 + 1
            goto L157
        L172:
            java.lang.String r1 = "]"
            r10.append(r1)
            goto L19a
        L178:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = ", *invalid data offsets "
            r5.<init>(r6)
            java.lang.StringBuilder r1 = r5.append(r1)
            r5 = 45
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.StringBuilder r1 = r1.append(r3)
            r3 = 42
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            r10.append(r1)
        L19a:
            r10.append(r4)
            int r11 = r11 + r0
        L19e:
            if (r2 >= r11) goto L1a8
            int r1 = r12 + 1
            int r1 = r9.emitGroup(r10, r2, r1)
            int r2 = r2 + r1
            goto L19e
        L1a8:
            return r0
    }

    private static final int emitGroup$dataIndex(androidx.compose.runtime.SlotTable r1, int r2) {
            int r0 = r1.groupsSize
            if (r2 < r0) goto L7
            int r1 = r1.slotsSize
            goto Ld
        L7:
            int[] r1 = r1.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r2)
        Ld:
            return r1
    }

    private final androidx.compose.runtime.RecomposeScopeImpl findEffectiveRecomposeScope(int r5) {
            r4 = this;
            r0 = r5
        L1:
            if (r0 <= 0) goto L31
            androidx.compose.runtime.DataIterator r1 = new androidx.compose.runtime.DataIterator
            r1.<init>(r4, r0)
            java.util.Iterator r1 = r1.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()
            boolean r3 = r2 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r3 == 0) goto Lc
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            boolean r3 = r2.getUsed()
            if (r3 == 0) goto L25
            if (r0 == r5) goto L25
            return r2
        L25:
            r3 = 1
            r2.setForcedRecompose(r3)
            goto Lc
        L2a:
            int[] r1 = r4.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r1, r0)
            goto L1
        L31:
            r5 = 0
            return r5
    }

    private final java.util.List<java.lang.Integer> groupSizes() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.groupsSize
            int r1 = r1 * 5
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.access$groupSizes(r0, r1)
            return r0
    }

    private static final void invalidateGroupsWithKey$lambda$20$scanGroup(androidx.compose.runtime.SlotReader r2, androidx.collection.MutableIntSet r3, java.util.List<androidx.compose.runtime.Anchor> r4, kotlin.jvm.internal.Ref.BooleanRef r5, androidx.compose.runtime.SlotTable r6, java.util.List<androidx.compose.runtime.RecomposeScopeImpl> r7) {
            int r0 = r2.getGroupKey()
            boolean r1 = r3.contains(r0)
            if (r1 == 0) goto L4f
            r3 = -3
            r1 = 0
            if (r0 == r3) goto L17
            r3 = 1
            r0 = 0
            androidx.compose.runtime.Anchor r3 = androidx.compose.runtime.SlotReader.anchor$default(r2, r1, r3, r0)
            r4.add(r3)
        L17:
            boolean r3 = r5.element
            if (r3 == 0) goto L4b
            int r3 = r2.getCurrentGroup()
            androidx.compose.runtime.RecomposeScopeImpl r3 = r6.findEffectiveRecomposeScope(r3)
            if (r3 == 0) goto L46
            r7.add(r3)
            androidx.compose.runtime.Anchor r3 = r3.getAnchor()
            if (r3 == 0) goto L4b
            int r3 = r3.getLocation$runtime_release()
            int r4 = r2.getCurrentGroup()
            if (r3 != r4) goto L4b
            int r3 = r2.getParent()
            androidx.compose.runtime.RecomposeScopeImpl r3 = r6.findEffectiveRecomposeScope(r3)
            if (r3 == 0) goto L4b
            r7.add(r3)
            goto L4b
        L46:
            r5.element = r1
            r7.clear()
        L4b:
            r2.skipGroup()
            return
        L4f:
            r2.startGroup()
        L52:
            boolean r0 = r2.isGroupEnd()
            if (r0 != 0) goto L5c
            invalidateGroupsWithKey$lambda$20$scanGroup(r2, r3, r4, r5, r6, r7)
            goto L52
        L5c:
            r2.endGroup()
            return
    }

    private final java.util.List<java.lang.Integer> keys() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.groupsSize
            int r1 = r1 * 5
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.access$keys(r0, r1)
            return r0
    }

    private final java.util.List<java.lang.Integer> nodes() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.groupsSize
            int r1 = r1 * 5
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.access$nodeCounts(r0, r1)
            return r0
    }

    private final java.util.List<java.lang.Integer> parentIndexes() {
            r2 = this;
            int[] r0 = r2.groups
            int r1 = r2.groupsSize
            int r1 = r1 * 5
            java.util.List r0 = androidx.compose.runtime.SlotTableKt.access$parentAnchors(r0, r1)
            return r0
    }

    private final androidx.compose.runtime.Anchor tryAnchor(int r3) {
            r2 = this;
            boolean r0 = r2.writer
            if (r0 == 0) goto La
            java.lang.String r0 = "use active SlotWriter to crate an anchor for location instead"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        La:
            if (r3 < 0) goto L17
            int r0 = r2.groupsSize
            if (r3 >= r0) goto L17
            java.util.ArrayList<androidx.compose.runtime.Anchor> r1 = r2.anchors
            androidx.compose.runtime.Anchor r3 = androidx.compose.runtime.SlotTableKt.access$find(r1, r3, r0)
            goto L18
        L17:
            r3 = 0
        L18:
            return r3
    }

    private static final int verifyWellFormed$validateGroup(kotlin.jvm.internal.Ref.IntRef r10, androidx.compose.runtime.SlotTable r11, int r12, int r13) {
            int r0 = r10.element
            int r1 = r0 + 1
            r10.element = r1
            int[] r2 = r11.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$parentAnchor(r2, r0)
            r3 = 0
            r4 = 1
            if (r2 != r12) goto L12
            r5 = r4
            goto L13
        L12:
            r5 = r3
        L13:
            if (r5 != 0) goto L3b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Invalid parent index detected at "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r6 = ", expected parent index to be "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r12)
            java.lang.String r6 = " found "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r2 = r5.append(r2)
            java.lang.String r2 = r2.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r2)
        L3b:
            int[] r2 = r11.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r2, r0)
            int r2 = r2 + r0
            int r5 = r11.groupsSize
            if (r2 > r5) goto L48
            r5 = r4
            goto L49
        L48:
            r5 = r3
        L49:
            if (r5 != 0) goto L5d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "A group extends past the end of the table at "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        L5d:
            if (r2 > r13) goto L61
            r13 = r4
            goto L62
        L61:
            r13 = r3
        L62:
            if (r13 != 0) goto L76
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r5 = "A group extends past its parent group at "
            r13.<init>(r5)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        L76:
            int[] r13 = r11.groups
            int r13 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r13, r0)
            int r5 = r11.groupsSize
            int r5 = r5 - r4
            if (r0 < r5) goto L84
            int r1 = r11.slotsSize
            goto L8a
        L84:
            int[] r5 = r11.groups
            int r1 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r5, r1)
        L8a:
            java.lang.Object[] r5 = r11.slots
            int r5 = r5.length
            if (r1 > r5) goto L91
            r5 = r4
            goto L92
        L91:
            r5 = r3
        L92:
            if (r5 != 0) goto Lac
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Slots for "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r6 = " extend past the end of the slot table"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        Lac:
            if (r13 > r1) goto Lb0
            r5 = r4
            goto Lb1
        Lb0:
            r5 = r3
        Lb1:
            if (r5 != 0) goto Lc5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Invalid data anchor at "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        Lc5:
            int[] r5 = r11.groups
            int r5 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r5, r0)
            if (r5 > r1) goto Lcf
            r5 = r4
            goto Ld0
        Lcf:
            r5 = r3
        Ld0:
            if (r5 != 0) goto Le4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Slots start out of range at "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        Le4:
            int[] r5 = r11.groups
            boolean r5 = androidx.compose.runtime.SlotTableKt.access$isNode(r5, r0)
            int[] r6 = r11.groups
            boolean r6 = androidx.compose.runtime.SlotTableKt.access$hasObjectKey(r6, r0)
            int r5 = r5 + r6
            int[] r6 = r11.groups
            boolean r6 = androidx.compose.runtime.SlotTableKt.access$hasAux(r6, r0)
            int r5 = r5 + r6
            int r1 = r1 - r13
            if (r1 < r5) goto Lfd
            r13 = r4
            goto Lfe
        Lfd:
            r13 = r3
        Lfe:
            if (r13 != 0) goto L112
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "Not enough slots added for group "
            r13.<init>(r1)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r13)
        L112:
            int[] r13 = r11.groups
            boolean r13 = androidx.compose.runtime.SlotTableKt.access$isNode(r13, r0)
            if (r13 == 0) goto L129
            java.lang.Object[] r1 = r11.slots
            int[] r5 = r11.groups
            int r5 = androidx.compose.runtime.SlotTableKt.access$nodeIndex(r5, r0)
            r1 = r1[r5]
            if (r1 == 0) goto L127
            goto L129
        L127:
            r1 = r3
            goto L12a
        L129:
            r1 = r4
        L12a:
            if (r1 != 0) goto L13e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "No node recorded for a node group at "
            r1.<init>(r5)
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r1 = r1.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r1)
        L13e:
            r1 = r3
        L13f:
            int r5 = r10.element
            if (r5 >= r2) goto L149
            int r5 = verifyWellFormed$validateGroup(r10, r11, r0, r2)
            int r1 = r1 + r5
            goto L13f
        L149:
            int[] r2 = r11.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$nodeCount(r2, r0)
            int[] r5 = r11.groups
            int r5 = androidx.compose.runtime.SlotTableKt.access$groupSize(r5, r0)
            if (r2 != r1) goto L159
            r6 = r4
            goto L15a
        L159:
            r6 = r3
        L15a:
            java.lang.String r7 = ", received "
            java.lang.String r8 = ", expected "
            if (r6 != 0) goto L182
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r9 = "Incorrect node count detected at "
            r6.<init>(r9)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r2 = r2.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r2)
        L182:
            int r10 = r10.element
            int r10 = r10 - r0
            if (r5 != r10) goto L189
            r2 = r4
            goto L18a
        L189:
            r2 = r3
        L18a:
            if (r2 != 0) goto L1ae
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "Incorrect slot count detected at "
            r2.<init>(r6)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.StringBuilder r10 = r2.append(r10)
            java.lang.String r10 = r10.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r10)
        L1ae:
            int[] r10 = r11.groups
            boolean r10 = androidx.compose.runtime.SlotTableKt.access$containsAnyMark(r10, r0)
            if (r10 == 0) goto L1e5
            if (r0 <= 0) goto L1c0
            int[] r10 = r11.groups
            boolean r10 = androidx.compose.runtime.SlotTableKt.access$containsMark(r10, r12)
            if (r10 == 0) goto L1c1
        L1c0:
            r3 = r4
        L1c1:
            if (r3 != 0) goto L1e5
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Expected group "
            r10.<init>(r11)
            java.lang.StringBuilder r10 = r10.append(r12)
            java.lang.String r11 = " to record it contains a mark because "
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.StringBuilder r10 = r10.append(r0)
            java.lang.String r11 = " does"
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.String r10 = r10.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r10)
        L1e5:
            if (r13 == 0) goto L1e8
            goto L1e9
        L1e8:
            r4 = r1
        L1e9:
            return r4
    }

    private static final void verifyWellFormed$verifySourceGroup(androidx.compose.runtime.SlotTable r4, androidx.compose.runtime.GroupSourceInformation r5) {
            java.util.ArrayList r5 = r5.getGroups()
            if (r5 == 0) goto L3c
            java.util.List r5 = (java.util.List) r5
            int r0 = r5.size()
            r1 = 0
        Ld:
            if (r1 >= r0) goto L3c
            java.lang.Object r2 = r5.get(r1)
            boolean r3 = r2 instanceof androidx.compose.runtime.Anchor
            if (r3 == 0) goto L30
            androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
            boolean r3 = r2.getValid()
            if (r3 != 0) goto L24
            java.lang.String r3 = "Source map contains invalid anchor"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r3)
        L24:
            boolean r2 = r4.ownsAnchor(r2)
            if (r2 != 0) goto L39
            java.lang.String r2 = "Source map anchor is not owned by the slot table"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r2)
            goto L39
        L30:
            boolean r3 = r2 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r3 == 0) goto L39
            androidx.compose.runtime.GroupSourceInformation r2 = (androidx.compose.runtime.GroupSourceInformation) r2
            verifyWellFormed$verifySourceGroup(r4, r2)
        L39:
            int r1 = r1 + 1
            goto Ld
        L3c:
            return
    }

    public final androidx.compose.runtime.Anchor anchor(int r5) {
            r4 = this;
            boolean r0 = r4.writer
            if (r0 == 0) goto La
            java.lang.String r0 = "use active SlotWriter to create an anchor location instead"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        La:
            r0 = 1
            r1 = 0
            if (r5 < 0) goto L13
            int r2 = r4.groupsSize
            if (r5 >= r2) goto L13
            r1 = r0
        L13:
            if (r1 != 0) goto L1a
            java.lang.String r1 = "Parameter index is out of range"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r1)
        L1a:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r1 = r4.anchors
            int r2 = r4.groupsSize
            int r2 = androidx.compose.runtime.SlotTableKt.access$search(r1, r5, r2)
            if (r2 >= 0) goto L2f
            androidx.compose.runtime.Anchor r3 = new androidx.compose.runtime.Anchor
            r3.<init>(r5)
            int r2 = r2 + r0
            int r5 = -r2
            r1.add(r5, r3)
            goto L36
        L2f:
            java.lang.Object r5 = r1.get(r2)
            r3 = r5
            androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3
        L36:
            return r3
    }

    public final int anchorIndex(androidx.compose.runtime.Anchor r2) {
            r1 = this;
            boolean r0 = r1.writer
            if (r0 == 0) goto L9
            java.lang.String r0 = "Use active SlotWriter to determine anchor location instead"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L9:
            boolean r0 = r2.getValid()
            if (r0 != 0) goto L14
            java.lang.String r0 = "Anchor refers to a group that was removed"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L14:
            int r2 = r2.getLocation$runtime_release()
            return r2
    }

    public final void close$runtime_release(androidx.compose.runtime.SlotReader r1, java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r2) {
            r0 = this;
            androidx.compose.runtime.SlotTable r1 = r1.getTable$runtime_release()
            if (r1 != r0) goto Lc
            int r1 = r0.readers
            if (r1 <= 0) goto Lc
            r1 = 1
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 != 0) goto L14
            java.lang.String r1 = "Unexpected reader close()"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r1)
        L14:
            int r1 = r0.readers
            int r1 = r1 + (-1)
            r0.readers = r1
            if (r2 == 0) goto L30
            monitor-enter(r0)
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r1 = r0.sourceInformationMap     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L27
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L2d
            r1.putAll(r2)     // Catch: java.lang.Throwable -> L2d
            goto L29
        L27:
            r0.sourceInformationMap = r2     // Catch: java.lang.Throwable -> L2d
        L29:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)
            goto L30
        L2d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L30:
            return
    }

    public final void close$runtime_release(androidx.compose.runtime.SlotWriter r10, int[] r11, int r12, java.lang.Object[] r13, int r14, java.util.ArrayList<androidx.compose.runtime.Anchor> r15, java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r16, androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r17) {
            r9 = this;
            r8 = r9
            androidx.compose.runtime.SlotTable r0 = r10.getTable$runtime_release()
            r1 = 0
            if (r0 != r8) goto Le
            boolean r0 = r8.writer
            if (r0 == 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 != 0) goto L16
            java.lang.String r0 = "Unexpected writer close()"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r0)
        L16:
            r8.writer = r1
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r0.setTo$runtime_release(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final void collectCalledByInformation() {
            r4 = this;
            androidx.collection.MutableIntObjectMap r0 = new androidx.collection.MutableIntObjectMap
            r1 = 1
            r2 = 0
            r3 = 0
            r0.<init>(r3, r1, r2)
            r4.calledByMap = r0
            return
    }

    public final void collectSourceInformation() {
            r1 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.sourceInformationMap = r0
            return
    }

    public final boolean containsMark() {
            r2 = this;
            int r0 = r2.groupsSize
            r1 = 0
            if (r0 <= 0) goto Le
            int[] r0 = r2.groups
            boolean r0 = androidx.compose.runtime.SlotTableKt.access$containsMark(r0, r1)
            if (r0 == 0) goto Le
            r1 = 1
        Le:
            return r1
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public androidx.compose.runtime.tooling.CompositionGroup find(java.lang.Object r8) {
            r7 = this;
            androidx.compose.runtime.SlotTableGroup r6 = new androidx.compose.runtime.SlotTableGroup
            r4 = 4
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.runtime.tooling.CompositionGroup r8 = r6.find(r8)
            return r8
    }

    public final java.util.ArrayList<androidx.compose.runtime.Anchor> getAnchors$runtime_release() {
            r1 = this;
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r1.anchors
            return r0
    }

    public final androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> getCalledByMap$runtime_release() {
            r1 = this;
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r0 = r1.calledByMap
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup> getCompositionGroups() {
            r1 = this;
            r0 = r1
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            return r0
    }

    public final int[] getGroups() {
            r1 = this;
            int[] r0 = r1.groups
            return r0
    }

    public final int getGroupsSize() {
            r1 = this;
            int r0 = r1.groupsSize
            return r0
    }

    public final java.lang.Object[] getSlots() {
            r1 = this;
            java.lang.Object[] r0 = r1.slots
            return r0
    }

    public final int getSlotsSize() {
            r1 = this;
            int r0 = r1.slotsSize
            return r0
    }

    public final java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> getSourceInformationMap$runtime_release() {
            r1 = this;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r1.sourceInformationMap
            return r0
    }

    public final int getVersion$runtime_release() {
            r1 = this;
            int r0 = r1.version
            return r0
    }

    public final boolean getWriter$runtime_release() {
            r1 = this;
            boolean r0 = r1.writer
            return r0
    }

    public final boolean groupContainsAnchor(int r4, androidx.compose.runtime.Anchor r5) {
            r3 = this;
            boolean r0 = r3.writer
            if (r0 == 0) goto L9
            java.lang.String r0 = "Writer is active"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L9:
            r0 = 1
            r1 = 0
            if (r4 < 0) goto L13
            int r2 = r3.groupsSize
            if (r4 >= r2) goto L13
            r2 = r0
            goto L14
        L13:
            r2 = r1
        L14:
            if (r2 != 0) goto L1b
            java.lang.String r2 = "Invalid group index"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r2)
        L1b:
            boolean r2 = r3.ownsAnchor(r5)
            if (r2 == 0) goto L31
            int[] r2 = r3.groups
            int r2 = androidx.compose.runtime.SlotTableKt.access$groupSize(r2, r4)
            int r2 = r2 + r4
            int r5 = r5.getLocation$runtime_release()
            if (r4 > r5) goto L31
            if (r5 >= r2) goto L31
            goto L32
        L31:
            r0 = r1
        L32:
            return r0
    }

    public final java.util.List<androidx.compose.runtime.RecomposeScopeImpl> invalidateGroupsWithKey$runtime_release(int r13) {
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r7 = r1
            java.util.List r7 = (java.util.List) r7
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            r9 = 1
            r8.element = r9
            androidx.collection.MutableIntSet r2 = new androidx.collection.MutableIntSet
            r10 = 0
            r11 = 0
            r2.<init>(r10, r9, r11)
            r2.add(r13)
            r1 = -3
            r2.add(r1)
            androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r1 = r12.calledByMap
            if (r1 == 0) goto L36
            java.lang.Object r13 = r1.get(r13)
            androidx.collection.MutableIntSet r13 = (androidx.collection.MutableIntSet) r13
            if (r13 == 0) goto L36
            androidx.collection.IntSet r13 = (androidx.collection.IntSet) r13
            r2.addAll(r13)
        L36:
            androidx.compose.runtime.SlotReader r13 = r12.openReader()
            r1 = r13
            r3 = r0
            r4 = r8
            r5 = r12
            r6 = r7
            invalidateGroupsWithKey$lambda$20$scanGroup(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L83
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L83
            r13.close()
            androidx.compose.runtime.SlotWriter r13 = r12.openWriter()
            r13.startGroup()     // Catch: java.lang.Throwable -> L7e
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L7e
            r2 = r10
        L53:
            if (r2 >= r1) goto L6e
            java.lang.Object r3 = r0.get(r2)     // Catch: java.lang.Throwable -> L7e
            androidx.compose.runtime.Anchor r3 = (androidx.compose.runtime.Anchor) r3     // Catch: java.lang.Throwable -> L7e
            int r4 = r3.toIndexFor(r13)     // Catch: java.lang.Throwable -> L7e
            int r5 = r13.getCurrentGroup()     // Catch: java.lang.Throwable -> L7e
            if (r4 < r5) goto L6b
            r13.seek(r3)     // Catch: java.lang.Throwable -> L7e
            r13.bashCurrentGroup()     // Catch: java.lang.Throwable -> L7e
        L6b:
            int r2 = r2 + 1
            goto L53
        L6e:
            r13.skipToGroupEnd()     // Catch: java.lang.Throwable -> L7e
            r13.endGroup()     // Catch: java.lang.Throwable -> L7e
            r13.close(r9)
            boolean r13 = r8.element
            if (r13 == 0) goto L7c
            goto L7d
        L7c:
            r7 = r11
        L7d:
            return r7
        L7e:
            r0 = move-exception
            r13.close(r10)
            throw r0
        L83:
            r0 = move-exception
            r13.close()
            throw r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public boolean isEmpty() {
            r1 = this;
            int r0 = r1.groupsSize
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<androidx.compose.runtime.tooling.CompositionGroup> iterator() {
            r3 = this;
            androidx.compose.runtime.GroupIterator r0 = new androidx.compose.runtime.GroupIterator
            r1 = 0
            int r2 = r3.groupsSize
            r0.<init>(r3, r1, r2)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    public final androidx.compose.runtime.SlotReader openReader() {
            r2 = this;
            boolean r0 = r2.writer
            if (r0 != 0) goto L10
            int r0 = r2.readers
            int r0 = r0 + 1
            r2.readers = r0
            androidx.compose.runtime.SlotReader r0 = new androidx.compose.runtime.SlotReader
            r0.<init>(r2)
            return r0
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot read while a writer is pending"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.runtime.SlotWriter openWriter() {
            r2 = this;
            boolean r0 = r2.writer
            if (r0 == 0) goto L9
            java.lang.String r0 = "Cannot start a writer when another writer is pending"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L9:
            int r0 = r2.readers
            r1 = 1
            if (r0 > 0) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L18
            java.lang.String r0 = "Cannot start a writer when a reader is pending"
            androidx.compose.runtime.ComposerKt.composeImmediateRuntimeError(r0)
        L18:
            r2.writer = r1
            int r0 = r2.version
            int r0 = r0 + r1
            r2.version = r0
            androidx.compose.runtime.SlotWriter r0 = new androidx.compose.runtime.SlotWriter
            r0.<init>(r2)
            return r0
    }

    public final boolean ownsAnchor(androidx.compose.runtime.Anchor r4) {
            r3 = this;
            boolean r0 = r4.getValid()
            if (r0 == 0) goto L22
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r3.anchors
            int r1 = r4.getLocation$runtime_release()
            int r2 = r3.groupsSize
            int r0 = androidx.compose.runtime.SlotTableKt.access$search(r0, r1, r2)
            if (r0 < 0) goto L22
            java.util.ArrayList<androidx.compose.runtime.Anchor> r1 = r3.anchors
            java.lang.Object r0 = r1.get(r0)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r4 == 0) goto L22
            r4 = 1
            goto L23
        L22:
            r4 = 0
        L23:
            return r4
    }

    public final <T> T read(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.SlotReader, ? extends T> r3) {
            r2 = this;
            androidx.compose.runtime.SlotReader r0 = r2.openReader()
            r1 = 1
            java.lang.Object r3 = r3.invoke(r0)     // Catch: java.lang.Throwable -> L13
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r0.close()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return r3
        L13:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r0.close()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
    }

    public final void setAnchors$runtime_release(java.util.ArrayList<androidx.compose.runtime.Anchor> r1) {
            r0 = this;
            r0.anchors = r1
            return
    }

    public final void setCalledByMap$runtime_release(androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r1) {
            r0 = this;
            r0.calledByMap = r1
            return
    }

    public final void setSourceInformationMap$runtime_release(java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r1) {
            r0 = this;
            r0.sourceInformationMap = r1
            return
    }

    public final void setTo$runtime_release(int[] r1, int r2, java.lang.Object[] r3, int r4, java.util.ArrayList<androidx.compose.runtime.Anchor> r5, java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r6, androidx.collection.MutableIntObjectMap<androidx.collection.MutableIntSet> r7) {
            r0 = this;
            r0.groups = r1
            r0.groupsSize = r2
            r0.slots = r3
            r0.slotsSize = r4
            r0.anchors = r5
            r0.sourceInformationMap = r6
            r0.calledByMap = r7
            return
    }

    public final void setVersion$runtime_release(int r1) {
            r0 = this;
            r0.version = r1
            return
    }

    public final java.lang.Object slot$runtime_release(int r3, int r4) {
            r2 = this;
            int[] r0 = r2.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$slotAnchor(r0, r3)
            int r3 = r3 + 1
            int r1 = r2.groupsSize
            if (r3 >= r1) goto L13
            int[] r1 = r2.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r3)
            goto L16
        L13:
            java.lang.Object[] r3 = r2.slots
            int r3 = r3.length
        L16:
            int r3 = r3 - r0
            if (r4 < 0) goto L21
            if (r4 >= r3) goto L21
            java.lang.Object[] r3 = r2.slots
            int r0 = r0 + r4
            r3 = r3[r0]
            return r3
        L21:
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            return r3
    }

    public final java.util.List<java.lang.Object> slotsOf$runtime_release(int r3) {
            r2 = this;
            int[] r0 = r2.groups
            int r0 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r0, r3)
            int r3 = r3 + 1
            int r1 = r2.groupsSize
            if (r3 >= r1) goto L13
            int[] r1 = r2.groups
            int r3 = androidx.compose.runtime.SlotTableKt.access$dataAnchor(r1, r3)
            goto L16
        L13:
            java.lang.Object[] r3 = r2.slots
            int r3 = r3.length
        L16:
            java.lang.Object[] r1 = r2.slots
            java.util.List r1 = kotlin.collections.ArraysKt.toList(r1)
            java.util.List r3 = r1.subList(r0, r3)
            return r3
    }

    public final androidx.compose.runtime.GroupSourceInformation sourceInformationOf(int r3) {
            r2 = this;
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r2.sourceInformationMap
            r1 = 0
            if (r0 == 0) goto L12
            androidx.compose.runtime.Anchor r3 = r2.tryAnchor(r3)
            if (r3 == 0) goto L12
            java.lang.Object r3 = r0.get(r3)
            androidx.compose.runtime.GroupSourceInformation r3 = (androidx.compose.runtime.GroupSourceInformation) r3
            r1 = r3
        L12:
            return r1
    }

    public final java.lang.String toDebugString() {
            r5 = this;
            boolean r0 = r5.writer
            if (r0 == 0) goto L9
            java.lang.String r0 = super.toString()
            goto L36
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            r1 = 10
            r0.append(r1)
            int r1 = r5.groupsSize
            if (r1 <= 0) goto L28
            r2 = 0
            r3 = r2
        L20:
            if (r3 >= r1) goto L2d
            int r4 = r5.emitGroup(r0, r3, r2)
            int r3 = r3 + r4
            goto L20
        L28:
            java.lang.String r1 = "<EMPTY>"
            r0.append(r1)
        L2d:
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L36:
            return r0
    }

    public final void verifyWellFormed() {
            r8 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef
            r0.<init>()
            int r1 = r8.groupsSize
            r2 = -1
            r3 = 1
            r4 = 0
            if (r1 <= 0) goto L4c
        Lc:
            int r1 = r0.element
            int r5 = r8.groupsSize
            if (r1 >= r5) goto L21
            int r1 = r0.element
            int[] r5 = r8.groups
            int r6 = r0.element
            int r5 = androidx.compose.runtime.SlotTableKt.access$groupSize(r5, r6)
            int r1 = r1 + r5
            verifyWellFormed$validateGroup(r0, r8, r2, r1)
            goto Lc
        L21:
            int r1 = r0.element
            int r5 = r8.groupsSize
            if (r1 != r5) goto L29
            r1 = r3
            goto L2a
        L29:
            r1 = r4
        L2a:
            if (r1 != 0) goto L4c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "Incomplete group at root "
            r1.<init>(r5)
            int r0 = r0.element
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r1 = " expected to be "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r8.groupsSize
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r0)
        L4c:
            int r0 = r8.slotsSize
            java.lang.Object[] r1 = r8.slots
            int r1 = r1.length
        L51:
            if (r0 >= r1) goto L73
            java.lang.Object[] r5 = r8.slots
            r5 = r5[r0]
            if (r5 != 0) goto L5b
            r5 = r3
            goto L5c
        L5b:
            r5 = r4
        L5c:
            if (r5 != 0) goto L70
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Non null value in the slot gap at index "
            r5.<init>(r6)
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalStateException(r5)
        L70:
            int r0 = r0 + 1
            goto L51
        L73:
            java.util.ArrayList<androidx.compose.runtime.Anchor> r0 = r8.anchors
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r5 = r4
        L7c:
            if (r5 >= r1) goto La8
            java.lang.Object r6 = r0.get(r5)
            androidx.compose.runtime.Anchor r6 = (androidx.compose.runtime.Anchor) r6
            int r6 = r6.toIndexFor(r8)
            if (r6 < 0) goto L90
            int r7 = r8.groupsSize
            if (r6 > r7) goto L90
            r7 = r3
            goto L91
        L90:
            r7 = r4
        L91:
            if (r7 != 0) goto L98
            java.lang.String r7 = "Invalid anchor, location out of bound"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r7)
        L98:
            if (r2 >= r6) goto L9c
            r2 = r3
            goto L9d
        L9c:
            r2 = r4
        L9d:
            if (r2 != 0) goto La4
            java.lang.String r2 = "Anchor is out of order"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r2)
        La4:
            int r5 = r5 + 1
            r2 = r6
            goto L7c
        La8:
            java.util.HashMap<androidx.compose.runtime.Anchor, androidx.compose.runtime.GroupSourceInformation> r0 = r8.sourceInformationMap
            if (r0 == 0) goto Le8
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lb6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Le8
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            androidx.compose.runtime.Anchor r2 = (androidx.compose.runtime.Anchor) r2
            java.lang.Object r1 = r1.getValue()
            androidx.compose.runtime.GroupSourceInformation r1 = (androidx.compose.runtime.GroupSourceInformation) r1
            boolean r3 = r2.getValid()
            if (r3 != 0) goto Ld9
            java.lang.String r3 = "Source map contains invalid anchor"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r3)
        Ld9:
            boolean r2 = r8.ownsAnchor(r2)
            if (r2 != 0) goto Le4
            java.lang.String r2 = "Source map anchor is not owned by the slot table"
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r2)
        Le4:
            verifyWellFormed$verifySourceGroup(r8, r1)
            goto Lb6
        Le8:
            return
    }

    public final <T> T write(kotlin.jvm.functions.Function1<? super androidx.compose.runtime.SlotWriter, ? extends T> r4) {
            r3 = this;
            androidx.compose.runtime.SlotWriter r0 = r3.openWriter()
            r1 = 1
            java.lang.Object r4 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L13
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r0.close(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return r4
        L13:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2 = 0
            r0.close(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r4
    }
}
