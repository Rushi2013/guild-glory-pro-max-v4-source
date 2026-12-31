package com.chaquo.python;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class Python {
    private static boolean failed;
    private static com.chaquo.python.Python instance;
    private static com.chaquo.python.Python.Platform platform;

    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public static class Platform {
        public Platform() {
                r0 = this;
                r0.<init>()
                return
        }

        public java.lang.String getPath() {
                r1 = this;
                r0 = 0
                return r0
        }

        public void onStart(com.chaquo.python.Python r1) {
                r0 = this;
                return
        }
    }

    static {
            com.chaquo.python.Python r0 = new com.chaquo.python.Python
            r0.<init>()
            com.chaquo.python.Python.instance = r0
            return
    }

    private Python() {
            r0 = this;
            r0.<init>()
            return
    }

    public static synchronized com.chaquo.python.Python getInstance() {
            java.lang.Class<com.chaquo.python.Python> r0 = com.chaquo.python.Python.class
            monitor-enter(r0)
            boolean r1 = isStarted()     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L11
            com.chaquo.python.GenericPlatform r1 = new com.chaquo.python.GenericPlatform     // Catch: java.lang.Throwable -> L15
            r1.<init>()     // Catch: java.lang.Throwable -> L15
            start(r1)     // Catch: java.lang.Throwable -> L15
        L11:
            com.chaquo.python.Python r1 = com.chaquo.python.Python.instance     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            return r1
        L15:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r1
    }

    private native long getModuleNative(java.lang.String r1);

    public static synchronized com.chaquo.python.Python.Platform getPlatform() {
            java.lang.Class<com.chaquo.python.Python> r0 = com.chaquo.python.Python.class
            monitor-enter(r0)
            com.chaquo.python.Python$Platform r1 = com.chaquo.python.Python.platform     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
            throw r1
    }

    public static synchronized boolean isStarted() {
            java.lang.Class<com.chaquo.python.Python> r0 = com.chaquo.python.Python.class
            monitor-enter(r0)
            com.chaquo.python.Python$Platform r1 = com.chaquo.python.Python.platform     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            monitor-exit(r0)
            return r1
        Lc:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r1
    }

    public static synchronized void start(com.chaquo.python.Python.Platform r2) {
            java.lang.Class<com.chaquo.python.Python> r0 = com.chaquo.python.Python.class
            monitor-enter(r0)
            boolean r1 = isStarted()     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L2a
            boolean r1 = com.chaquo.python.Python.failed     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L22
            java.lang.String r1 = r2.getPath()     // Catch: java.lang.Throwable -> L1d
            startNative(r2, r1)     // Catch: java.lang.Throwable -> L1d
            com.chaquo.python.Python r1 = com.chaquo.python.Python.instance     // Catch: java.lang.Throwable -> L1d
            r2.onStart(r1)     // Catch: java.lang.Throwable -> L1d
            com.chaquo.python.Python.platform = r2     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            return
        L1d:
            r2 = move-exception
            r1 = 1
            com.chaquo.python.Python.failed = r1     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L22:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "Python startup previously failed, and cannot be retried"
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L2a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "Python already started"
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L32:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r2
    }

    private static native void startNative(com.chaquo.python.Python.Platform r0, java.lang.String r1);

    public com.chaquo.python.PyObject getBuiltins() {
            r1 = this;
            java.lang.String r0 = "builtins"
            com.chaquo.python.PyObject r0 = r1.getModule(r0)
            return r0
    }

    public com.chaquo.python.PyObject getModule(java.lang.String r3) {
            r2 = this;
            long r0 = r2.getModuleNative(r3)
            com.chaquo.python.PyObject r3 = com.chaquo.python.PyObject.getInstance(r0)
            java.lang.Object r3 = java.util.Objects.requireNonNull(r3)
            com.chaquo.python.PyObject r3 = (com.chaquo.python.PyObject) r3
            return r3
    }
}
