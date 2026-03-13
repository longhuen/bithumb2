package com.google.zxing.pdf417.encoder;

import androidx.constraintlayout.core.motion.utils.w;
import androidx.core.app.C1607o;
import androidx.core.view.E;
import androidx.recyclerview.widget.o;
import com.ahnlab.v3mobileplus.interfaces.i;
import com.btckorea.bithumb.C5695u;
import com.btckorea.bithumb.native_.utils.G;
import com.google.firebase.database.core.ValidationPath;
import com.google.zxing.WriterException;
import org.spongycastle.crypto.tls.CipherSuite;
import org.spongycastle.math.Primes;
import v1.C8257e;

/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f104376a = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, 379}, new int[]{274, 562, 232, 755, 599, 524, 801, 132, 295, 116, 442, 428, 295, 42, CipherSuite.TLS_PSK_WITH_NULL_SHA256, 65}, new int[]{361, 575, 922, 525, CipherSuite.TLS_PSK_WITH_NULL_SHA256, 586, 640, 321, 536, 742, 677, 742, 687, 284, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 517, 273, 494, 263, 147, 593, com.google.logging.type.d.f102446t, 571, 320, 803, 133, 231, 390, 685, 330, 63, com.posicube.reader.d.f118729d0}, new int[]{539, w.c.f12828s, 6, 93, 862, 771, 453, 106, w.d.f12861y, 287, 107, 505, 733, 877, 381, w.d.f12836A, 723, 476, 462, CipherSuite.TLS_RSA_PSK_WITH_AES_128_GCM_SHA256, 430, w.d.f12860x, 858, 822, 543, 376, C1607o.f17911u, 400, 672, 762, 283, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA256, 440, 35, 519, 31, 460, 594, 225, 535, 517, 352, w.d.f12856t, 158, 651, 201, 488, w.e.f12871i, 648, 733, 717, 83, com.posicube.reader.d.f118720Y, 97, 280, 771, 840, 629, 4, 381, 843, 623, 264, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, 444, 400, 925, 749, com.posicube.reader.d.f118733f0, 822, 93, 217, 208, com.google.zxing.pdf417.a.f104256b, 244, 583, 620, 246, 148, 447, 631, 292, 908, 490, 704, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, w.d.f12857u, 860, 569, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 219, 129, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 236, 287, 192, 775, 278, CipherSuite.TLS_RSA_PSK_WITH_AES_256_GCM_SHA384, 40, 379, 712, 463, 646, 776, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 491, 297, 763, 156, 732, 95, 270, 447, 90, w.e.f12876n, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, 262, 380, w.d.f12853q, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, 242, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, Primes.SMALL_FACTOR_LIMIT, 330, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, o.f.f26872c, w.b.f12789n, 786, 138, 720, 858, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, 311, 913, 275, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, 375, 850, 438, 733, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, w.d.f12856t, 540, 913, 801, 700, 799, 137, 439, 418, 592, 668, 353, 859, 370, 694, 325, 240, 216, 257, 284, 549, 209, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, 291, 803, 712, 19, 358, 399, 908, 103, C1607o.f17911u, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, w.b.f12790o, 90, 2, 290, 743, 199, 655, w.b.f12787l, 329, 49, 802, 580, 355, G.f86436d, 188, 462, 10, 134, 628, 320, 479, 130, 739, 71, 263, w.a.f12767r, 374, 601, 192, w.d.f12856t, 142, 673, 687, 234, 722, 384, CipherSuite.TLS_PSK_WITH_NULL_SHA384, 752, w.d.f12858v, 640, 455, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 689, 707, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, 238, 836, 394, 280, 566, 319, 9, 647, 550, 73, 914, 342, 126, 32, 681, 331, 792, 620, 60, w.d.f12860x, 441, 180, 791, 893, 754, w.d.f12856t, 383, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_128_CBC_SHA256, 910, 532, w.d.f12860x, 829, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA256, 20, CipherSuite.TLS_DH_anon_WITH_AES_256_GCM_SHA384, 29, 872, 449, 83, w.c.f12811b, 41, 656, 505, 579, 481, CipherSuite.TLS_RSA_PSK_WITH_AES_256_GCM_SHA384, com.posicube.reader.d.f118720Y, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, com.posicube.reader.d.f118727c0, 574, 118, 498, 285, 380, 350, 492, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 265, 920, 155, 914, 299, 229, 643, 294, 871, 306, 88, 87, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 352, 781, 846, 75, 327, 520, 435, 543, i.f33442j0, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, com.posicube.reader.d.f118725b0, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, 272, 383, com.google.logging.type.d.f102446t, 485, 98, 752, C5695u.f90999d, 761, 107, 784, 860, 658, 741, 290, 204, 681, com.posicube.reader.d.f118721Z, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, E.f19071j, 192, 516, 258, 240, 518, 794, 395, ValidationPath.MAX_PATH_LENGTH_BYTES, 848, 51, w.d.f12861y, 384, CipherSuite.TLS_PSK_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, 826, 328, 596, 786, 303, 570, 381, com.posicube.reader.d.f118733f0, 641, 156, 237, 151, C8257e.f160661q0, 531, 207, 676, 710, 89, CipherSuite.TLS_PSK_WITH_AES_128_GCM_SHA256, 304, w.c.f12811b, 40, 708, 575, 162, 864, 229, 65, 861, 841, 512, CipherSuite.TLS_DH_DSS_WITH_AES_128_GCM_SHA256, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, 707, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, w.b.f12786k, 452, CipherSuite.TLS_DH_anon_WITH_AES_256_GCM_SHA384, 342, 244, CipherSuite.TLS_RSA_PSK_WITH_AES_256_GCM_SHA384, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, 911, 283, 711, C5695u.f90999d, w.c.f12826q, 245, 288, 594, 394, C1607o.f17911u, 327, 589, 777, 699, 688, 43, com.posicube.reader.d.f118725b0, 842, 383, 721, 521, 560, 644, 714, 559, 62, 145, 873, 663, 713, 159, 672, 729, 624, 59, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_256_CBC_SHA256, 417, 158, 209, 563, 564, 343, 693, 109, w.d.f12859w, 563, 365, CipherSuite.TLS_DHE_PSK_WITH_NULL_SHA384, 772, 677, 310, 248, 353, 708, com.posicube.reader.d.f118729d0, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, w.c.f12830u, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, 247, CipherSuite.TLS_RSA_PSK_WITH_NULL_SHA256, 45, 787, 680, 18, 66, com.posicube.reader.d.f118721Z, 369, 54, 492, 228, 613, 830, 922, 437, 519, 644, w.b.f12789n, 789, w.c.f12826q, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, E.f19071j, 56, 252, 341, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, w.c.f12831v, 216, 548, 249, 321, 881, 699, 535, 673, 782, 210, 815, w.b.f12789n, 303, 843, 922, 281, 73, 469, 791, 660, 162, 498, 308, 155, w.c.f12828s, 907, 817, CipherSuite.TLS_DH_DSS_WITH_CAMELLIA_128_CBC_SHA256, 62, 16, w.c.f12831v, 535, 336, 286, 437, 375, 273, w.d.f12861y, 296, CipherSuite.TLS_RSA_PSK_WITH_AES_256_CBC_SHA384, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, 720, 742, 330, 5, 39, 923, 311, w.c.f12830u, 242, 749, 321, 54, 669, w.a.f12765p, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, w.a.f12765p, 486, 721, w.d.f12861y, 46, 656, 447, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 616, 464, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, 531, 297, 321, 762, 752, 533, 175, 134, 14, 381, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, com.posicube.reader.d.f118721Z, CipherSuite.TLS_DH_DSS_WITH_AES_128_GCM_SHA256, 332, 899, CipherSuite.TLS_DH_DSS_WITH_AES_256_GCM_SHA384, 726, 600, 325, 498, 655, 357, 752, ValidationPath.MAX_PATH_LENGTH_BYTES, 223, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, com.posicube.reader.d.f118729d0, 389, 244, 31, 121, 303, 263}};

    private f() {
    }

    static String a(CharSequence charSequence, int i7) {
        int iB = b(i7);
        char[] cArr = new char[iB];
        int length = charSequence.length();
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = iB - 1;
            int iCharAt = (charSequence.charAt(i8) + cArr[i9]) % com.google.zxing.pdf417.a.f104255a;
            while (i9 > 0) {
                cArr[i9] = (char) ((cArr[i9 - 1] + (929 - ((f104376a[i7][i9] * iCharAt) % com.google.zxing.pdf417.a.f104255a))) % com.google.zxing.pdf417.a.f104255a);
                i9--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * f104376a[i7][0]) % com.google.zxing.pdf417.a.f104255a)) % com.google.zxing.pdf417.a.f104255a);
        }
        StringBuilder sb = new StringBuilder(iB);
        for (int i10 = iB - 1; i10 >= 0; i10--) {
            char c7 = cArr[i10];
            if (c7 != 0) {
                cArr[i10] = (char) (929 - c7);
            }
            sb.append(cArr[i10]);
        }
        return sb.toString();
    }

    static int b(int i7) {
        if (i7 < 0 || i7 > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i7 + 1);
    }

    static int c(int i7) throws WriterException {
        if (i7 <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }
        if (i7 <= 40) {
            return 2;
        }
        if (i7 <= 160) {
            return 3;
        }
        if (i7 <= 320) {
            return 4;
        }
        if (i7 <= 863) {
            return 5;
        }
        throw new WriterException("No recommendation possible");
    }
}
