package androidx.compose.runtime;
/* compiled from: ActualJvm.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0007J\u000f\u0010\u0003\u001a\u0004\u0018\u00018\u0000H\u0014¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/ThreadLocal;", "T", "Ljava/lang/ThreadLocal;", "initialValue", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "get", "()Ljava/lang/Object;", "remove", "", "set", "value", "(Ljava/lang/Object;)V", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ThreadLocal<T> extends java.lang.ThreadLocal<T> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function0<T> initialValue;

    static {
            return
    }

    public ThreadLocal(kotlin.jvm.functions.Function0<? extends T> r1) {
            r0 = this;
            r0.<init>()
            r0.initialValue = r1
            return
    }

    @Override // java.lang.ThreadLocal
    public T get() {
            r1 = this;
            java.lang.Object r0 = super.get()
            return r0
    }

    @Override // java.lang.ThreadLocal
    protected T initialValue() {
            r1 = this;
            kotlin.jvm.functions.Function0<T> r0 = r1.initialValue
            java.lang.Object r0 = r0.invoke()
            return r0
    }

    @Override // java.lang.ThreadLocal
    public void remove() {
            r0 = this;
            super.remove()
            return
    }

    @Override // java.lang.ThreadLocal
    public void set(T r1) {
            r0 = this;
            super.set(r1)
            return
    }
}
