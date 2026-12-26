package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorSimplex {
   private static int[][] grad3 = new int[][]{
      {1, 1, 0}, {-1, 1, 0}, {1, -1, 0}, {-1, -1, 0}, {1, 0, 1}, {-1, 0, 1}, {1, 0, -1}, {-1, 0, -1}, {0, 1, 1}, {0, -1, 1}, {0, 1, -1}, {0, -1, -1}
   };
   public static final double SQRT_3 = Math.sqrt(3.0);
   private int[] p = new int[512];
   public double xo;
   public double yo;
   public double zo;
   private static final double F2 = 0.5 * (SQRT_3 - 1.0);
   private static final double G2 = (3.0 - SQRT_3) / 6.0;

   public NoiseGeneratorSimplex() {
      this(new Random());
   }

   public NoiseGeneratorSimplex(Random random2) {
      this.xo = random2.nextDouble() * 256.0;
      this.yo = random2.nextDouble() * 256.0;
      this.zo = random2.nextDouble() * 256.0;
      int i = 0;

      while (i < 256) {
         this.p[i] = i++;
      }

      for (int j = 0; j < 256; j++) {
         int k = random2.nextInt(256 - j) + j;
         int l = this.p[j];
         this.p[j] = this.p[k];
         this.p[k] = l;
         this.p[j + 256] = this.p[j];
      }
   }

   private static int fastFloor(double d) {
      return d > 0.0 ? (int)d : (int)d - 1;
   }

   private static double dot(int[] ints, double d, double e) {
      return ints[0] * d + ints[1] * e;
   }

   public double getValue(double d, double e) {
      double d2 = 0.5 * (SQRT_3 - 1.0);
      double d3 = (d + e) * d2;
      int i = fastFloor(d + d3);
      int j = fastFloor(e + d3);
      double d4 = (3.0 - SQRT_3) / 6.0;
      double d5 = (i + j) * d4;
      double d6 = i - d5;
      double d7 = j - d5;
      double d8 = d - d6;
      double d9 = e - d7;
      byte b;
      byte b2;
      if (d8 > d9) {
         b = 1;
         b2 = 0;
      } else {
         b = 0;
         b2 = 1;
      }

      double d10 = d8 - b + d4;
      double d11 = d9 - b2 + d4;
      double d12 = d8 - 1.0 + 2.0 * d4;
      double d13 = d9 - 1.0 + 2.0 * d4;
      int k = i & 0xFF;
      int l = j & 0xFF;
      int m = this.p[k + this.p[l]] % 12;
      int n = this.p[k + b + this.p[l + b2]] % 12;
      int i2 = this.p[k + 1 + this.p[l + 1]] % 12;
      double d14 = 0.5 - d8 * d8 - d9 * d9;
      double d15;
      if (d14 < 0.0) {
         d15 = 0.0;
      } else {
         d14 *= d14;
         d15 = d14 * d14 * dot(grad3[m], d8, d9);
      }

      double d16 = 0.5 - d10 * d10 - d11 * d11;
      double d17;
      if (d16 < 0.0) {
         d17 = 0.0;
      } else {
         d16 *= d16;
         d17 = d16 * d16 * dot(grad3[n], d10, d11);
      }

      double d18 = 0.5 - d12 * d12 - d13 * d13;
      double d19;
      if (d18 < 0.0) {
         d19 = 0.0;
      } else {
         d18 *= d18;
         d19 = d18 * d18 * dot(grad3[i2], d12, d13);
      }

      return 70.0 * (d15 + d17 + d19);
   }

   public void add(double[] doubles, double d, double e, int i, int j, double d2, double d3, double d4) {
      int k = 0;

      for (int l = 0; l < j; l++) {
         double d5 = (e + l) * d3 + this.yo;

         for (int m = 0; m < i; m++) {
            double d6 = (d + m) * d2 + this.xo;
            double d7 = (d6 + d5) * F2;
            int n = fastFloor(d6 + d7);
            int i2 = fastFloor(d5 + d7);
            double d8 = (n + i2) * G2;
            double d9 = n - d8;
            double d10 = i2 - d8;
            double d11 = d6 - d9;
            double d12 = d5 - d10;
            byte b;
            byte b2;
            if (d11 > d12) {
               b = 1;
               b2 = 0;
            } else {
               b = 0;
               b2 = 1;
            }

            double d13 = d11 - b + G2;
            double d14 = d12 - b2 + G2;
            double d15 = d11 - 1.0 + 2.0 * G2;
            double d16 = d12 - 1.0 + 2.0 * G2;
            int i3 = n & 0xFF;
            int i4 = i2 & 0xFF;
            int i5 = this.p[i3 + this.p[i4]] % 12;
            int i6 = this.p[i3 + b + this.p[i4 + b2]] % 12;
            int i7 = this.p[i3 + 1 + this.p[i4 + 1]] % 12;
            double d17 = 0.5 - d11 * d11 - d12 * d12;
            double d18;
            if (d17 < 0.0) {
               d18 = 0.0;
            } else {
               d17 *= d17;
               d18 = d17 * d17 * dot(grad3[i5], d11, d12);
            }

            double d19 = 0.5 - d13 * d13 - d14 * d14;
            double d20;
            if (d19 < 0.0) {
               d20 = 0.0;
            } else {
               d19 *= d19;
               d20 = d19 * d19 * dot(grad3[i6], d13, d14);
            }

            double d21 = 0.5 - d15 * d15 - d16 * d16;
            double d22;
            if (d21 < 0.0) {
               d22 = 0.0;
            } else {
               d21 *= d21;
               d22 = d21 * d21 * dot(grad3[i7], d15, d16);
            }

            int i8 = k++;
            doubles[i8] += 70.0 * (d18 + d20 + d22) * d4;
         }
      }
   }
}
