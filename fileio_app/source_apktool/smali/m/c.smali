.class public final Lm/c;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic h:Lm/d;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lm/d;Ljava/lang/Object;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm/c;->h:Lm/d;

    .line 2
    .line 3
    iput-object p2, p0, Lm/c;->i:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lm/c;->h:Lm/d;

    .line 5
    .line 6
    invoke-static {p1}, Lm/d;->b(Lm/d;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lm/c;->i:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {p1, v0}, Lm/d;->a(Lm/d;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p1, Lm/d;->c:Lm/j;

    .line 16
    .line 17
    iget-object v1, v1, Lm/j;->e:LG/j0;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p1, Lm/d;->e:LG/j0;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 28
    .line 29
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lv1/d;

    .line 2
    .line 3
    new-instance v0, Lm/c;

    .line 4
    .line 5
    iget-object v1, p0, Lm/c;->h:Lm/d;

    .line 6
    .line 7
    iget-object v2, p0, Lm/c;->i:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p1}, Lm/c;-><init>(Lm/d;Ljava/lang/Object;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lm/c;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-object p1
.end method
