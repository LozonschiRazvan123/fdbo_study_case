package org.datasource.csv.teamaliases;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.datasource.csv.CSVResourceFileDataSourceConnector;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

@Service
public class TeamAliasCSVViewBuilder {

    private List<org.datasource.csv.teamaliases.TeamAliasView> viewList = new ArrayList<>();

    public List<org.datasource.csv.teamaliases.TeamAliasView> getViewList() {
        return viewList;
    }

    private CSVResourceFileDataSourceConnector dataSourceConnector;
    private File csvFile;

    public TeamAliasCSVViewBuilder(CSVResourceFileDataSourceConnector dataSourceConnector) throws Exception {
        this.dataSourceConnector = dataSourceConnector;
        this.csvFile = dataSourceConnector.getCSVFile();
    }

    public TeamAliasCSVViewBuilder build() throws Exception {
        Reader in = new FileReader(this.csvFile);
        CSVFormat format = CSVFormat.DEFAULT.withFirstRecordAsHeader().withDelimiter(',');
        Iterable<CSVRecord> records = format.parse(in);

        viewList = new ArrayList<>();

        for (CSVRecord record : records) {
            this.viewList.add(new org.datasource.csv.teamaliases.TeamAliasView(
                    record.get("source_name"),
                    record.get("canonical_name")
            ));
        }

        return this;
    }
}