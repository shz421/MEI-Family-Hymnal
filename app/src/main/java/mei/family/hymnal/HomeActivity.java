package mei.family.hymnal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TimerTask;

public class HomeActivity extends AppCompatActivity {

    private final ArrayList<HashMap<String, Object>> datalist = new ArrayList<>();
    private final Intent go = new Intent();
    private HashMap<String, Object> data = new HashMap<>();
    private LinearLayout linear_status_bar;
    private LinearLayout linear;
    private LinearLayout linear1;
    private TextView textview1;
    private LinearLayout linear7;
    private LinearLayout linear8;
    private ImageView ImageView2;
    private ImageView ImageView3;
    private LinearLayout linear_gone;
    private ListView listview1;
    private TimerTask t;
    private SharedPreferences MEI;

    @Override
    protected void onCreate(Bundle _savedInstanceState) {
        super.onCreate(_savedInstanceState);
        setContentView(R.layout.home);
        initialize(_savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        initializeLogic();
    }

    private void initialize(Bundle _savedInstanceState) {
        linear_status_bar = findViewById(R.id.linear_status_bar);
        linear = findViewById(R.id.linear);
        linear1 = findViewById(R.id.linear1);
        textview1 = findViewById(R.id.textview1);
        linear7 = findViewById(R.id.linear7);
        linear8 = findViewById(R.id.linear8);
        ImageView2 = findViewById(R.id.ImageView2);
        ImageView3 = findViewById(R.id.ImageView3);
        linear_gone = findViewById(R.id.linear_gone);
        listview1 = findViewById(R.id.listview1);
        MEI = getSharedPreferences("MEI", Activity.MODE_PRIVATE);

        linear7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
                ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
                fade_in.setDuration(300);
                fade_in.setFillAfter(true);
                linear7.startAnimation(fade_in);
                go.setClass(getApplicationContext(), SearchActivity.class);
                startActivity(go);
            }
        });

        linear8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
                ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
                fade_in.setDuration(300);
                fade_in.setFillAfter(true);
                linear8.startAnimation(fade_in);
                go.setClass(getApplicationContext(), FavouriteActivity.class);
                startActivity(go);
            }
        });

        ImageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View _view) {
                go.setClass(getApplicationContext(), SearchActivity.class);
                startActivity(go);
            }
        });
    }

    private void initializeLogic() {
        _setFullscreen();
        ImageView2.setColorFilter(Color.BLACK);
        ImageView3.setColorFilter(Color.BLACK);
        _advancedCorners(linear, "#EF5350", 0, 0, 30, 30);
        _advancedCorners(linear8, "#F8BBD0", 50, 50, 50, 50);
        _advancedCorners(linear7, "#F8BBD0", 50, 50, 50, 50);
        _GettingData();
        listview1.setAdapter(new Listview1Adapter(datalist));
        ((BaseAdapter) listview1.getAdapter()).notifyDataSetChanged();
        linear_gone.setVisibility(View.GONE);
        listview1.setVerticalScrollBarEnabled(false);
        listview1.setHorizontalScrollBarEnabled(false);
        listview1.setFastScrollEnabled(false);
        listview1.setOverScrollMode(View.OVER_SCROLL_NEVER);
        listview1.setDivider(null);
        listview1.setDividerHeight(0);
        if (MEI.getString("MEI", "").equals("Amiri")) {
            textview1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/zawgyi.ttf"), 1);
        } else {
            if (MEI.getString("MEI", "").equals("MEI")) {
                textview1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/unicode.ttf"), 1);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (listview1.getAdapter() != null) {
            ((BaseAdapter) listview1.getAdapter()).notifyDataSetChanged();
        }
    }

    @Override
    public void onBackPressed() {
        finishAffinity();
    }

    public void _advancedCorners(final View _view, final String _color, final double _n1, final double _n2, final double _n3, final double _n4) {
        android.graphics.drawable.GradientDrawable gd = new android.graphics.drawable.GradientDrawable();
        gd.setColor(Color.parseColor(_color));
        gd.setCornerRadii(new float[]{(int) _n1, (int) _n1, (int) _n2, (int) _n2, (int) _n4, (int) _n4, (int) _n3, (int) _n3});
        _view.setBackground(gd);
    }

    public void _setElevation(final View _v, final double _n) {
        _v.setElevation((float) _n);
    }

    public String _loadFromAsset() {
        String result = null;
        try {
            InputStream is = getAssets().open("mei_songs.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            result = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return result;
    }

    public void _GettingData() {
        try {
            JSONObject obj = new JSONObject(_loadFromAsset());
            JSONArray countryArray = obj.getJSONArray("mei_songs");

            for (int i = 0; i < countryArray.length(); i++) {
                try {
                    JSONObject userDetail = countryArray.getJSONObject(i);
                    String Title = userDetail.getString("Title");
                    String Body = userDetail.getString("Body");
                    String Key = userDetail.getString("Key");
                    _AddingJsonToList(Key, Title, Body);
                } catch (Exception e) {

                }
            }
        } catch (Exception e) {

        }
    }

    public void _setFullscreen() {
        try {
            Window w = this.getWindow();

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                w.getAttributes().layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
            }

            w.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            w.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            w.setStatusBarColor(Color.TRANSPARENT);

            w.getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void _AddingJsonToList(final String _Key, final String _Title, final String _Body) {
        data = new HashMap<>();
        data.put("Key", _Key);
        data.put("Title", _Title);
        data.put("Body", _Body);
        datalist.add(data);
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

    public class Listview1Adapter extends BaseAdapter {

        ArrayList<HashMap<String, Object>> _data;

        public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
            _data = _arr;
        }

        @Override
        public int getCount() {
            return _data.size();
        }

        @Override
        public HashMap<String, Object> getItem(int _index) {
            return _data.get(_index);
        }

        @Override
        public long getItemId(int _index) {
            return _index;
        }

        @Override
        public View getView(final int _position, View _v, ViewGroup _container) {
            LayoutInflater _inflater = getLayoutInflater();
            View _view = _v;
            if (_view == null) {
                _view = _inflater.inflate(R.layout.songs, null);
            }

            final LinearLayout linear1 = _view.findViewById(R.id.linear1);
            final TextView title = _view.findViewById(R.id.title);
            final LinearLayout linear7 = _view.findViewById(R.id.linear7);
            final ImageView imageview2 = _view.findViewById(R.id.imageview2);

            _advancedCorners(linear1, "#FFFFFF", 10, 10, 10, 10);
            ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
            fade_in.setDuration(300);
            fade_in.setFillAfter(true);
            linear1.startAnimation(fade_in);

            title.setText(_data.get(_position).get("Title").toString());
            title.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/unicode.ttf"), 0);

            linear1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View _view) {
                    ScaleAnimation fade_in = new ScaleAnimation(0.9f, 1f, 0.9f, 1f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.7f);
                    fade_in.setDuration(300);
                    fade_in.setFillAfter(true);
                    linear1.startAnimation(fade_in);
                    go.setClass(getApplicationContext(), SongActivity.class);
                    go.putExtra("title", _data.get(_position).get("Title").toString());
                    go.putExtra("body", _data.get(_position).get("Body").toString());
                    go.putExtra("key", _data.get(_position).get("Key").toString());
                    startActivity(go);
                }
            });


            SharedPreferences favorites = getSharedPreferences("FAVORITES", Activity.MODE_PRIVATE);
            String songId = _data.get(_position).get("Title").toString();
            String favoriteKey = "fav_" + songId;
            boolean isFavorite = favorites.contains(favoriteKey);


            imageview2.setImageResource(R.drawable.favorite);
            if (isFavorite) {
                imageview2.setColorFilter(Color.parseColor("#EF5350"));
            } else {
                imageview2.setColorFilter(Color.parseColor("#757575"));
            }

            imageview2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String songId = _data.get(_position).get("Title").toString();
                    String songTitle = _data.get(_position).get("Title").toString();
                    String songBody = _data.get(_position).get("Body").toString();
                    String songKey = _data.get(_position).get("Key").toString();

                    SharedPreferences favorites = getSharedPreferences("FAVORITES", Activity.MODE_PRIVATE);
                    SharedPreferences.Editor editor = favorites.edit();
                    String favoriteKey = "fav_" + songId;

                    boolean isFavorite = favorites.contains(favoriteKey);

                    if (isFavorite) {

                        editor.remove(favoriteKey);
                        editor.apply();

                        imageview2.setColorFilter(Color.parseColor("#757575"));
                        android.widget.Toast.makeText(getApplicationContext(), "Removed from favorites", android.widget.Toast.LENGTH_SHORT).show();
                    } else {

                        try {
                            JSONObject favSong = new JSONObject();
                            favSong.put("Key", songKey);
                            favSong.put("Title", songTitle);
                            favSong.put("Body", songBody);

                            editor.putString(favoriteKey, favSong.toString());
                            editor.apply();

                            imageview2.setColorFilter(Color.parseColor("#EF5350"));
                            android.widget.Toast.makeText(getApplicationContext(), "Added to favorites", android.widget.Toast.LENGTH_SHORT).show();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }


                    ScaleAnimation scale = new ScaleAnimation(1f, 1.3f, 1f, 1.3f,
                            Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
                    scale.setDuration(200);
                    scale.setRepeatCount(1);
                    scale.setRepeatMode(Animation.REVERSE);
                    imageview2.startAnimation(scale);
                }
            });

            _setElevation(linear1, 5);

            if (MEI.getString("MEI", "").equals("Amiri")) {
                title.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/zawgyi.ttf"), 0);
            } else {
                if (MEI.getString("MEI", "").equals("MEI")) {
                    title.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/unicode.ttf"), 0);
                }
            }

            return _view;
        }
    }
}