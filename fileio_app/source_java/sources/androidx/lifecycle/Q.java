package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface Q {
    default androidx.lifecycle.O a(D1.e r1, g1.C0354c r2) {
            r0 = this;
            java.lang.Class r1 = a.AbstractC0220a.C(r1)
            androidx.lifecycle.O r1 = r0.c(r1, r2)
            return r1
    }

    default androidx.lifecycle.O b(java.lang.Class r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error."
            r2.<init>(r0)
            throw r2
    }

    default androidx.lifecycle.O c(java.lang.Class r1, g1.C0354c r2) {
            r0 = this;
            androidx.lifecycle.O r1 = r0.b(r1)
            return r1
    }
}
