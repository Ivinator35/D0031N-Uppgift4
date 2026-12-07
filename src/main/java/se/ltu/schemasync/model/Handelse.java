package se.ltu.schemasync.model;

public record Handelse(
        String ID, // timeedit: id,
        String kurskod, // timeedit: columns[3]
        String titel, // timeedit: columns[3] + columns[1]
        String start, // timeedit: startdate + starttime -> 2026-12-10T13:00
        String stop, // timeedit: enddate + endtime -> 2026-12-10T14:00
        String plats, // timeedit: columns[0]
        String beskrivning // timeedit: columns[2] + columns[7]
) {}
