package com.praktikum.myfirstandroid;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

public class ImageAdapter extends BaseAdapter {
    private final Context mContext;
    public Integer[] mThumbIds = {
        R.drawable.pic_1, R.drawable.pic_2, R.drawable.pic_3, R.drawable.pic_4, R.drawable.pic_5, R.drawable.pic_6, R.drawable.pic_7, R.drawable.pic_8, R.drawable.pic_9, R.drawable.pic_10, R.drawable.pic_12, R.drawable.pic_13, R.drawable.pic_14, R.drawable.pic_15
    };
    public ImageAdapter(Context c) { mContext = c; }
    @Override public int getCount() { return mThumbIds.length; }
    @Override public Object getItem(int position) { return mThumbIds[position]; }
    @Override public long getItemId(int position) { return position; }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView image;
        if (convertView == null) {
            image = new ImageView(mContext);
            int size = (int) (90 * mContext.getResources().getDisplayMetrics().density);
            image.setLayoutParams(new GridView.LayoutParams(size, size));
            image.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            image = (ImageView) convertView;
        }
        image.setImageResource(mThumbIds[position]);
        return image;
    }
}
