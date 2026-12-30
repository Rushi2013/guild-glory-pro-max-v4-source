.class public final synthetic Lr0/q;
.super LD1/g;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LX/b;

    .line 2
    .line 3
    check-cast p2, LY/e;

    .line 4
    .line 5
    iget-object v0, p0, LD1/c;->e:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lr0/w;

    .line 8
    .line 9
    invoke-static {v0, p1, p2}, Lr0/w;->g(Lr0/w;LX/b;LY/e;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
