package mei.family.hymnal;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Random;

public class SongActivity extends AppCompatActivity {

    private FloatingActionButton _fab;
    private double zoom = 0;
    private double search = 0;
    private String a = "";
    private String b = "";
    private String FONT = "";

    private LinearLayout linear_status_bar;
    private ScrollView vscroll1;
    private LinearLayout linear6;
    private TextView textview1;
    private TextView textview_key;
    private TextView textview2;

    private SharedPreferences color;
    private SharedPreferences background;
    private SharedPreferences Mei;
    private final Intent i = new Intent();
    private LinearLayout linFab1, linFab2, linFab3;
    private TextView textFab1, textFab2, textFab3;
    private ImageView imgFab1, imgFab2, imgFab3;


    @Override
    protected void onCreate(Bundle _savedInstanceState) {
        super.onCreate(_savedInstanceState);
        setContentView(R.layout.song);
        initialize(_savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        initializeLogic();
    }

    private void initialize(Bundle _savedInstanceState) {
        _fab = findViewById(R.id._fab);
        linear_status_bar = findViewById(R.id.linear_status_bar);
        vscroll1 = findViewById(R.id.vscroll1);
        linear6 = findViewById(R.id.linear6);
        textview1 = findViewById(R.id.textview1);
        textview_key = findViewById(R.id.textview_key);
        textview2 = findViewById(R.id.textview2);
        color = getSharedPreferences("color", Activity.MODE_PRIVATE);
        background = getSharedPreferences("background", Activity.MODE_PRIVATE);
        Mei = getSharedPreferences("MEI", Activity.MODE_PRIVATE);

        textview1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {

            }
        });

        _fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
                ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
                fade_in.setDuration(300);
                fade_in.setFillAfter(true);
                _fab.startAnimation(fade_in);
                _showCustom(_fab.getRotation() == 0);
            }
        });
    }

    private void initializeLogic() {
        Window w = SongActivity.this.getWindow();
        w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        w.setStatusBarColor(Color.parseColor("#FFFFFF"));
        vscroll1.setHorizontalScrollBarEnabled(false);
        vscroll1.setVerticalScrollBarEnabled(false);
        vscroll1.setOverScrollMode(ScrollView.OVER_SCROLL_NEVER);
        textview1.setText(getIntent().getStringExtra("title"));
        textview2.setText(getIntent().getStringExtra("body"));
        textview_key.setText(getIntent().getStringExtra("key"));
        zoom = 15;
        search = 0;

        _Fabs_Settings();
        _font();
        if (Mei.getString("MEI", "").equals("Amiri")) {

        } else {
            if (Mei.getString("MEI", "").equals("MEI")) {

            }
        }
        _text_color();
        if (color.getString("MEI", "").equals("blue")) {

        } else {
            if (color.getString("MEI", "").equals("red")) {

            }
            if (color.getString("MEI", "").equals("green")) {

            }
            if (color.getString("MEI", "").equals("white")) {

            }
        }
        _background_color();
        if (background.getString("MEI", "").equals("brown")) {

        } else {
            if (background.getString("MEI", "").equals("black")) {

            }
            if (background.getString("MEI", "").equals("white")) {

            }
            if (background.getString("MEI", "").equals("purple")) {

            }
        }

        final ObjectAnimator animator = ObjectAnimator.ofInt(_fab, "backgroundTint", Color.rgb(0, 121, 107), Color.rgb(103, 58, 183));
        animator.setDuration(2000L);
        animator.setEvaluator(new ArgbEvaluator());
        animator.setInterpolator(new DecelerateInterpolator(2));
        animator.addUpdateListener(new ObjectAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                int animatedValue = (int) animation.getAnimatedValue();
                _fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(animatedValue));
            }
        });
        animator.start();
    }

    @Override
    public void onResume() {
        super.onResume();

        _font();
        _text_color();
        _background_color();
    }

    @Override
    public void onBackPressed() {
        i.setClass(getApplicationContext(), HomeActivity.class);
        startActivity(i);
    }

    public void _advancedCorners(final View _view, final String _color, final double _n1, final double _n2, final double _n3, final double _n4) {
        android.graphics.drawable.GradientDrawable gd = new android.graphics.drawable.GradientDrawable();
        gd.setColor(Color.parseColor(_color));

        gd.setCornerRadii(new float[]{(int) _n1, (int) _n1, (int) _n2, (int) _n2, (int) _n4, (int) _n4, (int) _n3, (int) _n3});

        _view.setBackground(gd);
    }


    public void _showCustom(final boolean _show) {
        _fab.clearAnimation();
        linFab1.clearAnimation();
        linFab2.clearAnimation();
        linFab3.clearAnimation();
        if (_show) {
            _fab.animate().setDuration(100).rotation(45);
            linFab1.setVisibility(View.VISIBLE);
            linFab2.setVisibility(View.VISIBLE);
            linFab3.setVisibility(View.VISIBLE);
            linFab1.animate().setDuration(100).alpha(1f).translationY(0).withEndAction(new Runnable() {
                @Override
                public void run() {

                    linFab2.animate().setDuration(100).alpha(1f).translationY(0).withEndAction(new Runnable() {
                        @Override
                        public void run() {

                            linFab3.animate().setDuration(100).alpha(1f).translationY(0);

                        }
                    });

                }
            });
        } else {
            _fab.animate().setDuration(100).rotation(0);
            linFab3.animate().setDuration(100).alpha(0).translationY(getDip(50)).withEndAction(new Runnable() {
                @Override
                public void run() {

                    linFab2.animate().setDuration(100).alpha(0).translationY(getDip(50)).withEndAction(new Runnable() {
                        @Override
                        public void run() {

                            linFab1.animate().setDuration(100).alpha(0).translationY(getDip(50)).withEndAction(new Runnable() {
                                @Override
                                public void run() {

                                    linFab1.setVisibility(View.GONE);
                                    linFab2.setVisibility(View.GONE);
                                    linFab3.setVisibility(View.GONE);

                                }
                            });

                        }
                    });

                }
            });
        }
    }

    public void _removeView(final View _view) {
        if (_view.getParent() != null) ((ViewGroup) _view.getParent()).removeView(_view);
    }

    public void _Fabs_Settings() {
        View cv = getLayoutInflater().inflate(R.layout.custom_fabs_view, null);
        linFab1 = cv.findViewById(R.id.lin1);
        linFab2 = cv.findViewById(R.id.lin2);
        linFab3 = cv.findViewById(R.id.lin3);

        textFab1 = cv.findViewById(R.id.textview1);
        textFab2 = cv.findViewById(R.id.textview2);
        textFab3 = cv.findViewById(R.id.textview3);

        imgFab1 = cv.findViewById(R.id.imageview1);
        imgFab2 = cv.findViewById(R.id.imageview2);
        imgFab3 = cv.findViewById(R.id.imageview3);
        final LinearLayout l1 = cv.findViewById(R.id.linear1);

        _removeView(l1);
        ((ViewGroup) _fab.getParent()).addView(l1);
        _setup(textFab1, "#FFFFFF");
        _setup(textFab2, "#FFFFFF");
        _setup(textFab3, "#FFFFFF");

        _setup(imgFab1, "#FFFFFF");
        _setup(imgFab2, "#FFFFFF");
        _setup(imgFab3, "#FFFFFF");

        textFab1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
        textFab2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
        textFab3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
        textFab1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final BottomSheetDialog bottomSheetDialog =
                        new BottomSheetDialog(SongActivity.this, R.style.TransparentBottomSheetDialogTheme);


                bottomSheetDialog.setOnShowListener(dialog -> {
                    BottomSheetDialog d = (BottomSheetDialog) dialog;
                    FrameLayout bottomSheet = d.findViewById(com.google.android.material.R.id.design_bottom_sheet);
                    if (bottomSheet != null) {
                        bottomSheet.setBackground(null);
                    }
                });


                View bottomSheetView;
                bottomSheetView = getLayoutInflater().inflate(R.layout.settings, null);
                bottomSheetView.setBackgroundColor(Color.TRANSPARENT);
                bottomSheetDialog.setContentView(bottomSheetView);

                bottomSheetDialog.show();



                TextView t1 = bottomSheetView.findViewById(R.id.t1);
                TextView t2 = bottomSheetView.findViewById(R.id.t2);
                TextView t3 = bottomSheetView.findViewById(R.id.t3);
                TextView t4 = bottomSheetView.findViewById(R.id.t4);
                TextView text1 = bottomSheetView.findViewById(R.id.text1);
                TextView text4 = bottomSheetView.findViewById(R.id.text4);
                TextView bzin = bottomSheetView.findViewById(R.id.bzin);
                TextView bzout = bottomSheetView.findViewById(R.id.bzout);
                LinearLayout bg = bottomSheetView.findViewById(R.id.bg);
                LinearLayout bg2 = bottomSheetView.findViewById(R.id.bg2);

                LinearLayout bg3 = bottomSheetView.findViewById(R.id.bg3);
                LinearLayout bg4 = bottomSheetView.findViewById(R.id.bg4);
                LinearLayout color1 = bottomSheetView.findViewById(R.id.color1);
                LinearLayout color2 = bottomSheetView.findViewById(R.id.color2);
                LinearLayout color3 = bottomSheetView.findViewById(R.id.color3);
                LinearLayout color4 = bottomSheetView.findViewById(R.id.color4);
                LinearLayout color5 = bottomSheetView.findViewById(R.id.color5);
                LinearLayout back1 = bottomSheetView.findViewById(R.id.back1);
                LinearLayout back2 = bottomSheetView.findViewById(R.id.back2);
                LinearLayout back3 = bottomSheetView.findViewById(R.id.back3);
                LinearLayout back4 = bottomSheetView.findViewById(R.id.back4);
                LinearLayout back5 = bottomSheetView.findViewById(R.id.back5);
                LinearLayout font1 = bottomSheetView.findViewById(R.id.font1);
                LinearLayout font4 = bottomSheetView.findViewById(R.id.font4);
                LinearLayout all = bottomSheetView.findViewById(R.id.all);

                _advancedCorners(bzout, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(bzin, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(bg, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(bg2, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(bg3, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(bg4, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(color1, "#2ab51d", 30, 30, 30, 30);
                _advancedCorners(color2, "#5A422A", 30, 30, 30, 30);
                _advancedCorners(color3, "#F44336", 30, 30, 30, 30);
                _advancedCorners(color4, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(color5, "#000000", 30, 30, 30, 30);
                _advancedCorners(back1, "#795548", 30, 30, 30, 30);
                _advancedCorners(back2, "#000000", 30, 30, 30, 30);
                _advancedCorners(back3, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(back5, "#2196F3", 30, 30, 30, 30);
                back4.setBackground(new GradientDrawable() {
                    public GradientDrawable getIns(int a, int b, int c, int d) {
                        this.setCornerRadius(a);
                        this.setStroke(b, c);
                        this.setColor(d);
                        return this;
                    }
                }.getIns((int) 30, (int) 1, 0xFFFFFFFF, 0xFF673AB7));
                _advancedCorners(font1, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(font4, "#FFFFFF", 30, 30, 30, 30);
                t1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                bzin.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                bzout.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                text1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                text4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t1.setText("Text Size");
                t2.setText("Text Color Selection");
                t3.setText("Background Color Selection");
                t4.setText("Text Font Selection");
                color1.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "blue").commit();
                        _text_color();
                    }
                });
                color2.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "green").commit();
                        _text_color();
                    }
                });
                color3.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "red").commit();
                        _text_color();
                    }
                });
                color4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "white").commit();
                        _text_color();
                    }
                });
                color5.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "black").commit();
                        _text_color();
                    }
                });
                back1.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "brown").commit();
                        _background_color();
                    }
                });
                back2.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "black").commit();
                        _background_color();
                    }
                });
                back3.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "white").commit();
                        _background_color();
                    }
                });
                back4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "purple").commit();
                        _background_color();
                    }
                });
                back5.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "Blue").commit();
                        _background_color();
                    }
                });
                text1.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        Mei.edit().putString("MEI", "Amiri").commit();
                        _font();
                    }
                });
                text4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        Mei.edit().putString("MEI", "MEI").commit();
                        _font();
                    }
                });
                bzin.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        if (zoom < 35) {
                            zoom++;
                            textview2.setTextSize((float) zoom);
                            textview1.setTextSize((float) zoom);
                            textview_key.setTextSize((float) zoom);
                        } else {
                            showMessage(getApplicationContext(), "bigger size");
                        }
                    }
                });
                bzout.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        if (zoom > 14) {
                            zoom--;
                            textview2.setTextSize((float) zoom);
                            textview1.setTextSize((float) zoom);
                            textview_key.setTextSize((float) zoom);
                        } else {
                            showMessage(getApplicationContext(), "smallest size");
                        }
                    }
                });
                bottomSheetDialog.setCancelable(true);
                bottomSheetDialog.show();
                _showCustom(false);
            }
        });
        imgFab1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final BottomSheetDialog bottomSheetDialog =
                        new BottomSheetDialog(SongActivity.this, R.style.TransparentBottomSheetDialogTheme);


                bottomSheetDialog.setOnShowListener(dialog -> {
                    BottomSheetDialog d = (BottomSheetDialog) dialog;
                    FrameLayout bottomSheet = d.findViewById(com.google.android.material.R.id.design_bottom_sheet);
                    if (bottomSheet != null) {
                        bottomSheet.setBackground(null);
                    }
                });

                View bottomSheetView;
                bottomSheetView = getLayoutInflater().inflate(R.layout.settings, null);
                bottomSheetView.setBackgroundColor(Color.TRANSPARENT);
                bottomSheetDialog.setContentView(bottomSheetView);
                bottomSheetDialog.show();


                TextView t1 = bottomSheetView.findViewById(R.id.t1);

                TextView t2 = bottomSheetView.findViewById(R.id.t2);

                TextView t3 = bottomSheetView.findViewById(R.id.t3);

                TextView t4 = bottomSheetView.findViewById(R.id.t4);

                TextView text1 = bottomSheetView.findViewById(R.id.text1);

                TextView text4 = bottomSheetView.findViewById(R.id.text4);

                TextView bzin = bottomSheetView.findViewById(R.id.bzin);

                TextView bzout = bottomSheetView.findViewById(R.id.bzout);

                LinearLayout bg = bottomSheetView.findViewById(R.id.bg);

                LinearLayout bg2 = bottomSheetView.findViewById(R.id.bg2);

                LinearLayout bg3 = bottomSheetView.findViewById(R.id.bg3);

                LinearLayout bg4 = bottomSheetView.findViewById(R.id.bg4);

                LinearLayout color1 = bottomSheetView.findViewById(R.id.color1);

                LinearLayout color2 = bottomSheetView.findViewById(R.id.color2);

                LinearLayout color3 = bottomSheetView.findViewById(R.id.color3);

                LinearLayout color4 = bottomSheetView.findViewById(R.id.color4);

                LinearLayout color5 = bottomSheetView.findViewById(R.id.color5);

                LinearLayout back1 = bottomSheetView.findViewById(R.id.back1);

                LinearLayout back2 = bottomSheetView.findViewById(R.id.back2);

                LinearLayout back3 = bottomSheetView.findViewById(R.id.back3);

                LinearLayout back4 = bottomSheetView.findViewById(R.id.back4);

                LinearLayout back5 = bottomSheetView.findViewById(R.id.back5);

                LinearLayout font1 = bottomSheetView.findViewById(R.id.font1);

                LinearLayout font4 = bottomSheetView.findViewById(R.id.font4);

                LinearLayout all = bottomSheetView.findViewById(R.id.all);
                _advancedCorners(bzout, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(bzin, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(bg, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(bg2, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(bg3, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(bg4, "#42a7b9", 30, 30, 30, 30);
                _advancedCorners(color1, "#2ab51d", 30, 30, 30, 30);
                _advancedCorners(color2, "#5A422A", 30, 30, 30, 30);
                _advancedCorners(color3, "#F44336", 30, 30, 30, 30);
                _advancedCorners(color4, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(color5, "#000000", 30, 30, 30, 30);
                _advancedCorners(back1, "#E9D8BA", 30, 30, 30, 30);
                _advancedCorners(back2, "#000000", 30, 30, 30, 30);
                _advancedCorners(back3, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(back4, "#000000", 30, 30, 30, 30);
                _advancedCorners(back5, "#2196F3", 30, 30, 30, 30);
                back4.setBackground(new GradientDrawable() {
                    public GradientDrawable getIns(int a, int b, int c, int d) {
                        this.setCornerRadius(a);
                        this.setStroke(b, c);
                        this.setColor(d);
                        return this;
                    }
                }.getIns((int) 30, (int) 1, 0xFFFFFFFF, 0xFF673AB7));
                _advancedCorners(font1, "#FFFFFF", 30, 30, 30, 30);
                _advancedCorners(font4, "#FFFFFF", 30, 30, 30, 30);
                t1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                bzin.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                bzout.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                text1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                text4.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/mue.ttf"), 1);
                t1.setText("Text Size");
                t2.setText("Text Color Selection");
                t3.setText("Background Color Selection");
                t4.setText("Text Font Selection");
                color1.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "blue").commit();
                        _text_color();
                    }
                });
                color2.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "green").commit();
                        _text_color();
                    }
                });
                color3.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "red").commit();
                        _text_color();
                    }
                });
                color4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "white").commit();
                        _text_color();
                    }
                });
                color5.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        color.edit().putString("MEI", "black").commit();
                        _text_color();
                    }
                });
                back1.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "brown").commit();
                        _background_color();
                    }
                });
                back2.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "black").commit();
                        _background_color();
                    }
                });
                back3.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "white").commit();
                        _background_color();
                    }
                });
                back4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "purple").commit();
                        _background_color();
                    }
                });
                back5.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        background.edit().putString("MEI", "Blue").commit();
                        _background_color();
                    }
                });
                text1.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        Mei.edit().putString("MEI", "Amiri").commit();
                        _font();
                    }
                });
                text4.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        Mei.edit().putString("MEI", "MEI").commit();
                        _font();
                    }
                });
                bzin.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        if (zoom < 35) {
                            zoom++;
                            textview2.setTextSize((float) zoom);
                            textview_key.setTextSize((float) zoom);
                            textview1.setTextSize((float) zoom);
                        } else {
                            showMessage(getApplicationContext(), "bigger size");
                        }
                    }
                });
                bzout.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        if (zoom > 14) {
                            zoom--;
                            textview2.setTextSize((float) zoom);
                        } else {
                            showMessage(getApplicationContext(), "smallest size");
                        }
                    }
                });
                bottomSheetDialog.setCancelable(true);
                bottomSheetDialog.show();
                _showCustom(false);
            }
        });
        textFab2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getApplicationContext();
                ((ClipboardManager) getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", textview1.getText().toString().concat(textview2.getText().toString())));
                showMessage(getApplicationContext(), "copied");
                _showCustom(false);
            }
        });
        imgFab2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getApplicationContext();
                ((ClipboardManager) getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", textview1.getText().toString().concat(textview2.getText().toString())));
                showMessage(getApplicationContext(), "copied");
                _showCustom(false);
            }
        });
        textFab3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                a = textview1.getText().toString();
                b = textview2.getText().toString();
                Intent i = new Intent(android.content.Intent.ACTION_SEND);
                i.setType("text/plain");
                i.putExtra(android.content.Intent.EXTRA_SUBJECT, a);
                i.putExtra(android.content.Intent.EXTRA_TEXT, b);
                startActivity(Intent.createChooser(i, "Share using"));
                _showCustom(false);
            }
        });
        imgFab3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                a = textview1.getText().toString();
                b = textview2.getText().toString();
                Intent i = new Intent(android.content.Intent.ACTION_SEND);
                i.setType("text/plain");
                i.putExtra(android.content.Intent.EXTRA_SUBJECT, a);
                i.putExtra(android.content.Intent.EXTRA_TEXT, b);
                startActivity(Intent.createChooser(i, "Share using"));
                _showCustom(false);
            }
        });
        linFab1.setTranslationY(getDip(50));
        linFab1.setAlpha(0);
        linFab2.setTranslationY(getDip(50));
        linFab2.setAlpha(0);
        linFab3.setTranslationY(getDip(50));
        linFab3.setAlpha(0);
    }

    public void _setup(final View _a, final String _b) {
        _setRipple(_a, _b, getDip(18), "#FFFFFF");
        _a.setElevation(4f);
    }

    public void _init() {
    }

    public void _font() {
        if (Mei.getString("MEI", "").equals("Amiri")) {
            textview1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/zawgyi.ttf"), 1);
            textview2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/zawgyi.ttf"), 0);
        } else {
            if (Mei.getString("MEI", "").equals("MEI")) {
                textview1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/unicode.ttf"), 1);
                textview2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/unicode.ttf"), 0);
            }
        }
    }

    public void _text_color() {
        if (color.getString("MEI", "").equals("blue")) {
            textview1.setTextColor(0xFF2ab51d);
            textview_key.setTextColor(0xFF2ab51d);
            textview2.setTextColor(0xFF2ab51d);
        } else {
            if (color.getString("MEI", "").equals("red")) {
                textview_key.setTextColor(0xFFF44336);
                textview1.setTextColor(0xFFF44336);
                textview2.setTextColor(0xFFF44336);
            }
            if (color.getString("MEI", "").equals("green")) {
                textview1.setTextColor(0xFF5A422A);
                textview_key.setTextColor(0xFF5A422A);
                textview2.setTextColor(0xFF5A422A);
            }
            if (color.getString("MEI", "").equals("white")) {
                textview1.setTextColor(0xFFFFFFFF);
                textview_key.setTextColor(0xFFFFFFFF);
                textview2.setTextColor(0xFFFFFFFF);
            }
            if (color.getString("MEI", "").equals("black")) {
                textview1.setTextColor(0xFF000000);
                textview_key.setTextColor(0xFF000000);
                textview2.setTextColor(0xFF000000);
            }
        }
    }

    public void _highlightSelected(final View _selected, final ArrayList<View> _allViews, final String _borderColor) {

        for (View view : _allViews) {
            if (view instanceof LinearLayout) {
                LinearLayout layout = (LinearLayout) view;
                GradientDrawable gd = (GradientDrawable) layout.getBackground();
                if (gd != null) {
                    gd.setStroke(0, Color.TRANSPARENT);
                }
            }
        }


        if (_selected instanceof LinearLayout) {
            LinearLayout layout = (LinearLayout) _selected;
            GradientDrawable gd = (GradientDrawable) layout.getBackground();
            if (gd != null) {

                gd.setStroke((int) getDip(3), Color.parseColor(_borderColor));
            }
        }
    }

    public void _background_color() {

        if (background.getString("MEI", "").equals("brown")) {
            Window w = SongActivity.this.getWindow();
            w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            w.setStatusBarColor(Color.parseColor("#795548"));
            _advancedCorners(vscroll1, "#795548", 0, 0, 0, 0);
            _advancedCorners(linear_status_bar, "#795548", 0, 0, 0, 0);
            final ObjectAnimator animator = ObjectAnimator.ofInt(_fab, "backgroundTint", Color.rgb(0, 121, 107), Color.rgb(121, 85, 72));
            animator.setDuration(2000L);
            animator.setEvaluator(new ArgbEvaluator());
            animator.setInterpolator(new DecelerateInterpolator(2));
            animator.addUpdateListener(new ObjectAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {
                    int animatedValue = (int) animation.getAnimatedValue();
                    _fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(animatedValue));
                }
            });
            animator.start();
        } else {
            if (background.getString("MEI", "").equals("black")) {
                Window w = SongActivity.this.getWindow();
                w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                w.setStatusBarColor(Color.parseColor("#000000"));
                _advancedCorners(vscroll1, "#000000", 0, 0, 0, 0);
                _advancedCorners(linear_status_bar, "#000000", 0, 0, 0, 0);
                final ObjectAnimator animator = ObjectAnimator.ofInt(_fab, "backgroundTint", Color.rgb(0, 121, 107), Color.rgb(96, 125, 139));
                animator.setDuration(2000L);
                animator.setEvaluator(new ArgbEvaluator());
                animator.setInterpolator(new DecelerateInterpolator(2));
                animator.addUpdateListener(new ObjectAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator animation) {
                        int animatedValue = (int) animation.getAnimatedValue();
                        _fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(animatedValue));
                    }
                });
                animator.start();
            }
            if (background.getString("MEI", "").equals("white")) {
                Window w = SongActivity.this.getWindow();
                w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                w.setStatusBarColor(Color.parseColor("#FFFFFF"));
                _advancedCorners(vscroll1, "#FFFFFF", 0, 0, 0, 0);
                _advancedCorners(linear_status_bar, "#FFFFFF", 0, 0, 0, 0);
                final ObjectAnimator animator = ObjectAnimator.ofInt(_fab, "backgroundTint", Color.rgb(0, 121, 107), Color.rgb(238, 238, 238));
                animator.setDuration(2000L);
                animator.setEvaluator(new ArgbEvaluator());
                animator.setInterpolator(new DecelerateInterpolator(2));
                animator.addUpdateListener(new ObjectAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator animation) {
                        int animatedValue = (int) animation.getAnimatedValue();
                        _fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(animatedValue));
                    }
                });
                animator.start();
            }
            if (background.getString("MEI", "").equals("purple")) {
                Window w = SongActivity.this.getWindow();
                w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                w.setStatusBarColor(Color.parseColor("#673AB7"));
                _advancedCorners(vscroll1, "#673AB7", 0, 0, 0, 0);
                _advancedCorners(linear_status_bar, "#673AB7", 0, 0, 0, 0);
                final ObjectAnimator animator = ObjectAnimator.ofInt(_fab, "backgroundTint", Color.rgb(0, 121, 107), Color.rgb(103, 58, 183));
                animator.setDuration(2000L);
                animator.setEvaluator(new ArgbEvaluator());
                animator.setInterpolator(new DecelerateInterpolator(2));
                animator.addUpdateListener(new ObjectAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator animation) {
                        int animatedValue = (int) animation.getAnimatedValue();
                        _fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(animatedValue));
                    }
                });
                animator.start();
            }
            if (background.getString("MEI", "").equals("Blue")) {
                Window w = SongActivity.this.getWindow();
                w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                w.setStatusBarColor(Color.parseColor("#2196F3"));
                _advancedCorners(vscroll1, "#2196F3", 0, 0, 0, 0);
                _advancedCorners(linear_status_bar, "#2196F3", 0, 0, 0, 0);
                final ObjectAnimator animator = ObjectAnimator.ofInt(_fab, "backgroundTint", Color.rgb(0, 121, 107), Color.rgb(103, 58, 183));
                animator.setDuration(2000L);
                animator.setEvaluator(new ArgbEvaluator());
                animator.setInterpolator(new DecelerateInterpolator(2));
                animator.addUpdateListener(new ObjectAnimator.AnimatorUpdateListener() {
                    @Override
                    public void onAnimationUpdate(ValueAnimator animation) {
                        int animatedValue = (int) animation.getAnimatedValue();
                        _fab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(animatedValue));
                    }
                });
                animator.start();
            }
        }
    }


    public void _setRipple(final View _a, final String _b, final double _c, final String _d) {
        android.graphics.drawable.GradientDrawable gd = new android.graphics.drawable.GradientDrawable();
        gd.setColor(Color.parseColor(_b));
        gd.setCornerRadius((float) _c);
        android.content.res.ColorStateList clrb = new android.content.res.ColorStateList(new int[][]{new int[]{}}, new int[]{Color.parseColor(_d)});
        android.graphics.drawable.RippleDrawable ripdrb = new android.graphics.drawable.RippleDrawable(clrb, gd, null);
        _a.setClickable(true);
        _a.setClipToOutline(true);
        _a.setBackground(ripdrb);
    }


    private void overrideFonts(final android.content.Context context, final View v) {

        try {
            Typeface typeace = Typeface.createFromAsset(getAssets(), FONT);

            if ((v instanceof ViewGroup)) {
                ViewGroup vg = (ViewGroup) v;
                for (int i = 0; i < vg.getChildCount(); i++) {
                    View child = vg.getChildAt(i);
                    overrideFonts(context, child);
                }
            } else {
                if ((v instanceof TextView)) {
                    ((TextView) v).setTypeface(typeace);
                } else {
                    if ((v instanceof EditText)) {
                        ((EditText) v).setTypeface(typeace);
                    } else {
                        if ((v instanceof Button)) {
                            ((Button) v).setTypeface(typeace);
                        }
                    }
                }
            }
        } catch (Exception e) {

        }

    }

    public void showMessage(Context context, String text) {
        Toast.makeText(context, text, Toast.LENGTH_SHORT).show();
    }

    @Deprecated
    public int getLocationX(View _v) {
        int[] _location = new int[2];
        _v.getLocationInWindow(_location);
        return _location[0];
    }

    @Deprecated
    public int getLocationY(View _v) {
        int[] _location = new int[2];
        _v.getLocationInWindow(_location);
        return _location[1];
    }

    @Deprecated
    public int getRandom(int _min, int _max) {
        Random random = new Random();
        return random.nextInt(_max - _min + 1) + _min;
    }

    @Deprecated
    public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
        ArrayList<Double> _result = new ArrayList<Double>();
        SparseBooleanArray _arr = _list.getCheckedItemPositions();
        for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
            if (_arr.valueAt(_iIdx))
                _result.add((double) _arr.keyAt(_iIdx));
        }
        return _result;
    }

    @Deprecated
    public float getDip(int _input) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
    }

    @Deprecated
    public int getDisplayWidthPixels() {
        return getResources().getDisplayMetrics().widthPixels;
    }

    @Deprecated
    public int getDisplayHeightPixels() {
        return getResources().getDisplayMetrics().heightPixels;
    }

}
