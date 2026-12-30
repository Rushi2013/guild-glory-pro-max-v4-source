.class public final Lr0/s1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/q;
.implements Landroidx/lifecycle/s;


# instance fields
.field public final d:Lr0/w;

.field public final e:LG/u;

.field public f:Z

.field public g:Landroidx/lifecycle/p;

.field public h:LO/o;


# direct methods
.method public constructor <init>(Lr0/w;LG/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/s1;->d:Lr0/w;

    .line 5
    .line 6
    iput-object p2, p0, Lr0/s1;->e:LG/u;

    .line 7
    .line 8
    sget-object p1, Lr0/k0;->a:LO/o;

    .line 9
    .line 10
    iput-object p1, p0, Lr0/s1;->h:LO/o;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final b(Landroidx/lifecycle/u;Landroidx/lifecycle/n;)V
    .locals 0

    .line 1
    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lr0/s1;->e()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object p1, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    .line 10
    .line 11
    if-ne p2, p1, :cond_1

    .line 12
    .line 13
    iget-boolean p1, p0, Lr0/s1;->f:Z

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lr0/s1;->h:LO/o;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lr0/s1;->f(LO/o;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public final e()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lr0/s1;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lr0/s1;->f:Z

    .line 7
    .line 8
    iget-object v0, p0, Lr0/s1;->d:Lr0/w;

    .line 9
    .line 10
    invoke-virtual {v0}, Lr0/w;->getView()Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const v1, 0x7f050057

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lr0/s1;->g:Landroidx/lifecycle/p;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Landroidx/lifecycle/p;->b(Landroidx/lifecycle/t;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lr0/s1;->e:LG/u;

    .line 29
    .line 30
    invoke-virtual {v0}, LG/u;->l()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final f(LO/o;)V
    .locals 2

    .line 1
    new-instance v0, Lr0/c0;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, p0, v1, p1}, Lr0/c0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lr0/s1;->d:Lr0/w;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lr0/w;->setOnViewTreeOwnersAvailable(Lkotlin/jvm/functions/Function1;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
