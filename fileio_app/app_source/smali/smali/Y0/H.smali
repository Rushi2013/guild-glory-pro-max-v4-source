.class public final LY0/H;
.super LY0/G;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LY0/G;-><init>()V

    return-void
.end method

.method public constructor <init>(LY0/S;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LY0/G;-><init>(LY0/S;)V

    return-void
.end method


# virtual methods
.method public c(ILT0/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LY0/G;->c:Landroid/view/WindowInsets$Builder;

    .line 2
    .line 3
    invoke-static {p1}, LY0/Q;->a(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p2}, LT0/a;->d()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {v0, p1, p2}, LA0/l;->m(Landroid/view/WindowInsets$Builder;ILandroid/graphics/Insets;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
