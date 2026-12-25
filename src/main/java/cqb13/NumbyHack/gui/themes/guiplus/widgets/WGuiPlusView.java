package cqb13.NumbyHack.gui.themes.guiplus.widgets;

import meteordevelopment.meteorclient.gui.themes.meteor.widgets.WMeteorView;

public class WGuiPlusView extends WMeteorView {
    private double measuredHeight;

    @Override
    protected void onCalculateSize() {
        super.onCalculateSize();
        measuredHeight = height;
    }

    @Override
    public void calculateSize() {
        super.calculateSize();

        if (height > measuredHeight) {
            height = Math.floor(measuredHeight);
        }
    }
}
