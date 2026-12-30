.class public final Lu/h;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lu/i;

.field public final synthetic j:Lq0/Z;

.field public final synthetic k:LD1/j;

.field public final synthetic l:Ln/o;


# direct methods
.method public constructor <init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;Ln/o;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu/h;->i:Lu/i;

    .line 2
    .line 3
    iput-object p2, p0, Lu/h;->j:Lq0/Z;

    .line 4
    .line 5
    check-cast p3, LD1/j;

    .line 6
    .line 7
    iput-object p3, p0, Lu/h;->k:LD1/j;

    .line 8
    .line 9
    iput-object p4, p0, Lu/h;->l:Ln/o;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p5}, Lx1/i;-><init>(ILv1/d;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance v6, Lu/h;

    .line 2
    .line 3
    iget-object v3, p0, Lu/h;->k:LD1/j;

    .line 4
    .line 5
    iget-object v4, p0, Lu/h;->l:Ln/o;

    .line 6
    .line 7
    iget-object v2, p0, Lu/h;->j:Lq0/Z;

    .line 8
    .line 9
    iget-object v1, p0, Lu/h;->i:Lu/i;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lu/h;-><init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;Ln/o;Lv1/d;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v6, Lu/h;->h:Ljava/lang/Object;

    .line 17
    .line 18
    return-object v6
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lu/h;->h:Ljava/lang/Object;

    .line 5
    .line 6
    check-cast p1, LM1/w;

    .line 7
    .line 8
    new-instance v0, Lu/f;

    .line 9
    .line 10
    iget-object v1, p0, Lu/h;->j:Lq0/Z;

    .line 11
    .line 12
    iget-object v2, p0, Lu/h;->k:LD1/j;

    .line 13
    .line 14
    iget-object v3, p0, Lu/h;->i:Lu/i;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v0, v3, v1, v2, v4}, Lu/f;-><init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;Lv1/d;)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    const/4 v2, 0x3

    .line 22
    invoke-static {p1, v4, v1, v0, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 23
    .line 24
    .line 25
    new-instance v0, Lu/g;

    .line 26
    .line 27
    iget-object v5, p0, Lu/h;->l:Ln/o;

    .line 28
    .line 29
    invoke-direct {v0, v3, v5, v4}, Lu/g;-><init>(Lu/i;Ln/o;Lv1/d;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1, v4, v1, v0, v2}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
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
    invoke-virtual {p0, p1, p2}, Lu/h;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lu/h;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lu/h;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
