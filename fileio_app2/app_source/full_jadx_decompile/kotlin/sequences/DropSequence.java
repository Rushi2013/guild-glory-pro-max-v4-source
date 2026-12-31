package kotlin.sequences;
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lkotlin/sequences/DropSequence;", "T", "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "count", "", "(Lkotlin/sequences/Sequence;I)V", "drop", "n", "iterator", "", "take", "kotlin-stdlib"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class DropSequence<T> implements kotlin.sequences.Sequence<T>, kotlin.sequences.DropTakeSequence<T> {
    private final int count;
    private final kotlin.sequences.Sequence<T> sequence;

    public DropSequence(kotlin.sequences.Sequence<? extends T> r2, int r3) {
            r1 = this;
            java.lang.String r0 = "sequence"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            r1.sequence = r2
            r1.count = r3
            if (r3 < 0) goto Lf
            return
        Lf:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "count must be non-negative, but was "
            r2.<init>(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            r3 = 46
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final /* synthetic */ int access$getCount$p(kotlin.sequences.DropSequence r0) {
            int r0 = r0.count
            return r0
    }

    public static final /* synthetic */ kotlin.sequences.Sequence access$getSequence$p(kotlin.sequences.DropSequence r0) {
            kotlin.sequences.Sequence<T> r0 = r0.sequence
            return r0
    }

    @Override // kotlin.sequences.DropTakeSequence
    public kotlin.sequences.Sequence<T> drop(int r3) {
            r2 = this;
            int r0 = r2.count
            int r0 = r0 + r3
            if (r0 >= 0) goto Le
            kotlin.sequences.DropSequence r0 = new kotlin.sequences.DropSequence
            r1 = r2
            kotlin.sequences.Sequence r1 = (kotlin.sequences.Sequence) r1
            r0.<init>(r1, r3)
            goto L16
        Le:
            kotlin.sequences.DropSequence r3 = new kotlin.sequences.DropSequence
            kotlin.sequences.Sequence<T> r1 = r2.sequence
            r3.<init>(r1, r0)
            r0 = r3
        L16:
            kotlin.sequences.Sequence r0 = (kotlin.sequences.Sequence) r0
            return r0
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator<T> iterator() {
            r1 = this;
            kotlin.sequences.DropSequence$iterator$1 r0 = new kotlin.sequences.DropSequence$iterator$1
            r0.<init>(r1)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }

    @Override // kotlin.sequences.DropTakeSequence
    public kotlin.sequences.Sequence<T> take(int r4) {
            r3 = this;
            int r0 = r3.count
            int r0 = r0 + r4
            if (r0 >= 0) goto L10
            kotlin.sequences.TakeSequence r0 = new kotlin.sequences.TakeSequence
            r1 = r3
            kotlin.sequences.Sequence r1 = (kotlin.sequences.Sequence) r1
            r0.<init>(r1, r4)
            kotlin.sequences.DropTakeSequence r0 = (kotlin.sequences.DropTakeSequence) r0
            goto L1c
        L10:
            kotlin.sequences.SubSequence r4 = new kotlin.sequences.SubSequence
            kotlin.sequences.Sequence<T> r1 = r3.sequence
            int r2 = r3.count
            r4.<init>(r1, r2, r0)
            r0 = r4
            kotlin.sequences.DropTakeSequence r0 = (kotlin.sequences.DropTakeSequence) r0
        L1c:
            kotlin.sequences.Sequence r0 = (kotlin.sequences.Sequence) r0
            return r0
    }
}
