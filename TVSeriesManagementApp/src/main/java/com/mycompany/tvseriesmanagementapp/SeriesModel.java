package com.mycompany.tvseriesmanagementapp;

/**
 *
 * @author muano
 */

/*
 * Simple data holder for a TV series (id, name, age, episodes).
 * Fields are public to match the assignment spec.
 */
public class SeriesModel {

    // Unique code for the series (used for search/update/delete)
    public String SeriesId;
    // Title of the series
    public String SeriesName;
    // Age restriction as a string (assignment requires String)
    public String SeriesAge;
    // Number of episodes as a string (assignment requires String)
    public String SeriesNumberOfEpisode;

    // No-arg constructor for easy creation
    public SeriesModel() {
    }

    // Convenience constructor to set all fields
    public SeriesModel(String seriesId, String seriesName, String seriesAge, String seriesNumberOfEpisode) {
        this.SeriesId = seriesId;
        this.SeriesName = seriesName;
        this.SeriesAge = seriesAge;
        this.SeriesNumberOfEpisode = seriesNumberOfEpisode;
    }

    // Getter and setter pair provided for flexibility
    public String getSeriesId() {
        return SeriesId;
    }

    public void setSeriesId(String seriesId) {
        SeriesId = seriesId;
    }

    public String getSeriesName() {
        return SeriesName;
    }

    public void setSeriesName(String seriesName) {
        SeriesName = seriesName;
    }

    public String getSeriesAge() {
        return SeriesAge;
    }

    public void setSeriesAge(String seriesAge) {
        SeriesAge = seriesAge;
    }

    public String getSeriesNumberOfEpisode() {
        return SeriesNumberOfEpisode;
    }

    public void setSeriesNumberOfEpisode(String seriesNumberOfEpisode) {
        SeriesNumberOfEpisode = seriesNumberOfEpisode;
    }
}
