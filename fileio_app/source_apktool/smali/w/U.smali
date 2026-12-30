.class public final Lw/U;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lk0/C;

.field public final synthetic j:Lw/Z;


# direct methods
.method public constructor <init>(Lk0/C;Lw/Z;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/U;->i:Lk0/C;

    .line 2
    .line 3
    iput-object p2, p0, Lw/U;->j:Lw/Z;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance v0, Lw/U;

    .line 2
    .line 3
    iget-object v1, p0, Lw/U;->i:Lk0/C;

    .line 4
    .line 5
    iget-object v2, p0, Lw/U;->j:Lw/Z;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lw/U;-><init>(Lk0/C;Lw/Z;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lw/U;->h:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lw/U;->h:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, LM1/w;

    .line 7
    .line 8
    new-instance v0, Lw/S;

    .line 9
    .line 10
    iget-object v1, p0, Lw/U;->i:Lk0/C;

    .line 11
    .line 12
    iget-object v2, p0, Lw/U;->j:Lw/Z;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v0, v1, v2, v3}, Lw/S;-><init>(Lk0/C;Lw/Z;Lv1/d;)V

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x4

    .line 19
    const/4 v5, 0x1

    .line 20
    invoke-static {p1, v3, v4, v0, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 21
    .line 22
    .line 23
    new-instance v0, Lw/T;

    .line 24
    .line 25
    invoke-direct {v0, v1, v2, v3}, Lw/T;-><init>(Lk0/C;Lw/Z;Lv1/d;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p1, v3, v4, v0, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lw/U;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lw/U;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lw/U;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
