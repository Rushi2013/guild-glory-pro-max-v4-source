.class public final Lw/B;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lk0/C;

.field public final synthetic j:Lw/Z;

.field public final synthetic k:LA/b0;


# direct methods
.method public constructor <init>(Lk0/C;Lw/Z;LA/b0;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/B;->i:Lk0/C;

    .line 2
    .line 3
    iput-object p2, p0, Lw/B;->j:Lw/Z;

    .line 4
    .line 5
    iput-object p3, p0, Lw/B;->k:LA/b0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lx1/i;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 4

    .line 1
    new-instance v0, Lw/B;

    .line 2
    .line 3
    iget-object v1, p0, Lw/B;->j:Lw/Z;

    .line 4
    .line 5
    iget-object v2, p0, Lw/B;->k:LA/b0;

    .line 6
    .line 7
    iget-object v3, p0, Lw/B;->i:Lk0/C;

    .line 8
    .line 9
    invoke-direct {v0, v3, v1, v2, p2}, Lw/B;-><init>(Lk0/C;Lw/Z;LA/b0;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Lw/B;->h:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lw/B;->h:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, LM1/w;

    .line 7
    .line 8
    new-instance v0, Lw/z;

    .line 9
    .line 10
    iget-object v1, p0, Lw/B;->i:Lk0/C;

    .line 11
    .line 12
    iget-object v2, p0, Lw/B;->j:Lw/Z;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v0, v1, v2, v3}, Lw/z;-><init>(Lk0/C;Lw/Z;Lv1/d;)V

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    const/4 v4, 0x1

    .line 20
    invoke-static {p1, v3, v2, v0, v4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 21
    .line 22
    .line 23
    new-instance v0, Lw/A;

    .line 24
    .line 25
    iget-object v5, p0, Lw/B;->k:LA/b0;

    .line 26
    .line 27
    invoke-direct {v0, v1, v5, v3}, Lw/A;-><init>(Lk0/C;LA/b0;Lv1/d;)V

    .line 28
    .line 29
    .line 30
    invoke-static {p1, v3, v2, v0, v4}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 31
    .line 32
    .line 33
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 34
    .line 35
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
    invoke-virtual {p0, p1, p2}, Lw/B;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lw/B;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lw/B;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
