package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g extends java.util.AbstractList implements java.util.List, E1.c {
    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a();

    public abstract java.lang.Object b(int r1);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ java.lang.Object remove(int r1) {
            r0 = this;
            java.lang.Object r1 = r0.b(r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.a()
            return r0
    }
}
