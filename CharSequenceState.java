package ch.qos.logback.core.util;

/* loaded from: classes2.dex */
class CharSequenceState {

    /* renamed from: c */
    final char f209c;
    int occurrences = 1;

    public CharSequenceState(char c) {
        this.f209c = c;
    }

    void incrementOccurrences() {
        this.occurrences++;
    }
}
