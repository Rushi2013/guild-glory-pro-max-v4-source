.class public final synthetic Lr0/r;
.super LD1/l;
.source "SourceFile"

# interfaces
.implements LJ1/c;


# virtual methods
.method public final b()LJ1/a;
    .locals 1

    .line 1
    sget-object v0, LD1/u;->a:LD1/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LD1/c;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lr0/w;

    .line 4
    .line 5
    invoke-virtual {v0}, Lr0/w;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr0/r;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
