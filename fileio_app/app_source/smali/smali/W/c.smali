.class public final LW/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL0/b;


# instance fields
.field public d:LW/a;

.field public e:LA/Z;


# virtual methods
.method public final a(Lkotlin/jvm/functions/Function1;)LA/Z;
    .locals 3

    .line 1
    new-instance v0, LA/Z;

    .line 2
    .line 3
    const/16 v1, 0xc

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LA/Z;-><init>(IZ)V

    .line 7
    .line 8
    .line 9
    check-cast p1, LD1/j;

    .line 10
    .line 11
    iput-object p1, v0, LA/Z;->e:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object v0, p0, LW/c;->e:LA/Z;

    .line 14
    .line 15
    return-object v0
.end method

.method public final b()F
    .locals 1

    .line 1
    iget-object v0, p0, LW/c;->d:LW/a;

    .line 2
    .line 3
    invoke-interface {v0}, LW/a;->b()LL0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LL0/b;->b()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final q()F
    .locals 1

    .line 1
    iget-object v0, p0, LW/c;->d:LW/a;

    .line 2
    .line 3
    invoke-interface {v0}, LW/a;->b()LL0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LL0/b;->q()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
