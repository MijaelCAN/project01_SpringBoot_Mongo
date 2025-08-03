package com.mcano.MongoTest.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "movies")
public class Movie {
    @Id
    private String id;
    private String plot;
    private List<String> genres;
    private Integer runtime;
    private List<String> cast;
    private String poster;
    private String title;
    private String fullplot;
    private List<String> languages;
    private Date released;
    private List<String> directors;
    private List<String> writers;
    private Awards awards;
    private String lastupdated;
    private Integer year;
    private Imdb imdb;
    private List<String> countries;
    private String type;
    private Tomatoes tomatoes;

    @Data
    public static class Awards {
        private Integer wins;
        private Integer nominations;
        private String text;
    }

    @Data
    public static class Imdb {
        private Double rating;
        private Integer votes;
        private Integer id;
    }

    @Data
    public static class Tomatoes {
        private Viewer viewer;
        private Date lastUpdated;

        @Data
        public static class Viewer {
            private Double rating;
            private Integer numReviews;
            private Integer meter;
        }
    }
}
