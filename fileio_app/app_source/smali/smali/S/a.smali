.class public abstract LS/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LS/f;

.field public static final b:LS/f;

.field public static final c:LS/e;

.field public static final d:LS/e;

.field public static final e:[Ljava/lang/StackTraceElement;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LS/f;

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    invoke-direct {v0, v1}, LS/f;-><init>(F)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LS/a;->a:LS/f;

    .line 9
    .line 10
    new-instance v0, LS/f;

    .line 11
    .line 12
    const/high16 v2, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-direct {v0, v2}, LS/f;-><init>(F)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LS/a;->b:LS/f;

    .line 18
    .line 19
    new-instance v0, LS/e;

    .line 20
    .line 21
    invoke-direct {v0, v1}, LS/e;-><init>(F)V

    .line 22
    .line 23
    .line 24
    sput-object v0, LS/a;->c:LS/e;

    .line 25
    .line 26
    new-instance v0, LS/e;

    .line 27
    .line 28
    invoke-direct {v0, v2}, LS/e;-><init>(F)V

    .line 29
    .line 30
    .line 31
    sput-object v0, LS/a;->d:LS/e;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    new-array v0, v0, [Ljava/lang/StackTraceElement;

    .line 35
    .line 36
    sput-object v0, LS/a;->e:[Ljava/lang/StackTraceElement;

    .line 37
    .line 38
    return-void
.end method

.method public static final a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-ne p0, p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    :goto_0
    return p0
.end method

.method public static final b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;
    .locals 1

    .line 1
    new-instance v0, LS/l;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LS/l;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, LS/q;->i(LS/q;)LS/q;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final c(LG/p;LS/q;)LS/q;
    .locals 3

    .line 1
    sget-object v0, LS/m;->e:LS/m;

    .line 2
    .line 3
    invoke-interface {p1, v0}, LS/q;->g(Lkotlin/jvm/functions/Function1;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    const v0, 0x48ae8da7

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, LG/p;->V(I)V

    .line 14
    .line 15
    .line 16
    sget-object v0, LS/n;->a:LS/n;

    .line 17
    .line 18
    new-instance v1, LD/z;

    .line 19
    .line 20
    const/4 v2, 0x7

    .line 21
    invoke-direct {v1, v2, p0}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v0, v1}, LS/q;->b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, LS/q;

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, v0}, LG/p;->p(Z)V

    .line 32
    .line 33
    .line 34
    return-object p1
.end method

.method public static final d(LG/p;LS/q;)LS/q;
    .locals 1

    .line 1
    const v0, 0x1a365f2c

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, LG/p;->U(I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, p1}, LS/a;->c(LG/p;LS/q;)LS/q;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, LG/p;->p(Z)V

    .line 13
    .line 14
    .line 15
    return-object p1
.end method
