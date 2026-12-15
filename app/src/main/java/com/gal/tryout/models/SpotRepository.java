package com.gal.tryout.models;

import java.util.ArrayList;
import java.util.List;

public class SpotRepository {

    public static List<Spot> getInitialSpots() {
        List<Spot> spots = new ArrayList<>();
        
        spots.add(new Spot(
                "1",
                "בת גלים",
                "חיפה",
                18,
                24,
                "מערבי (W)",
                270,
                "תנאים מעולים לגלישת רוח 🏄‍♂️",
                32.8340,
                34.9813
        ));

        spots.add(new Spot(
                "2",
                "חוף גורדון",
                "תל אביב",
                14,
                19,
                "צפון-מערבי (NW)",
                315,
                "טוב לגלישת קייט ורוח קלה",
                32.0833,
                34.7667
        ));

        spots.add(new Spot(
                "3",
                "חוף הפלמחים",
                "ראשון לציון / פלמחים",
                20,
                26,
                "מערבי-דרום מערבי (WSW)",
                245,
                "חזק ומאתגר, גלים גבוהים",
                31.9333,
                34.6833
        ));

        spots.add(new Spot(
                "4",
                "כנרת - חוף גופרה",
                "ימה / סובב כנרת",
                16,
                22,
                "מערבית (הרוחה של הכנרת)",
                260,
                "רוח צד מעולה אחר הצהריים",
                32.7500,
                35.6333
        ));

        spots.add(new Spot(
                "5",
                "חוף הילטון",
                "תל אביב",
                12,
                16,
                "צפוני (N)",
                10,
                "תנאים נוחים למתחילים ובינוניים",
                32.0900,
                34.7680
        ));

        spots.add(new Spot(
                "6",
                "חוף הצפוני אילת",
                "אילת",
                22,
                28,
                "צפונית אילת (N)",
                5,
                "רוח חזקה ובטוחה (Termic)",
                29.5581,
                34.9482
        ));

        return spots;
    }
}
