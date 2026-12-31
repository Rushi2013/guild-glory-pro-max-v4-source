package androidx.compose.ui.node;
/* compiled from: MyersDiff.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0015\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001aZ\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0002\u001a \u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a8\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0012H\u0000\u001aZ\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010\u0014\u001aR\u0010!\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001c\u0010$\u001a\u00020\u0001*\u00020\u00122\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\tH\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, d2 = {"applyDiff", "", "diagonals", "Landroidx/compose/ui/node/IntStack;", "callback", "Landroidx/compose/ui/node/DiffCallback;", "backward", "", "oldStart", "", "oldEnd", "newStart", "newEnd", "cb", "forward", "Landroidx/compose/ui/node/CenteredArray;", "d", "snake", "", "backward-4l5_RBY", "(IIIILandroidx/compose/ui/node/DiffCallback;[I[II[I)Z", "calculateDiff", "oldSize", "newSize", "executeDiff", "fillSnake", "startX", "startY", "endX", "endY", "reverse", "data", "forward-4l5_RBY", "midPoint", "midPoint-q5eDKzI", "(IIIILandroidx/compose/ui/node/DiffCallback;[I[I[I)Z", "swap", "i", "j", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MyersDiffKt {
    public static final /* synthetic */ void access$swap(int[] r0, int r1, int r2) {
            swap(r0, r1, r2)
            return
    }

    private static final void applyDiff(androidx.compose.ui.node.IntStack r7, androidx.compose.ui.node.DiffCallback r8) {
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int r3 = r7.getSize()
            if (r0 >= r3) goto L42
            int r3 = r7.get(r0)
            int r4 = r0 + 2
            int r5 = r7.get(r4)
            int r3 = r3 - r5
            int r5 = r0 + 1
            int r5 = r7.get(r5)
            int r6 = r7.get(r4)
            int r5 = r5 - r6
            int r4 = r7.get(r4)
            int r0 = r0 + 3
        L25:
            if (r1 >= r3) goto L2d
            r8.remove(r2, r1)
            int r1 = r1 + 1
            goto L25
        L2d:
            if (r2 >= r5) goto L35
            r8.insert(r2)
            int r2 = r2 + 1
            goto L2d
        L35:
            int r3 = r4 + (-1)
            if (r4 <= 0) goto L3
            r8.same(r1, r2)
            int r1 = r1 + 1
            int r2 = r2 + 1
            r4 = r3
            goto L35
        L42:
            return
    }

    /* renamed from: backward-4l5_RBY  reason: not valid java name */
    private static final boolean m5367backward4l5_RBY(int r16, int r17, int r18, int r19, androidx.compose.ui.node.DiffCallback r20, int[] r21, int[] r22, int r23, int[] r24) {
            r0 = r16
            r1 = r18
            r2 = r22
            r3 = r23
            int r4 = r17 - r0
            int r5 = r19 - r1
            int r4 = r4 - r5
            int r5 = r4 % 2
            r7 = 1
            if (r5 != 0) goto L14
            r5 = r7
            goto L15
        L14:
            r5 = 0
        L15:
            int r8 = -r3
            r9 = r8
        L17:
            if (r9 > r3) goto L8a
            if (r9 == r8) goto L35
            if (r9 == r3) goto L2c
            int r10 = r9 + 1
            int r10 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r10)
            int r11 = r9 + (-1)
            int r11 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r11)
            if (r10 >= r11) goto L2c
            goto L35
        L2c:
            int r10 = r9 + (-1)
            int r10 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r10)
            int r11 = r10 + (-1)
            goto L3c
        L35:
            int r10 = r9 + 1
            int r10 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r10)
            r11 = r10
        L3c:
            int r12 = r17 - r11
            int r12 = r12 - r9
            int r12 = r19 - r12
            if (r3 == 0) goto L49
            if (r11 == r10) goto L46
            goto L49
        L46:
            int r13 = r12 + 1
            goto L4a
        L49:
            r13 = r12
        L4a:
            if (r11 <= r0) goto L5f
            if (r12 <= r1) goto L5f
            int r14 = r11 + (-1)
            int r15 = r12 + (-1)
            r6 = r20
            boolean r14 = r6.areItemsTheSame(r14, r15)
            if (r14 == 0) goto L61
            int r11 = r11 + (-1)
            int r12 = r12 + (-1)
            goto L4a
        L5f:
            r6 = r20
        L61:
            androidx.compose.ui.node.CenteredArray.m5290setimpl(r2, r9, r11)
            if (r5 == 0) goto L85
            int r14 = r4 - r9
            if (r14 < r8) goto L85
            if (r14 > r3) goto L85
            r15 = r21
            int r14 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r15, r14)
            if (r14 < r11) goto L87
            r0 = 1
            r16 = r11
            r17 = r12
            r18 = r10
            r19 = r13
            r20 = r0
            r21 = r24
            fillSnake(r16, r17, r18, r19, r20, r21)
            return r7
        L85:
            r15 = r21
        L87:
            int r9 = r9 + 2
            goto L17
        L8a:
            r9 = 0
            return r9
    }

    private static final androidx.compose.ui.node.IntStack calculateDiff(int r18, int r19, androidx.compose.ui.node.DiffCallback r20) {
            r0 = r18
            r1 = r19
            int r2 = r0 + r1
            int r2 = r2 + 1
            int r2 = r2 / 2
            androidx.compose.ui.node.IntStack r3 = new androidx.compose.ui.node.IntStack
            int r4 = r2 * 3
            r3.<init>(r4)
            androidx.compose.ui.node.IntStack r4 = new androidx.compose.ui.node.IntStack
            int r5 = r2 * 4
            r4.<init>(r5)
            r5 = 0
            r4.pushRange(r5, r0, r5, r1)
            int r2 = r2 * 2
            int r2 = r2 + 1
            int[] r6 = new int[r2]
            int[] r6 = androidx.compose.ui.node.CenteredArray.m5284constructorimpl(r6)
            int[] r2 = new int[r2]
            int[] r2 = androidx.compose.ui.node.CenteredArray.m5284constructorimpl(r2)
            r7 = 5
            int[] r7 = new int[r7]
            int[] r15 = androidx.compose.ui.node.Snake.m5470constructorimpl(r7)
        L33:
            boolean r7 = r4.isNotEmpty()
            if (r7 == 0) goto L87
            int r14 = r4.pop()
            int r13 = r4.pop()
            int r12 = r4.pop()
            int r11 = r4.pop()
            r7 = r11
            r8 = r12
            r9 = r13
            r10 = r14
            r5 = r11
            r11 = r20
            r0 = r12
            r12 = r6
            r16 = r6
            r6 = r13
            r13 = r2
            r17 = r2
            r2 = r14
            r14 = r15
            boolean r7 = m5369midPointq5eDKzI(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r7 == 0) goto L7f
            int r7 = androidx.compose.ui.node.Snake.m5473getDiagonalSizeimpl(r15)
            if (r7 <= 0) goto L69
            androidx.compose.ui.node.Snake.m5468addDiagonalToStackimpl(r15, r3)
        L69:
            int r7 = androidx.compose.ui.node.Snake.m5478getStartXimpl(r15)
            int r8 = androidx.compose.ui.node.Snake.m5479getStartYimpl(r15)
            r4.pushRange(r5, r7, r6, r8)
            int r5 = androidx.compose.ui.node.Snake.m5474getEndXimpl(r15)
            int r6 = androidx.compose.ui.node.Snake.m5475getEndYimpl(r15)
            r4.pushRange(r5, r0, r6, r2)
        L7f:
            r5 = 0
            r0 = r18
            r6 = r16
            r2 = r17
            goto L33
        L87:
            r3.sortDiagonals()
            r2 = 0
            r0 = r18
            r3.pushDiagonal(r0, r1, r2)
            return r3
    }

    public static final void executeDiff(int r0, int r1, androidx.compose.ui.node.DiffCallback r2) {
            androidx.compose.ui.node.IntStack r0 = calculateDiff(r0, r1, r2)
            applyDiff(r0, r2)
            return
    }

    public static final void fillSnake(int r1, int r2, int r3, int r4, boolean r5, int[] r6) {
            r0 = 0
            r6[r0] = r1
            r1 = 1
            r6[r1] = r2
            r1 = 2
            r6[r1] = r3
            r1 = 3
            r6[r1] = r4
            r1 = 4
            r6[r1] = r5
            return
    }

    /* renamed from: forward-4l5_RBY  reason: not valid java name */
    private static final boolean m5368forward4l5_RBY(int r16, int r17, int r18, int r19, androidx.compose.ui.node.DiffCallback r20, int[] r21, int[] r22, int r23, int[] r24) {
            r0 = r17
            r1 = r19
            r2 = r21
            r3 = r23
            int r4 = r0 - r16
            int r5 = r1 - r18
            int r4 = r4 - r5
            int r5 = java.lang.Math.abs(r4)
            int r5 = r5 % 2
            r7 = 1
            if (r5 != r7) goto L18
            r5 = r7
            goto L19
        L18:
            r5 = 0
        L19:
            int r8 = -r3
            r9 = r8
        L1b:
            if (r9 > r3) goto L8e
            if (r9 == r8) goto L39
            if (r9 == r3) goto L30
            int r10 = r9 + 1
            int r10 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r10)
            int r11 = r9 + (-1)
            int r11 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r11)
            if (r10 <= r11) goto L30
            goto L39
        L30:
            int r10 = r9 + (-1)
            int r10 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r10)
            int r11 = r10 + 1
            goto L40
        L39:
            int r10 = r9 + 1
            int r10 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r2, r10)
            r11 = r10
        L40:
            int r12 = r11 - r16
            int r12 = r18 + r12
            int r12 = r12 - r9
            if (r3 == 0) goto L4d
            if (r11 == r10) goto L4a
            goto L4d
        L4a:
            int r13 = r12 + (-1)
            goto L4e
        L4d:
            r13 = r12
        L4e:
            if (r11 >= r0) goto L5f
            if (r12 >= r1) goto L5f
            r14 = r20
            boolean r15 = r14.areItemsTheSame(r11, r12)
            if (r15 == 0) goto L61
            int r11 = r11 + 1
            int r12 = r12 + 1
            goto L4e
        L5f:
            r14 = r20
        L61:
            androidx.compose.ui.node.CenteredArray.m5290setimpl(r2, r9, r11)
            if (r5 == 0) goto L89
            int r15 = r4 - r9
            int r6 = r8 + 1
            if (r15 < r6) goto L89
            int r6 = r3 + (-1)
            if (r15 > r6) goto L89
            r6 = r22
            int r15 = androidx.compose.ui.node.CenteredArray.m5287getimpl(r6, r15)
            if (r15 > r11) goto L8b
            r0 = 0
            r16 = r10
            r17 = r13
            r18 = r11
            r19 = r12
            r20 = r0
            r21 = r24
            fillSnake(r16, r17, r18, r19, r20, r21)
            return r7
        L89:
            r6 = r22
        L8b:
            int r9 = r9 + 2
            goto L1b
        L8e:
            r9 = 0
            return r9
    }

    /* renamed from: midPoint-q5eDKzI  reason: not valid java name */
    private static final boolean m5369midPointq5eDKzI(int r17, int r18, int r19, int r20, androidx.compose.ui.node.DiffCallback r21, int[] r22, int[] r23, int[] r24) {
            r9 = r17
            r10 = r18
            int r0 = r10 - r9
            int r1 = r20 - r19
            r11 = 0
            r12 = 1
            if (r0 < r12) goto L56
            if (r1 >= r12) goto Lf
            goto L56
        Lf:
            int r0 = r0 + r1
            int r0 = r0 + r12
            int r13 = r0 / 2
            r14 = r22
            androidx.compose.ui.node.CenteredArray.m5290setimpl(r14, r12, r9)
            r15 = r23
            androidx.compose.ui.node.CenteredArray.m5290setimpl(r15, r12, r10)
            r8 = r11
        L1e:
            if (r8 >= r13) goto L56
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r8
            r16 = r8
            r8 = r24
            boolean r0 = m5368forward4l5_RBY(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L3a
            return r12
        L3a:
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            r7 = r16
            r8 = r24
            boolean r0 = m5367backward4l5_RBY(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L53
            return r12
        L53:
            int r8 = r16 + 1
            goto L1e
        L56:
            return r11
    }

    private static final void swap(int[] r2, int r3, int r4) {
            r0 = r2[r3]
            r1 = r2[r4]
            r2[r3] = r1
            r2[r4] = r0
            return
    }
}
