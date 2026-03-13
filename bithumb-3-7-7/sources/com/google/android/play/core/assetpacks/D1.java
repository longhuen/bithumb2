package com.google.android.play.core.assetpacks;

import com.btckorea.bithumb.native_.presentation.wallet.fragment.WalletHistoryDepositDetailFragment;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
final class D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f100492a = Pattern.compile("[0-9]+-(NAM|LFH)\\.dat");

    static List a(File file, File file2) throws IOException {
        File[] fileArr;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file2.listFiles(new FilenameFilter() { // from class: com.google.android.play.core.assetpacks.C1
            @Override // java.io.FilenameFilter
            public final boolean accept(File file3, String str) {
                return D1.f100492a.matcher(str).matches();
            }
        });
        if (fileArrListFiles == null) {
            fileArr = new File[0];
        } else {
            File[] fileArr2 = new File[fileArrListFiles.length];
            for (File file3 : fileArrListFiles) {
                int i7 = Integer.parseInt(file3.getName().split(WalletHistoryDepositDetailFragment.f84427V4)[0]);
                if (i7 > fileArrListFiles.length || fileArr2[i7] != null) {
                    throw new C6371w0("Metadata folder ordering corrupt.");
                }
                fileArr2[i7] = file3;
            }
            fileArr = fileArr2;
        }
        for (File file4 : fileArr) {
            arrayList.add(file4);
            if (file4.getName().contains("LFH")) {
                FileInputStream fileInputStream = new FileInputStream(file4);
                try {
                    H1 h1B = new C6327h0(fileInputStream).b();
                    if (h1B.c() == null) {
                        throw new C6371w0("Metadata files corrupt. Could not read local file header.");
                    }
                    File file5 = new File(file, h1B.c());
                    if (!file5.exists()) {
                        throw new C6371w0(String.format("Missing asset file %s during slice reconstruction.", file5.getCanonicalPath()));
                    }
                    arrayList.add(file5);
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused) {
                    }
                    throw th;
                }
            }
        }
        return arrayList;
    }
}
