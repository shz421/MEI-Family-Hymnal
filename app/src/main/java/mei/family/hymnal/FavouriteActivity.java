package mei.family.hymnal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.WindowManager;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class FavouriteActivity extends AppCompatActivity {

    private final Intent go = new Intent();
    private final ArrayList<HashMap<String, Object>> datalist = new ArrayList<>();
    private LinearLayout linear1;
    private ListView listview1;
    private SharedPreferences MEI;

    @Override
    protected void onCreate(Bundle _savedInstanceState) {
        super.onCreate(_savedInstanceState);
        setContentView(R.layout.favourite);
        initialize(_savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        initializeLogic();
    }

    private void initialize(Bundle _savedInstanceState) {
        linear1 = findViewById(R.id.linear1);
        listview1 = findViewById(R.id.listview1);
        MEI = getSharedPreferences("MEI", Activity.MODE_PRIVATE);
    }

    private void initializeLogic() {
        _LoadFavorites();

        listview1.setAdapter(new Listview1Adapter(datalist));
        ((BaseAdapter) listview1.getAdapter()).notifyDataSetChanged();


        listview1.setVerticalScrollBarEnabled(false);
        listview1.setHorizontalScrollBarEnabled(false);
        listview1.setFastScrollEnabled(false);
        listview1.setOverScrollMode(View.OVER_SCROLL_NEVER);
        listview1.setDivider(null);
        listview1.setDividerHeight(0);
    }

    @Override
    protected void onResume() {
        super.onResume();

        _LoadFavorites();
        if (listview1.getAdapter() != null) {
            ((BaseAdapter) listview1.getAdapter()).notifyDataSetChanged();
        }
    }

    public void _LoadFavorites() {
        datalist.clear();

        SharedPreferences favorites = getSharedPreferences("FAVORITES", Activity.MODE_PRIVATE);
        java.util.Map<String, ?> allFavorites = favorites.getAll();


        for (java.util.Map.Entry<String, ?> entry : allFavorites.entrySet()) {
            try {
                String jsonString = entry.getValue().toString();
                JSONObject favSong = new JSONObject(jsonString);

                String key = favSong.getString("Key");
                String title = favSong.getString("Title");
                String body = favSong.getString("Body");


                HashMap<String, Object> data = new HashMap<>();
                data.put("Key", key);
                data.put("Title", title);
                data.put("Body", body);
                datalist.add(data);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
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

    @Deprecated
    public void showMessage(String _s) {
        Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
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
                _view = _inflater.inflate(R.layout.custom_fav, null);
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


            imageview2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    String songId = _data.get(_position).get("Title").toString();

                    SharedPreferences favorites = getSharedPreferences("FAVORITES", Activity.MODE_PRIVATE);
                    SharedPreferences.Editor editor = favorites.edit();
                    String favoriteKey = "fav_" + songId;


                    editor.remove(favoriteKey);
                    editor.apply();


                    _data.remove(_position);
                    notifyDataSetChanged();


                    Toast.makeText(getApplicationContext(), "Removed from favorites", Toast.LENGTH_SHORT).show();


                    ScaleAnimation scale = new ScaleAnimation(1f, 0.8f, 1f, 0.8f,
                            Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
                    scale.setDuration(200);
                    imageview2.startAnimation(scale);
                }
            });


            imageview2.setImageResource(R.drawable.favorite);
            imageview2.setColorFilter(Color.parseColor("#EF5350"));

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