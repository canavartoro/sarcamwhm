package com.uyumsoft.sarcamwhm.helper;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.airbnb.paris.Paris;
import com.uyumsoft.sarcamwhm.R;
import com.uyumsoft.sarcamwhm.interfaces.changePageListener;

import java.util.ArrayList;
import java.util.List;

public class LayoutAsTabPage {

    private List<TabpegeLayout> layoutList = null;
    private AppCompatActivity activity;
    private TabpegeLayout selectedItem;
    private changePageListener listener;

    public LayoutAsTabPage(AppCompatActivity context) {
        layoutList = new ArrayList<>();
        activity = context;
    }

    public TabpegeLayout getSelectedItem() {
        return selectedItem;
    }

    public void setChangePageListener(changePageListener l) {
        listener = l;
    }

    public void add(int buttonid, int layoutid) {
        TabpegeLayout tab = new TabpegeLayout();
        tab.setLayout(layoutid);
        tab.setButton(buttonid);
        add(tab);
    }

    public void add(TabpegeLayout tab) {
        if (tab == null) return;
        Button btn = activity.findViewById(tab.getButton());
        tab.setLayoutView(activity.findViewById(tab.getLayout()));
        btn.setTag(tab);
        btn.setOnClickListener(view -> {
            Button btn1 = (Button) view;
            if (btn1.getTag() != null) {
                selectedItem = (TabpegeLayout) btn1.getTag();
                if (selectedItem.getLayoutView().getVisibility() != View.VISIBLE) {
                    slideUp(selectedItem.getLayoutView());
                    Paris.styleBuilder(btn1)
                            .add(R.style.Widget_AppCompat_Button_Colored)
                            .apply();
                    for (int loop = 0; loop < layoutList.size(); loop++) {
                        if (layoutList.get(loop).getButton() != btn1.getId()) {
                            Paris.styleBuilder((Button) activity.findViewById(layoutList.get(loop).getButton()))
                                    .add(R.style.Widget_AppCompat_Button_Borderless_Colored)
                                    .apply();
                            slideDown(layoutList.get(loop).getLayoutView());
                        }
                    }
                }
                if (listener != null) listener.onchangePage(selectedItem);
            }
        });
        layoutList.add(tab);
    }

    public static void slideDown(final View view) {
        view.animate()
                .translationY(view.getHeight())
                .alpha(0.f)
                .setDuration(1000)
                .setListener(new AnimatorListenerAdapter() {
                    @Override
                    public void onAnimationEnd(Animator animation) {
                        // superfluous restoration
                        view.setVisibility(View.GONE);
                        view.setAlpha(1.f);
                        view.setTranslationY(0.f);
                    }
                });
    }

    public static void slideUp(final View view) {
        view.setVisibility(View.VISIBLE);
        view.setAlpha(0.f);
        if (view.getHeight() > 0) {
            view.setTranslationY(view.getHeight());
            view.animate()
                    .translationY(0)
                    .alpha(1.f)
                    .setDuration(1000)
                    .setListener(new AnimatorListenerAdapter() {
                        @Override
                        public void onAnimationEnd(Animator animation) {
                            view.setVisibility(View.VISIBLE);
                            view.setAlpha(1.f);
                        }
                    });
        } else {
            // wait till height is measured
            view.post(new Runnable() {
                @Override
                public void run() {
                    view.setTranslationY(view.getHeight());
                    view.animate()
                            .translationY(0)
                            .alpha(1.f)
                            .setDuration(1000)
                            .setListener(new AnimatorListenerAdapter() {
                                @Override
                                public void onAnimationEnd(Animator animation) {
                                    view.setVisibility(View.VISIBLE);
                                    view.setAlpha(1.f);
                                }
                            });
                }
            });
        }
    }





}
