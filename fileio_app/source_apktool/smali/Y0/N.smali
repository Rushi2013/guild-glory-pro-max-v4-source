.class public final LY0/N;
.super LY0/M;
.source "SourceFile"


# static fields
.field public static final q:LY0/S;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, LA0/l;->f()Landroid/view/WindowInsets;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {v1, v0}, LY0/S;->b(Landroid/view/View;Landroid/view/WindowInsets;)LY0/S;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LY0/N;->q:LY0/S;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(LY0/S;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LY0/M;-><init>(LY0/S;Landroid/view/WindowInsets;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public f(I)LT0/a;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-static {p1}, LY0/Q;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, LA0/l;->w(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, LT0/a;->c(Landroid/graphics/Insets;)LT0/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public g(I)LT0/a;
    .locals 1

    .line 1
    iget-object v0, p0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-static {p1}, LY0/Q;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, LA0/l;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, LT0/a;->c(Landroid/graphics/Insets;)LT0/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public o(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-static {p1}, LY0/Q;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, LA0/l;->t(Landroid/view/WindowInsets;I)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
