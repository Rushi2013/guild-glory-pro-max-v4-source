.class public final LM1/g0;
.super Lv1/a;
.source "SourceFile"

# interfaces
.implements LM1/U;


# static fields
.field public static final e:LM1/g0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM1/g0;

    .line 2
    .line 3
    sget-object v1, LM1/t;->e:LM1/t;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lv1/a;-><init>(Lv1/h;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LM1/g0;->e:LM1/g0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/concurrent/CancellationException;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final c(ZZLkotlin/jvm/functions/Function1;)LM1/E;
    .locals 0

    .line 1
    sget-object p1, LM1/h0;->d:LM1/h0;

    .line 2
    .line 3
    return-object p1
.end method

.method public final e()Ljava/util/concurrent/CancellationException;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v1, "This job is always active"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public final f()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final getParent()LM1/U;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public final p(Lkotlin/jvm/functions/Function1;)LM1/E;
    .locals 0

    .line 1
    sget-object p1, LM1/h0;->d:LM1/h0;

    .line 2
    .line 3
    return-object p1
.end method

.method public final s(LM1/d0;)LM1/i;
    .locals 0

    .line 1
    sget-object p1, LM1/h0;->d:LM1/h0;

    .line 2
    .line 3
    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NonCancellable"

    .line 2
    .line 3
    return-object v0
.end method

.method public final u(Lx1/c;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "This job is always active"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
