package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;
/* compiled from: PersistentVector.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B5\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J\u001d\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016J\u0016\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\tH\u0096\u0002¢\u0006\u0002\u0010\u0019JG\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010\u001eJ5\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010 \u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u0012\u001a\u00020\tH\u0016J?\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010&J3\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010(\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010)JC\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002¢\u0006\u0002\u0010-J?\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\t2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0002¢\u0006\u0002\u0010/J\"\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020302H\u0016J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0016J=\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u001dH\u0002¢\u0006\u0002\u0010&J;\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010(\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0002\u00107J\b\u0010(\u001a\u00020\tH\u0002J#\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J?\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010;R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006<"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractPersistentList;", "root", "", "", "tail", "size", "", "rootShift", "([Ljava/lang/Object;[Ljava/lang/Object;II)V", "[Ljava/lang/Object;", "getSize", "()I", "add", "element", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "index", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "bufferFor", "(I)[Ljava/lang/Object;", "builder", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "get", "(I)Ljava/lang/Object;", "insertIntoRoot", "shift", "elementCarry", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;", "([Ljava/lang/Object;IILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "insertIntoTail", "tailIndex", "([Ljava/lang/Object;ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "listIterator", "", "pullLastBuffer", "tailCarry", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "pullLastBufferFromRoot", "rootSize", "([Ljava/lang/Object;II)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "pushFilledTail", "filledTail", "newTail", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector;", "pushTail", "([Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "removeAll", "predicate", "Lkotlin/Function1;", "", "removeAt", "removeFromRootAt", "removeFromTailAt", "([Ljava/lang/Object;III)Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "set", "setInRoot", "e", "([Ljava/lang/Object;IILjava/lang/Object;)[Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentVector<E> extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> {
    public static final int $stable = 8;
    private final java.lang.Object[] root;
    private final int rootShift;
    private final int size;
    private final java.lang.Object[] tail;

    static {
            return
    }

    public PersistentVector(java.lang.Object[] r3, java.lang.Object[] r4, int r5, int r6) {
            r2 = this;
            r2.<init>()
            r2.root = r3
            r2.tail = r4
            r2.size = r5
            r2.rootShift = r6
            int r3 = r2.size()
            r5 = 1
            r6 = 0
            r0 = 32
            if (r3 <= r0) goto L17
            r3 = r5
            goto L18
        L17:
            r3 = r6
        L18:
            if (r3 != 0) goto L30
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "Trie-based persistent vector should have at least 33 elements, got "
            r3.<init>(r1)
            int r1 = r2.size()
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            androidx.compose.runtime.PreconditionsKt.throwIllegalArgumentException(r3)
        L30:
            int r3 = r2.size()
            int r1 = r2.size()
            int r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.rootSize(r1)
            int r3 = r3 - r1
            int r4 = r4.length
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r4, r0)
            if (r3 > r4) goto L45
            goto L46
        L45:
            r5 = r6
        L46:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r5)
            return
    }

    private final java.lang.Object[] bufferFor(int r4) {
            r3 = this;
            int r0 = r3.rootSize()
            if (r0 > r4) goto L9
            java.lang.Object[] r4 = r3.tail
            return r4
        L9:
            java.lang.Object[] r0 = r3.root
            int r1 = r3.rootShift
        Ld:
            if (r1 <= 0) goto L1f
            int r2 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r4, r1)
            r0 = r0[r2]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            int r1 = r1 + (-5)
            goto Ld
        L1f:
            return r0
    }

    private final java.lang.Object[] insertIntoRoot(java.lang.Object[] r18, int r19, int r20, java.lang.Object r21, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r22) {
            r17 = this;
            r0 = r18
            r1 = r19
            r4 = r20
            int r7 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r4, r1)
            java.lang.String r2 = "copyOf(this, newSize)"
            r8 = 32
            if (r1 != 0) goto L2d
            if (r7 != 0) goto L15
            java.lang.Object[] r1 = new java.lang.Object[r8]
            goto L1c
        L15:
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
        L1c:
            int r2 = r7 + 1
            r3 = 31
            kotlin.collections.ArraysKt.copyInto(r0, r1, r2, r7, r3)
            r0 = r0[r3]
            r15 = r22
            r15.setValue(r0)
            r1[r7] = r21
            return r1
        L2d:
            r15 = r22
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r0, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r2)
            int r16 = r1 + (-5)
            r1 = r0[r7]
            java.lang.String r13 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r13)
            r2 = r1
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            r1 = r17
            r3 = r16
            r4 = r20
            r5 = r21
            r6 = r22
            java.lang.Object[] r1 = r1.insertIntoRoot(r2, r3, r4, r5, r6)
            r14[r7] = r1
            int r7 = r7 + 1
        L54:
            if (r7 >= r8) goto L7b
            r1 = r14[r7]
            if (r1 == 0) goto L7b
            r1 = r0[r7]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r13)
            r10 = r1
            java.lang.Object[] r10 = (java.lang.Object[]) r10
            r12 = 0
            java.lang.Object r1 = r22.getValue()
            r9 = r17
            r11 = r16
            r2 = r13
            r13 = r1
            r1 = r14
            r14 = r22
            java.lang.Object[] r3 = r9.insertIntoRoot(r10, r11, r12, r13, r14)
            r1[r7] = r3
            int r7 = r7 + 1
            r14 = r1
            r13 = r2
            goto L54
        L7b:
            r1 = r14
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector<E> insertIntoTail(java.lang.Object[] r6, int r7, java.lang.Object r8) {
            r5 = this;
            int r0 = r5.size()
            int r1 = r5.rootSize()
            int r0 = r0 - r1
            java.lang.Object[] r1 = r5.tail
            r2 = 32
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            if (r0 >= r2) goto L2f
            java.lang.Object[] r2 = r5.tail
            int r3 = r7 + 1
            kotlin.collections.ArraysKt.copyInto(r2, r1, r3, r7, r0)
            r1[r7] = r8
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r7 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            int r8 = r5.size()
            int r8 = r8 + 1
            int r0 = r5.rootShift
            r7.<init>(r6, r1, r8, r0)
            return r7
        L2f:
            java.lang.Object[] r2 = r5.tail
            r3 = 31
            r3 = r2[r3]
            int r4 = r7 + 1
            int r0 = r0 + (-1)
            kotlin.collections.ArraysKt.copyInto(r2, r1, r4, r7, r0)
            r1[r7] = r8
            java.lang.Object[] r7 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.presizedBufferWith(r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r6 = r5.pushFilledTail(r6, r1, r7)
            return r6
    }

    private final java.lang.Object[] pullLastBuffer(java.lang.Object[] r6, int r7, int r8, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r9) {
            r5 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r8, r7)
            r1 = 0
            r2 = 5
            if (r7 != r2) goto Lf
            r7 = r6[r0]
            r9.setValue(r7)
            r7 = r1
            goto L1d
        Lf:
            r3 = r6[r0]
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r4)
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            int r7 = r7 - r2
            java.lang.Object[] r7 = r5.pullLastBuffer(r3, r7, r8, r9)
        L1d:
            if (r7 != 0) goto L22
            if (r0 != 0) goto L22
            return r1
        L22:
            r8 = 32
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r8)
            java.lang.String r8 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r8)
            r6[r0] = r7
            return r6
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> pullLastBufferFromRoot(java.lang.Object[] r4, int r5, int r6) {
            r3 = this;
            if (r6 != 0) goto L1a
            int r5 = r4.length
            r6 = 33
            if (r5 != r6) goto L12
            r5 = 32
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r5)
            java.lang.String r5 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
        L12:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.SmallPersistentVector
            r5.<init>(r4)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
        L1a:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            r1 = 0
            r0.<init>(r1)
            int r1 = r5 + (-1)
            java.lang.Object[] r4 = r3.pullLastBuffer(r4, r6, r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r2 = 1
            r2 = r4[r2]
            if (r2 != 0) goto L4b
            r2 = 0
            r4 = r4[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r1)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            int r6 = r6 + (-5)
            r1.<init>(r4, r0, r5, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r1
            return r1
        L4b:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r1 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            r1.<init>(r4, r0, r5, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r1
            return r1
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector<E> pushFilledTail(java.lang.Object[] r5, java.lang.Object[] r6, java.lang.Object[] r7) {
            r4 = this;
            int r0 = r4.size()
            int r0 = r0 >> 5
            int r1 = r4.rootShift
            r2 = 1
            int r3 = r2 << r1
            if (r0 <= r3) goto L24
            java.lang.Object[] r5 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.presizedBufferWith(r5)
            int r0 = r4.rootShift
            int r0 = r0 + 5
            java.lang.Object[] r5 = r4.pushTail(r5, r0, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            int r1 = r4.size()
            int r1 = r1 + r2
            r6.<init>(r5, r7, r1, r0)
            return r6
        L24:
            java.lang.Object[] r5 = r4.pushTail(r5, r1, r6)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            int r0 = r4.size()
            int r0 = r0 + r2
            int r1 = r4.rootShift
            r6.<init>(r5, r7, r0, r1)
            return r6
    }

    private final java.lang.Object[] pushTail(java.lang.Object[] r4, int r5, java.lang.Object[] r6) {
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r0, r5)
            r1 = 32
            if (r4 == 0) goto L19
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            if (r4 != 0) goto L1b
        L19:
            java.lang.Object[] r4 = new java.lang.Object[r1]
        L1b:
            r1 = 5
            if (r5 != r1) goto L21
            r4[r0] = r6
            goto L2c
        L21:
            r2 = r4[r0]
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r5 = r5 - r1
            java.lang.Object[] r5 = r3.pushTail(r2, r5, r6)
            r4[r0] = r5
        L2c:
            return r4
    }

    private final java.lang.Object[] removeFromRootAt(java.lang.Object[] r7, int r8, int r9, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r10) {
            r6 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r9, r8)
            java.lang.String r1 = "copyOf(this, newSize)"
            r2 = 31
            r3 = 32
            if (r8 != 0) goto L29
            if (r0 != 0) goto L11
            java.lang.Object[] r8 = new java.lang.Object[r3]
            goto L18
        L11:
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r1)
        L18:
            int r9 = r0 + 1
            kotlin.collections.ArraysKt.copyInto(r7, r8, r0, r9, r3)
            java.lang.Object r9 = r10.getValue()
            r8[r2] = r9
            r7 = r7[r0]
            r10.setValue(r7)
            return r8
        L29:
            r4 = r7[r2]
            if (r4 != 0) goto L37
            int r2 = r6.rootSize()
            int r2 = r2 + (-1)
            int r2 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r2, r8)
        L37:
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            int r8 = r8 + (-5)
            int r1 = r0 + 1
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            if (r1 > r2) goto L59
        L46:
            r4 = r7[r2]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r5 = 0
            java.lang.Object[] r4 = r6.removeFromRootAt(r4, r8, r5, r10)
            r7[r2] = r4
            if (r2 == r1) goto L59
            int r2 = r2 + (-1)
            goto L46
        L59:
            r1 = r7[r0]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object[] r8 = r6.removeFromRootAt(r1, r8, r9, r10)
            r7[r0] = r8
            return r7
    }

    private final androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> removeFromTailAt(java.lang.Object[] r7, int r8, int r9, int r10) {
            r6 = this;
            int r0 = r6.size()
            int r0 = r0 - r8
            r1 = 1
            if (r10 >= r0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = 0
        Lb:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r2)
            if (r0 != r1) goto L15
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r7 = r6.pullLastBufferFromRoot(r7, r8, r9)
            return r7
        L15:
            java.lang.Object[] r2 = r6.tail
            r3 = 32
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            int r3 = r0 + (-1)
            if (r10 >= r3) goto L2d
            java.lang.Object[] r4 = r6.tail
            int r5 = r10 + 1
            kotlin.collections.ArraysKt.copyInto(r4, r2, r10, r5, r0)
        L2d:
            r10 = 0
            r2[r3] = r10
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r10 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            int r8 = r8 + r0
            int r8 = r8 - r1
            r10.<init>(r7, r2, r8, r9)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r10 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r10
            return r10
    }

    private final int rootSize() {
            r1 = this;
            int r0 = r1.size()
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.rootSize(r0)
            return r0
    }

    private final java.lang.Object[] setInRoot(java.lang.Object[] r4, int r5, int r6, java.lang.Object r7) {
            r3 = this;
            int r0 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.indexSegment(r6, r5)
            r1 = 32
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            if (r5 != 0) goto L14
            r4[r0] = r7
            goto L25
        L14:
            r1 = r4[r0]
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r5 = r5 + (-5)
            java.lang.Object[] r5 = r3.setInRoot(r1, r5, r6, r7)
            r4[r0] = r5
        L25:
            return r4
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection add(java.lang.Object r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.add(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> add(int r8, E r9) {
            r7 = this;
            int r0 = r7.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r8, r0)
            int r0 = r7.size()
            if (r8 != r0) goto L12
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r8 = r7.add(r9)
            return r8
        L12:
            int r0 = r7.rootSize()
            if (r8 < r0) goto L22
            java.lang.Object[] r1 = r7.root
            int r8 = r8 - r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r8 = r7.insertIntoTail(r1, r8, r9)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r8 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r8
            return r8
        L22:
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r6 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            r0 = 0
            r6.<init>(r0)
            java.lang.Object[] r1 = r7.root
            int r2 = r7.rootShift
            r0 = r7
            r3 = r8
            r4 = r9
            r5 = r6
            java.lang.Object[] r8 = r0.insertIntoRoot(r1, r2, r3, r4, r5)
            r9 = 0
            java.lang.Object r0 = r6.getValue()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r8 = r7.insertIntoTail(r8, r9, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r8 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r8
            return r8
    }

    @Override // java.util.Collection, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> add(E r5) {
            r4 = this;
            int r0 = r4.size()
            int r1 = r4.rootSize()
            int r0 = r0 - r1
            r1 = 32
            if (r0 >= r1) goto L2c
            java.lang.Object[] r2 = r4.tail
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r1[r0] = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            java.lang.Object[] r0 = r4.root
            int r2 = r4.size()
            int r2 = r2 + 1
            int r3 = r4.rootShift
            r5.<init>(r0, r1, r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
        L2c:
            java.lang.Object[] r5 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.UtilsKt.presizedBufferWith(r5)
            java.lang.Object[] r0 = r4.root
            java.lang.Object[] r1 = r4.tail
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r5 = r4.pushFilledTail(r0, r1, r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder builder() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder r0 = r1.builder()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder builder() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder r0 = r1.builder()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder<E> builder() {
            r5 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder
            r1 = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r1
            java.lang.Object[] r2 = r5.root
            java.lang.Object[] r3 = r5.tail
            int r4 = r5.rootShift
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public E get(int r2) {
            r1 = this;
            int r0 = r1.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r2, r0)
            java.lang.Object[] r0 = r1.bufferFor(r2)
            r2 = r2 & 31
            r2 = r0[r2]
            return r2
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public java.util.ListIterator<E> listIterator(int r8) {
            r7 = this;
            int r0 = r7.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkPositionIndex$runtime_release(r8, r0)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorIterator r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorIterator
            java.lang.Object[] r2 = r7.root
            java.lang.Object[] r3 = r7.tail
            int r5 = r7.size()
            int r1 = r7.rootShift
            int r1 = r1 / 5
            int r6 = r1 + 1
            r1 = r0
            r4 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.ListIterator r0 = (java.util.ListIterator) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection removeAll(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r1 = r0.removeAll(r1)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection r1 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection) r1
            return r1
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> removeAll(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r2) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder r0 = r1.builder()
            r0.removeAllWithPredicate(r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r2 = r0.build()
            return r2
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> removeAt(int r7) {
            r6 = this;
            int r0 = r6.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r7, r0)
            int r0 = r6.rootSize()
            if (r7 < r0) goto L17
            java.lang.Object[] r1 = r6.root
            int r2 = r6.rootShift
            int r7 = r7 - r0
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r7 = r6.removeFromTailAt(r1, r0, r2, r7)
            return r7
        L17:
            java.lang.Object[] r1 = r6.root
            int r2 = r6.rootShift
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef r3 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.ObjectRef
            java.lang.Object[] r4 = r6.tail
            r5 = 0
            r4 = r4[r5]
            r3.<init>(r4)
            java.lang.Object[] r7 = r6.removeFromRootAt(r1, r2, r7, r3)
            int r1 = r6.rootShift
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r7 = r6.removeFromTailAt(r7, r0, r1, r5)
            return r7
    }

    @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList<E> set(int r4, E r5) {
            r3 = this;
            int r0 = r3.size()
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r4, r0)
            int r0 = r3.rootSize()
            if (r0 > r4) goto L2e
            java.lang.Object[] r0 = r3.tail
            r1 = 32
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r4 = r4 & 31
            r0[r4] = r5
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r4 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            java.lang.Object[] r5 = r3.root
            int r1 = r3.size()
            int r2 = r3.rootShift
            r4.<init>(r5, r0, r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r4 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r4
            return r4
        L2e:
            java.lang.Object[] r0 = r3.root
            int r1 = r3.rootShift
            java.lang.Object[] r4 = r3.setInRoot(r0, r1, r4, r5)
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector r5 = new androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVector
            java.lang.Object[] r0 = r3.tail
            int r1 = r3.size()
            int r2 = r3.rootShift
            r5.<init>(r4, r0, r1, r2)
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList r5 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList) r5
            return r5
    }
}
