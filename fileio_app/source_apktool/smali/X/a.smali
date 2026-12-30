.class public final LX/a;
.super LS/p;
.source "SourceFile"

# interfaces
.implements LX/c;


# instance fields
.field public q:Lkotlin/jvm/functions/Function1;

.field public r:LX/s;


# virtual methods
.method public final L(LX/s;)V
    .locals 1

    .line 1
    iget-object v0, p0, LX/a;->r:LX/s;

    .line 2
    .line 3
    invoke-static {v0, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LX/a;->r:LX/s;

    .line 10
    .line 11
    iget-object v0, p0, LX/a;->q:Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
