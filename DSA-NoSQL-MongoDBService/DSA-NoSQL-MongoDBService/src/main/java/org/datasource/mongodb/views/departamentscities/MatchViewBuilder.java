package org.datasource.mongodb.views.departamentscities;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.datasource.mongodb.MongoDataSourceConnector;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MatchViewBuilder {

    private List<org.datasource.mongodb.views.departamentscities.MatchView> viewList = new ArrayList<>();

    private final MongoDataSourceConnector connector;

    public MatchViewBuilder(MongoDataSourceConnector connector) {
        this.connector = connector;
    }

    public List<org.datasource.mongodb.views.departamentscities.MatchView> getViewList() {
        return viewList;
    }

    public MatchViewBuilder build() {
        viewList = new ArrayList<>();

        MongoDatabase db = connector.getMongoDatabase();
        MongoCollection<Document> collection = db.getCollection("matches");

        List<Document> rootDocs = collection.find().into(new ArrayList<>());

        for (Document rootDoc : rootDocs) {
            List<Document> matches = rootDoc.getList("matches", Document.class);
            if (matches == null) {
                continue;
            }

            for (Document doc : matches) {
                org.datasource.mongodb.views.departamentscities.MatchView match = new org.datasource.mongodb.views.departamentscities.MatchView();

                match.setRound(doc.getString("round"));
                match.setDate(doc.getString("date"));
                match.setTime(doc.getString("time"));
                match.setTeam1(doc.getString("team1"));
                match.setTeam2(doc.getString("team2"));

                ScoreView scoreView = null;
                Document scoreDoc = doc.get("score", Document.class);
                if (scoreDoc != null) {
                    List<Integer> ht = scoreDoc.getList("ht", Integer.class);
                    List<Integer> ft = scoreDoc.getList("ft", Integer.class);
                    scoreView = new ScoreView(ht, ft);
                }

                match.setScore(scoreView);
                viewList.add(match);
            }
        }

        return this;
    }
}