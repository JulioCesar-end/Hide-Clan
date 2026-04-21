package cn.xiaozhou233.orangex.ui.clickgui.utils;

public enum Easing {
    LINEAR {
        @Override
        public double apply(double t) {
            return t;
        }
    },
    EASE_IN_QUAD {
        @Override
        public double apply(double t) {
            return t * t;
        }
    },
    EASE_OUT_QUAD {
        @Override
        public double apply(double t) {
            return t * (2 - t);
        }
    },
    EASE_IN_OUT_QUAD {
        @Override
        public double apply(double t) {
            return t < 0.5 ? 2 * t * t : -1 + (4 - 2 * t) * t;
        }
    },
    EASE_IN_CUBIC {
        @Override
        public double apply(double t) {
            return t * t * t;
        }
    },
    EASE_OUT_CUBIC {
        @Override
        public double apply(double t) {
            return (--t) * t * t + 1;
        }
    },
    EASE_IN_OUT_CUBIC {
        @Override
        public double apply(double t) {
            return t < 0.5 ? 4 * t * t * t : (t - 1) * (2 * t - 2) * (2 * t - 2) + 1;
        }
    };

    public abstract double apply(double t);
}
