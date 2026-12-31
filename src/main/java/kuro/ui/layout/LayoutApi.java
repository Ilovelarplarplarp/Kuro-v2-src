package kuro.ui.layout;

@FunctionalInterface
public interface LayoutApi {
   LayoutApi PT = d -> d;
   LayoutApi PU = new LayoutComponent4(0.2, 0.8, 0.2, 1.0);
   LayoutApi PV = new LayoutComponent4(0.34, 1.45, 0.55, 1.0);
   LayoutApi PW = new LayoutComponent4(0.4, 0.0, 1.0, 1.0);
   LayoutApi PX = new LayoutComponent4(0.25, 0.1, 0.25, 1.0);
   LayoutApi PY = new LayoutComponent4(0.42, 0.0, 0.58, 1.0);
   LayoutApi PZ = d -> 1.0 - Math.pow(1.0 - d, 3.0);

   double apply(double d);
}
