package kotlin.sequences;
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0096\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u0014\u0010\t\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lkotlin/sequences/SubSequence;", "T", "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "startIndex", "", "endIndex", "(Lkotlin/sequences/Sequence;II)V", "count", "getCount", "()I", "drop", "n", "iterator", "", "take", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class SubSequence<T> implements kotlin.sequences.Sequence<T>, kotlin.sequences.DropTakeSequence<T> {
    private final int endIndex;
    private final kotlin.sequences.Sequence<T> sequence;
    private final int startIndex;

    public SubSequence(kotlin.sequences.Sequence<? extends T> r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "sequence"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r1.sequence = r2
            r1.startIndex = r3
            r1.endIndex = r4
            if (r3 < 0) goto L51
            if (r4 < 0) goto L38
            if (r4 < r3) goto L15
            return
        L15:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "endIndex should be not less than startIndex, but was "
            r2.<init>(r0)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r4 = " < "
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L38:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "endIndex should be non-negative, but is "
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L51:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "startIndex should be non-negative, but is "
            r2.<init>(r4)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final /* synthetic */ int access$getEndIndex$p(kotlin.sequences.SubSequence r0) {
            int r0 = r0.endIndex
            return r0
    }

    public static final /* synthetic */ kotlin.sequences.Sequence access$getSequence$p(kotlin.sequences.SubSequence r0) {
            kotlin.sequences.Sequence<T> r0 = r0.sequence
            return r0
    }

    public static final /* synthetic */ int access$getStartIndex$p(kotlin.sequences.SubSequence r0) {
            int r0 = r0.startIndex
            return r0
    }

    private final int getCount() {
            r2 = this;
            int r0 = r2.endIndex
            int r1 = r2.startIndex
            int r0 = r0 - r1
            return r0
    }

    @Override // kotlin.sequences.DropTakeSequence
    public kotlin.sequences.Sequence<T> drop(int r4) {
            r3 = this;
            int r0 = r3.getCount()
            if (r4 < r0) goto Lb
            kotlin.sequences.Sequence r4 = kotlin.sequences.SequencesKt.emptySequence()
            goto L1a
        Lb:
            kotlin.sequences.SubSequence r0 = new kotlin.sequences.SubSequence
            kotlin.sequences.Sequence<T> r1 = r3.sequence
            int r2 = r3.startIndex
            int r2 = r2 + r4
            int r4 = r3.endIndex
            r0.<init>(r1, r2, r4)
            r4 = r0
            kotlin.sequences.Sequence r4 = (kotlin.sequences.Sequence) r4
        L1a:
            return r4
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator<T> iterator() {
            r1 = this;
            kotlin.sequences.SubSequence$iterator$1 r0 = new kotlin.sequences.SubSequence$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // kotlin.sequences.DropTakeSequence
    public kotlin.sequences.Sequence<T> take(int r4) {
            r3 = this;
            int r0 = r3.getCount()
            if (r4 < r0) goto La
            r4 = r3
            kotlin.sequences.Sequence r4 = (kotlin.sequences.Sequence) r4
            goto L17
        La:
            kotlin.sequences.SubSequence r0 = new kotlin.sequences.SubSequence
            kotlin.sequences.Sequence<T> r1 = r3.sequence
            int r2 = r3.startIndex
            int r4 = r4 + r2
            r0.<init>(r1, r2, r4)
            r4 = r0
            kotlin.sequences.Sequence r4 = (kotlin.sequences.Sequence) r4
        L17:
            return r4
    }
}
