.class public final LV/e;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LV/f;

    .line 2
    .line 3
    iget-object v0, p1, LS/p;->d:LS/p;

    .line 4
    .line 5
    iget-boolean v0, v0, LS/p;->p:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lq0/o0;->e:Lq0/o0;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p1, LV/f;->q:LV/f;

    .line 14
    .line 15
    sget-object p1, Lq0/o0;->d:Lq0/o0;

    .line 16
    .line 17
    :goto_0
    return-object p1
.end method
