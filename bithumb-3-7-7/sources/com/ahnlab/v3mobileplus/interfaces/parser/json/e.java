package com.ahnlab.v3mobileplus.interfaces.parser.json;

/* JADX INFO: loaded from: classes.dex */
public class e extends p {
    public e(String str) {
        super(str);
    }

    public String w() throws JSONException {
        char cJ;
        StringBuilder sb = new StringBuilder();
        do {
            cJ = j();
        } while (Character.isWhitespace(cJ));
        if (cJ != '\"' && cJ != '\'') {
            while (cJ != 0 && !Character.isWhitespace(cJ)) {
                sb.append(cJ);
                cJ = j();
            }
            return sb.toString();
        }
        while (true) {
            char cJ2 = j();
            if (cJ2 < ' ') {
                throw u("Unterminated string.");
            }
            if (cJ2 == cJ) {
                return sb.toString();
            }
            sb.append(cJ2);
        }
    }
}
