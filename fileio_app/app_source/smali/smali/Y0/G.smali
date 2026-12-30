.class public LY0/G;
.super LY0/I;
.source "SourceFile"


# instance fields
.field public final c:Landroid/view/WindowInsets$Builder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LY0/I;-><init>()V

    .line 2
    invoke-static {}, LA0/j;->e()Landroid/view/WindowInsets$Builder;

    move-result-object v0

    iput-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method

.method public constructor <init>(LY0/S;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, LY0/I;-><init>(LY0/S;)V

    .line 4
    invoke-virtual {p1}, LY0/S;->a()Landroid/view/WindowInsets;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {p1}, LA0/j;->f(Landroid/view/WindowInsets;)Landroid/view/WindowInsets$Builder;

    move-result-object p1

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, LA0/j;->e()Landroid/view/WindowInsets$Builder;

    move-result-object p1

    :goto_0
    iput-object p1, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    return-void
.end method


# virtual methods
.method public b()LY0/S;
    .locals 3

    .line 1
    invoke-virtual {p0}, LY0/I;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    .line 5
    .line 6
    invoke-static {v0}, LA0/j;->g(Landroid/view/WindowInsets$Builder;)Landroid/view/WindowInsets;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1, v0}, LY0/S;->b(Landroid/view/View;Landroid/view/WindowInsets;)LY0/S;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LY0/I;->b:[LT0/a;

    .line 16
    .line 17
    iget-object v2, v0, LY0/S;->a:LY0/O;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, LY0/O;->p([LT0/a;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public d(LT0/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, LT0/a;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LA0/j;->y(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(LT0/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, LT0/a;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LA0/j;->u(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(LT0/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, LT0/a;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LA0/j;->p(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(LT0/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-virtual {p1}, LT0/a;->d()Landroid/graphics/Insets;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, LA0/j;->B(Landroid/view/WindowInsets$Builder;Landroid/graphics/Insets;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
