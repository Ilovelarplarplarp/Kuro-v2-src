package kuro.render.draw;

public final class DrawComponent {
   public static final DrawComponent7 atJ = DrawComponent7.compute(
      "M14.5 17.5 3 6V3h3l11.5 11.5M13 19l6-6M16 16l4 4M19 21l2-2M14.5 6.5 18 3h3v3l-3.5 3.5M5 14l4 4M7 17l-3 3M3 19l2 2"
   );
   public static final DrawComponent7 atK = DrawComponent7.compute("M12.8 19.6A2 2 0 1 0 14 16H2M17.5 8a2.5 2.5 0 1 1 2 4H2M9.8 4.4A2 2 0 1 1 11 8H2");
   public static final DrawComponent7 atL = DrawComponent7.compute("M2 12s3.5-7 10-7 10 7 10 7-3.5 7-10 7S2 12 2 12Z").compute(12.0, 12.0, 3.0);
   public static final DrawComponent7 atM = DrawComponent7.compute("M21 8 12 3 3 8v8l9 5 9-5ZM3 8l9 5 9-5M12 13v8");
   public static final DrawComponent7 atN = DrawComponent7.compute("M8.3 10a.7.7 0 0 1-.63-1.08L11.4 3a.7.7 0 0 1 1.2-.04L16.3 8.9a.7.7 0 0 1-.57 1.1Z")
      .compute(3.0, 14.0, 7.0, 7.0, 1.0)
      .compute(17.5, 17.5, 3.5);
   public static final DrawComponent7 atO = new DrawComponent7().compute(3.0, 3.0, 18.0, 18.0, 2.0).computeAlt("M3 9h18M9 21V9");
   public static final DrawComponent7 atP = DrawComponent7.compute("m6 9 6 6 6-6");
   public static final DrawComponent7 atQ = DrawComponent7.compute("m18 15-6-6-6 6");
   public static final DrawComponent7 atR = DrawComponent7.compute("M20 6 9 17l-5-5");
   public static final DrawComponent7 atS = DrawComponent7.compute("M3 12a9 9 0 1 0 9-9 9.75 9.75 0 0 0-6.74 2.74L3 8M3 3v5h5");
   public static final DrawComponent7 atT = DrawComponent7.compute(
      "M4 20h16a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-7.9a2 2 0 0 1-1.7-.9l-.8-1.2A2 2 0 0 0 7.9 3H4a2 2 0 0 0-2 2v13a2 2 0 0 0 2 2Z"
   );
   public static final DrawComponent7 atU = DrawComponent7.compute("M5 12h14");
   public static final DrawComponent7 atV = DrawComponent7.compute("M5 5h14v14H5z");
   public static final DrawComponent7 atW = DrawComponent7.compute("M6 6l12 12M18 6 6 18");
   public static final DrawComponent7 atX = new DrawComponent7().compute(11.0, 11.0, 7.0).computeAlt("m21 21-4.3-4.3");
   public static final DrawComponent7 atY = DrawComponent7.compute("M2.5 6.2 4.9 8.6 9.6 3.6");
   public static final DrawComponent7 atZ = DrawComponent7.compute("M3 4h4.6v7.6L14.4 4h5.5l-7.6 8.3L20.5 24h-5.7l-5.5-7.7-1.7 1.9V24H3z");
   public static final DrawComponent7 aua = DrawComponent7.compute("M24.5 1.2v6.6M21.2 4.5h6.6");
   public static final DrawComponent7 aub = new DrawComponent7().compute(12.0, 12.0, 9.0).compute(12.0, 12.0, 3.0);
   public static final DrawComponent7 auc = DrawComponent7.compute(
      "M4 14a1 1 0 0 1-.78-1.63l9.9-10.2a.5.5 0 0 1 .86.46l-1.92 6.02A1 1 0 0 0 13 10h7a1 1 0 0 1 .78 1.63l-9.9 10.2a.5.5 0 0 1-.86-.46l1.92-6.02A1 1 0 0 0 11 14z"
   );
   public static final DrawComponent7 aud = new DrawComponent7().compute(2.0, 3.0, 20.0, 14.0, 2.0).computeAlt("M8 21h8M12 17v4");
   public static final DrawComponent7 aue = DrawComponent7.compute("M12 5v14M5 12h14");
   public static final DrawComponent7 auf = DrawComponent7.compute("M3 6h18M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6M8 6V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2");
   public static final DrawComponent7 aug = DrawComponent7.compute("M12 3v12M7 10l5 5 5-5M5 21h14");

   public static DrawComponent7 compute(String string) {
      return switch (string) {
         case "combat" -> atJ;
         case "movement" -> atK;
         case "render" -> atL;
         case "world" -> atM;
         case "misc" -> atN;
         default -> atO;
      };
   }
}
