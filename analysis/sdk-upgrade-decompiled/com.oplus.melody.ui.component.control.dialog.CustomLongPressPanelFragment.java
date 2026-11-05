package com.oplus.melody.ui.component.control.dialog;
public final class CustomLongPressPanelFragment extends com.coui.appcompat.panel.COUIPanelFragment {
    private com.oplus.melody.ui.component.control.CustomLongPressPreferenceFragment mCustomLongPressPreferenceFragment;
    private com.oplus.melody.ui.component.control.CustomNoisePreferenceFragment mCustomNoisePreferenceFragment;
    private com.oplus.melody.ui.component.control.EarControlViewModel mViewModel;
    private com.oplus.melody.ui.component.control.dialog.MultiSelectVO multiSelectVO;
    private android.widget.FrameLayout preferenceNoiseContainer;

    public CustomLongPressPanelFragment()
    {
        return;
    }

    public static sd.l o(com.oplus.melody.ui.component.control.dialog.CustomLongPressPanelFragment p0, Boolean p1)
    {
        sd.l v0_1 = p0.preferenceNoiseContainer;
        if (v0_1 != null) {
            int v1_2;
            if (!p1.booleanValue()) {
                v1_2 = 4;
            } else {
                v1_2 = 0;
            }
            v0_1.setVisibility(v1_2);
        }
        return sd.l.a;
    }

    public static void p(com.oplus.melody.ui.component.control.dialog.CustomLongPressPanelFragment p5, Integer p6, android.view.MenuItem p7)
    {
        String v7_1;
        kotlin.jvm.internal.i.e(p7, "it");
        String v7_2 = p5.mCustomLongPressPreferenceFragment;
        if (v7_2 == null) {
            v7_1 = 0;
        } else {
            String v7_3 = v7_2.t;
            if (v7_3 == null) {
            } else {
                java.util.List v1_4 = v7_3.c.size();
                int v2_0 = 0;
                while (v2_0 < v1_4) {
                    R9.d v3_0 = v7_3.h(v2_0);
                    kotlin.jvm.internal.i.c(v3_0, "null cannot be cast to non-null type com.oplus.melody.ui.widget.MelodyRadioPreference");
                    R9.d v3_1 = ((com.oplus.melody.ui.widget.MelodyRadioPreference) v3_0);
                    if (!v3_1.isChecked()) {
                        v2_0++;
                    } else {
                        v7_1 = v3_1.getKey();
                    }
                }
            }
        }
        java.util.List v1_0 = p5.multiSelectVO;
        if (v1_0 != null) {
            java.util.List v1_1 = v1_0.getEntries();
            if (v1_1 != null) {
                R9.d v3_2 = p5.mViewModel;
                if (v3_2 == null) {
                    kotlin.jvm.internal.i.j("mViewModel");
                    throw 0;
                } else {
                    R9.d v3_3 = v3_2.e;
                    kotlin.jvm.internal.i.d(v3_3, "getCurrentNoiseList(...)");
                    M8.b.a(new R9.d(td.q.z(v3_3, new com.oplus.melody.ui.component.control.dialog.CustomLongPressPanelFragment$a(v1_1)), new kotlin.Pair(p6, v7_1)));
                }
            }
        }
        com.coui.appcompat.panel.COUIBottomSheetDialogFragment v6_1 = p5.mViewModel;
        if (v6_1 == null) {
            kotlin.jvm.internal.i.j("mViewModel");
            throw 0;
        } else {
            v6_1.d = "";
            v6_1.e.clear();
            com.coui.appcompat.panel.COUIBottomSheetDialogFragment v6_3 = p5.getParentFragment();
            if ((v6_3 instanceof com.coui.appcompat.panel.COUIBottomSheetDialogFragment)) {
                ((com.coui.appcompat.panel.COUIBottomSheetDialogFragment) v6_3).dismiss();
            }
            p5.onDestroy();
            return;
        }
    }

    public static void r(com.oplus.melody.ui.component.control.dialog.CustomLongPressPanelFragment p1, android.view.MenuItem p2)
    {
        kotlin.jvm.internal.i.e(p2, "it");
        com.coui.appcompat.panel.COUIBottomSheetDialogFragment v2_4 = p1.mViewModel;
        if (v2_4 == null) {
            kotlin.jvm.internal.i.j("mViewModel");
            throw 0;
        } else {
            v2_4.d = "";
            v2_4.e.clear();
            com.coui.appcompat.panel.COUIBottomSheetDialogFragment v2_2 = p1.getParentFragment();
            if ((v2_2 instanceof com.coui.appcompat.panel.COUIBottomSheetDialogFragment)) {
                ((com.coui.appcompat.panel.COUIBottomSheetDialogFragment) v2_2).dismiss();
            }
            p1.onDestroy();
            return;
        }
    }

    public final void initView(android.view.View p11)
    {
        int v1_9;
        super.initView(p11);
        boolean v11_8 = android.view.LayoutInflater.from(this.getContext());
        int v0_11 = this.getContentView();
        kotlin.jvm.internal.i.c(v0_11, "null cannot be cast to non-null type android.view.ViewGroup");
        boolean v11_3 = v11_8.inflate(2131493194, ((android.view.ViewGroup) v0_11), 1);
        this.getDragView().setVisibility(4);
        this.preferenceNoiseContainer = ((android.widget.FrameLayout) v11_3.findViewById(2131297486));
        int v1_8 = this.getArguments();
        androidx.core.widget.b v4_1 = 0;
        if (v1_8 == 0) {
            v1_9 = 0;
        } else {
            v1_9 = ((com.oplus.melody.ui.component.control.dialog.MultiSelectVO) v1_8.getParcelable("route_value"));
        }
        if (v1_9 == 0) {
            v1_9 = 0;
        }
        int v1_12;
        this.multiSelectVO = v1_9;
        int v1_11 = this.getArguments();
        if (v1_11 == 0) {
            v1_12 = 0;
        } else {
            v1_12 = Integer.valueOf(v1_11.getInt("route_value2"));
        }
        int v5_4 = new android.os.Bundle();
        v5_4.putParcelable("route_value", this.multiSelectVO);
        int v3_8 = this.requireActivity();
        kotlin.jvm.internal.i.d(v3_8, "requireActivity(...)");
        R9.b v6_6 = v3_8.getViewModelStore();
        androidx.fragment.app.a v7_0 = v3_8.getDefaultViewModelProviderFactory();
        int v3_10 = A.b.b(Aa.A.b(v3_8, v6_6, "store", v7_0, "factory"), "defaultCreationExtras", v6_6, v7_0, Aa.A.b(v3_8, v6_6, "store", v7_0, "factory"));
        R9.b v6_8 = kotlin.jvm.internal.k.a(com.oplus.melody.ui.component.control.EarControlViewModel);
        androidx.fragment.app.a v7_1 = v6_8.a();
        if (v7_1 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        } else {
            int v3_3;
            int v3_12 = ((com.oplus.melody.ui.component.control.EarControlViewModel) v3_10.i(v6_8, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(v7_1)));
            this.mViewModel = v3_12;
            v3_12.f.e(this.requireActivity(), new com.oplus.melody.ui.component.control.dialog.CustomLongPressPanelFragment$b(new Aa.x(this, 10)));
            int v3_15 = new com.oplus.melody.ui.component.control.CustomLongPressPreferenceFragment();
            v3_15.setArguments(v5_4);
            this.mCustomLongPressPreferenceFragment = v3_15;
            R9.b v6_10 = this.getChildFragmentManager();
            v6_10.getClass();
            androidx.fragment.app.a v7_6 = new androidx.fragment.app.a(v6_10);
            v7_6.e(2131297488, v3_15, 0);
            v7_6.i();
            int v3_1 = new com.oplus.melody.ui.component.control.CustomNoisePreferenceFragment();
            v3_1.setArguments(v5_4);
            this.mCustomNoisePreferenceFragment = v3_1;
            int v5_0 = this.getChildFragmentManager();
            v5_0.getClass();
            R9.b v6_1 = new androidx.fragment.app.a(v5_0);
            v6_1.e(2131297486, v3_1, 0);
            v6_1.i();
            boolean v11_2 = ((com.oplus.melody.ui.widget.MelodyCompatToolbar) v11_3.findViewById(2131297818));
            int v0_1 = this.requireContext();
            int v3_2 = this.multiSelectVO;
            if (v3_2 == 0) {
                v3_3 = 0;
            } else {
                v3_3 = v3_2.getTitleResId();
            }
            v11_2.setTitle(v0_1.getString(v3_3));
            v11_2.setIsTitleCenterStyle(1);
            v11_2.inflateMenu(2131623952);
            int v0_4 = v11_2.getMenu();
            v0_4.findItem(2131296735).setOnMenuItemClickListener(new R9.b(this, v1_12));
            v0_4.findItem(2131296486).setOnMenuItemClickListener(new R9.c(this, 0));
            v11_2.setPadding(v11_2.getPaddingLeft(), 0, v11_2.getPaddingRight(), 0);
            boolean v11_4 = v11_2.getTitleView();
            if ((v11_4 instanceof android.widget.TextView)) {
                v4_1 = ((android.widget.TextView) v11_4);
            }
            if (v4_1 != null) {
                v4_1.setSingleLine(1);
                if (android.os.Build$VERSION.SDK_INT < 27) {
                    if ((v4_1 instanceof androidx.core.widget.b)) {
                        ((androidx.core.widget.b) v4_1).setAutoSizeTextTypeWithDefaults(1);
                    }
                } else {
                    androidx.core.widget.i$c.h(v4_1, 1);
                    return;
                }
            }
            return;
        }
    }

    public final void onStart()
    {
        super.onStart();
        int v0_0 = this.getActivity();
        if (v0_0 != 0) {
            android.view.View v1 = this.getView();
            if (v1 != null) {
                v1.setBackgroundColor(v0_0.getColor(2131101211));
            }
        }
        return;
    }
}
