package ba;
public final class f extends android.animation.AnimatorListenerAdapter {
    public final synthetic android.view.View a;
    public final synthetic kotlin.jvm.internal.Ref$IntRef b;

    public f(android.view.View p1, kotlin.jvm.internal.Ref$IntRef p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onAnimationCancel(android.animation.Animator p2)
    {
        kotlin.jvm.internal.i.e(p2, "animation");
        super.onAnimationCancel(p2);
        int v0_1 = this.a;
        v0_1.setVisibility(8);
        v0_1.getLayoutParams().height = -2;
        return;
    }

    public final void onAnimationEnd(android.animation.Animator p3)
    {
        kotlin.jvm.internal.i.e(p3, "animation");
        super.onAnimationEnd(p3);
        int v0_2 = this.a;
        v0_2.setVisibility(8);
        android.view.ViewGroup$LayoutParams v3_4 = v0_2.getLayoutParams();
        kotlin.jvm.internal.i.c(v3_4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((android.widget.LinearLayout$LayoutParams) v3_4).topMargin = this.b.element;
        v0_2.getLayoutParams().height = -2;
        return;
    }

    public final void onAnimationStart(android.animation.Animator p2)
    {
        kotlin.jvm.internal.i.e(p2, "animation");
        super.onAnimationStart(p2);
        android.view.View v0_1 = this.a;
        v0_1.setAlpha(1065353216);
        v0_1.setVisibility(0);
        return;
    }
}
