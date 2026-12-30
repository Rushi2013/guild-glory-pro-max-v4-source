.class public LY0/M;
.super LY0/L;
.source "SourceFile"


# instance fields
.field public n:LT0/a;

.field public o:LT0/a;

.field public p:LT0/a;


# direct methods
.method public constructor <init>(LY0/S;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LY0/L;-><init>(LY0/S;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, LY0/M;->n:LT0/a;

    .line 6
    .line 7
    iput-object p1, p0, LY0/M;->o:LT0/a;

    .line 8
    .line 9
    iput-object p1, p0, LY0/M;->p:LT0/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public h()LT0/a;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/M;->o:LT0/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LA0/j;->t(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LT0/a;->c(Landroid/graphics/Insets;)LT0/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LY0/M;->o:LT0/a;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LY0/M;->o:LT0/a;

    .line 18
    .line 19
    return-object v0
.end method

.method public j()LT0/a;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/M;->n:LT0/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LA0/j;->x(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LT0/a;->c(Landroid/graphics/Insets;)LT0/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LY0/M;->n:LT0/a;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LY0/M;->n:LT0/a;

    .line 18
    .line 19
    return-object v0
.end method

.method public l()LT0/a;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/M;->p:LT0/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-static {v0}, LA0/j;->d(Landroid/view/WindowInsets;)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LT0/a;->c(Landroid/graphics/Insets;)LT0/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LY0/M;->p:LT0/a;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LY0/M;->p:LT0/a;

    .line 18
    .line 19
    return-object v0
.end method

.method public r(LT0/a;)V
    .locals 0

    .line 1
    return-void
.end method
