.class public final Lp/T;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LD1/q;

.field public final synthetic j:F


# direct methods
.method public constructor <init>(LD1/q;FLv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/T;->i:LD1/q;

    .line 2
    .line 3
    iput p2, p0, Lp/T;->j:F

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
    new-instance v0, Lp/T;

    .line 2
    .line 3
    iget-object v1, p0, Lp/T;->i:LD1/q;

    .line 4
    .line 5
    iget v2, p0, Lp/T;->j:F

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lp/T;-><init>(LD1/q;FLv1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lp/T;->h:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lp/T;->h:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, Lp/U;

    .line 7
    .line 8
    iget v0, p0, Lp/T;->j:F

    .line 9
    .line 10
    invoke-interface {p1, v0}, Lp/U;->a(F)F

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget-object v0, p0, Lp/T;->i:LD1/q;

    .line 15
    .line 16
    iput p1, v0, LD1/q;->d:F

    .line 17
    .line 18
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 19
    .line 20
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lp/U;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/T;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/T;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/T;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
