/*package org.j4di.visualisation;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import org.j4di.visualisation.datasources.locations.DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL;
import org.j4di.visualisation.datasources.products.DataGrid_PRODUCTS_VIEW;
import org.j4di.visualisation.olap.dim.views.customers.DataGrid_OLAP_DIM_CUSTS_CITIES_DEPTS;
import org.j4di.visualisation.olap.fact.views.sales.DataGrid_OLAP_FACTS_SALES_AMOUNT;
import org.j4di.visualisation.olap.analytical.views.sales_calendar.JFChart_OLAP_VIEW_SALES_CALENDAR;
import org.j4di.visualisation.olap.analytical.views.sales_calendar.SOChart_OLAP_VIEW_SALES_CALENDAR;
import org.j4di.visualisation.olap.analytical.views.sales_ctg_cust_emp.JFChart_OLAP_VIEW_SALES_CTG_CUST_EMP;
import org.j4di.visualisation.olap.analytical.views.sales_ctg_cust_to.SOChart_OLAP_VIEW_SALES_CTG_CUST_TO;
import org.j4di.visualisation.olap.analytical.views.sales_ctg_prod.JFChart_OLAP_VIEW_SALES_CTG_PROD;
import org.j4di.visualisation.olap.analytical.views.sales_ctg_prod.SOChart_OLAP_VIEW_SALES_CTG_PROD;
import org.j4di.visualisation.olap.analytical.views.sales_dep_city_cust.JFChart_OLAP_VIEW_SALES_DEP_CIT_CUST;

@Route
public class MainView extends AppLayout
        implements BeforeEnterObserver // activate security basic settings
{
    public MainView(){
        // automatic injection
        //
        HorizontalLayout header = createHeader();
        addToNavbar(header);
        //
        setContent(new H1("VAADIN Visualization APP with Charts"));
        //
        getElement().getStyle().set("--vaadin-app-layout-drawer-width", "355px");
        addToDrawer(createAccordion());
    }

    private HorizontalLayout createHeader() {
        H1 title = new H1("DSA Visualization APP");
        title.getStyle().set("font-size", "var(--lumo-font-size-l)").set("margin", "0");
        //
        HorizontalLayout header = new HorizontalLayout(
                new DrawerToggle(),
                title
        );
        //
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidth("100%");
        //header.addClassNames("py-0", "px-m");
        //
        return header;
    }
    private Tab createTab(VaadinIcon viewIcon, String viewName,
                          Class<? extends Component> viewClass) {
        Icon icon = viewIcon.create();
        icon.getStyle().set("box-sizing", "border-box")
                .set("margin-inline-end", "var(--lumo-space-m)")
                .set("margin-inline-start", "var(--lumo-space-xs)")
                .set("padding", "var(--lumo-space-xs)");

        RouterLink link = new RouterLink();
        link.add(icon, new Span(viewName));
        //
        link.setRoute(viewClass);
        link.setTabIndex(-1);

        return new Tab(link);
    }
    private Accordion createAccordion(){
        Accordion accordion = new Accordion();
        Tabs tabsHome = new Tabs();
        tabsHome.add(createTab(VaadinIcon.DASHBOARD, "Main", MainView.class));
        tabsHome.setOrientation(Tabs.Orientation.VERTICAL);
        accordion.add("Home", tabsHome);
        //accordion.add("Home", new RouterLink("Main", MainView.class));
        // Section Data Access Model
        Tabs tabsDataSources = new Tabs();
        tabsDataSources.add(createTab(VaadinIcon.TABLE, "PRODUCTS_VIEW",
                DataGrid_PRODUCTS_VIEW.class));
        tabsDataSources.add(createTab(VaadinIcon.TABLE, "DEPARTAMENTS_CITIES_VIEW_ALL",
                DataGrid_DEPARTAMENTS_CITIES_VIEW_ALL.class));
        tabsDataSources.setOrientation(Tabs.Orientation.VERTICAL);
        accordion.add("Data Source Access", tabsDataSources);
        // Section Muldimensional Model
        Tabs tabsMultidimensional = new Tabs();
        tabsMultidimensional.add(createTab(VaadinIcon.GRID, "OLAP_DIM_CUSTS_CITIES_DEPTS",
                DataGrid_OLAP_DIM_CUSTS_CITIES_DEPTS.class));
        tabsMultidimensional.add(createTab(VaadinIcon.GRID, "OLAP_FACTS_SALES_AMOUNT",
                DataGrid_OLAP_FACTS_SALES_AMOUNT.class));
        tabsMultidimensional.setOrientation(Tabs.Orientation.VERTICAL);
        accordion.add("Multidimensional Model", tabsMultidimensional);
        // Section Analytics
        Tabs tabsDashboard = new Tabs();
        tabsDashboard.add(createTab(VaadinIcon.CHART, "JFC_OLAP_VIEW_SALES_DEP_CIT_CUST",
                JFChart_OLAP_VIEW_SALES_DEP_CIT_CUST.class));
        tabsDashboard.add(createTab(VaadinIcon.CHART, "JFC_OLAP_VIEW_SALES_CALENDAR",
                JFChart_OLAP_VIEW_SALES_CALENDAR.class));
        tabsDashboard.add(createTab(VaadinIcon.CHART, "JFC_OLAP_VIEW_SALES_CTG_PROD",
                JFChart_OLAP_VIEW_SALES_CTG_PROD.class));
        tabsDashboard.add(createTab(VaadinIcon.CHART, "JFC_OLAP_VIEW_SALES_CTG_CUST_EMP",
                JFChart_OLAP_VIEW_SALES_CTG_CUST_EMP.class));
        tabsDashboard.add(createTab(VaadinIcon.LINE_BAR_CHART, "SOC_OLAP_VIEW_SALES_CTG_CUST_TO",
                SOChart_OLAP_VIEW_SALES_CTG_CUST_TO.class));
        tabsDashboard.add(createTab(VaadinIcon.LINE_BAR_CHART, "SOC_OLAP_VIEW_SALES_CALENDAR",
                SOChart_OLAP_VIEW_SALES_CALENDAR.class));
        tabsDashboard.add(createTab(VaadinIcon.LINE_BAR_CHART, "SOC_OLAP_VIEW_SALES_CTG_PROD",
                SOChart_OLAP_VIEW_SALES_CTG_PROD.class));
        //
        tabsDashboard.setOrientation(Tabs.Orientation.VERTICAL);
        accordion.add("Analytics", tabsDashboard);
        //accordion.setWidth("1000px");
        return accordion;
    }

    private Accordion createAccordionWithTabs(){
        Accordion accordion = new Accordion();

        // Section 1: Analytics
        VerticalLayout dashboardLinks = new VerticalLayout(
                new RouterLink("OLAP_SALES_CUST", JFChart_OLAP_VIEW_SALES_DEP_CIT_CUST.class),
                new RouterLink("OLAP_SALES_MONTH", JFChart_OLAP_VIEW_SALES_CALENDAR.class),
                new RouterLink("OLAP_SALES_PROD", JFChart_OLAP_VIEW_SALES_CTG_PROD.class),
                new RouterLink("OLAP_SALES_CTG", JFChart_OLAP_VIEW_SALES_CTG_CUST_EMP.class)
        );
        accordion.add("Analytics", dashboardLinks);
        return accordion;
    }

    // Check security
    @Override
    public void beforeEnter(BeforeEnterEvent event) {
    }

}*/

package org.j4di.visualisation;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.Route;

import org.j4di.visualisation.datasources.match.DataGrid_MATCHES_VIEW;
import org.j4di.visualisation.datasources.players.DataGrid_PLAYERS_VIEW;
import org.j4di.visualisation.datasources.team_aliases.DataGrid_TEAM_ALIASES_VIEW;
import org.j4di.visualisation.datasources.teams.DataGrid_TEAMS_VIEW;
import org.j4di.visualisation.olap.analytical.views.round_result.SOChart_FB_ROUND_STATS;
import org.j4di.visualisation.olap.dim.views.calendar.DataGrid_FB_DIM_CALENDAR;
import org.j4di.visualisation.olap.dim.views.round.DataGrid_FB_DIM_ROUND;
import org.j4di.visualisation.olap.dim.views.teams.DataGrid_FB_DIM_TEAMS;
import org.j4di.visualisation.olap.fact.views.aggteammmonth.DataGrid_FB_AGG_TEAM_MONTH;
import org.j4di.visualisation.olap.fact.views.matches.DataGrid_FB_FACT_MATCHES;
import org.j4di.visualisation.olap.fact.views.teammatches.DataGrid_FB_FACT_TEAM_MATCHES;
import org.j4di.visualisation.olap.analytical.views.team_month.SOChart_FB_AGG_TEAM_MONTH;

@Route("")
public class MainView extends AppLayout {

    private final VerticalLayout content = new VerticalLayout();

    public MainView() {
        content.setSizeFull();
        content.setPadding(false);
        content.setSpacing(false);

        Tab playersTab = new Tab("Players");
        Tab teamsTab = new Tab("Teams");
        Tab aliasesTab = new Tab("Team Aliases");
        Tab matchesTab = new Tab("Matches");

        Tab dimTeamsTab = new Tab("FB_DIM_TEAMS");
        Tab dimCalendarTab = new Tab("FB_DIM_CALENDAR");
        Tab dimRoundTab = new Tab("FB_DIM_ROUND");

        Tab factMatchesTab = new Tab("FB_FACT_MATCHES");
        Tab factTeamMatchesTab = new Tab("FB_FACT_TEAM_MATCHES");
        Tab aggTeamMonthTab = new Tab("FB_AGG_TEAM_MONTH");
        Tab roundStatsTab = new Tab("FB_ROUND_STATS");

        Tabs tabs = new Tabs(
                playersTab,
                teamsTab,
                aliasesTab,
                matchesTab,
                dimTeamsTab,
                dimCalendarTab,
                dimRoundTab,
                factMatchesTab,
                factTeamMatchesTab,
                aggTeamMonthTab,
                roundStatsTab
        );

        tabs.setWidthFull();
        addToNavbar(tabs);

        setContent(content);

        showView(new DataGrid_PLAYERS_VIEW());

        tabs.addSelectedChangeListener(event -> {
            Tab selected = event.getSelectedTab();

            if (selected == playersTab) {
                showView(new DataGrid_PLAYERS_VIEW());
            } else if (selected == teamsTab) {
                showView(new DataGrid_TEAMS_VIEW());
            } else if (selected == aliasesTab) {
                showView(new DataGrid_TEAM_ALIASES_VIEW());
            } else if (selected == matchesTab) {
                showView(new DataGrid_MATCHES_VIEW());
            } else if (selected == dimTeamsTab) {
                showView(new DataGrid_FB_DIM_TEAMS());
            } else if (selected == dimCalendarTab) {
                showView(new DataGrid_FB_DIM_CALENDAR());
            } else if (selected == dimRoundTab) {
                showView(new DataGrid_FB_DIM_ROUND());
            } else if (selected == factMatchesTab) {
                showView(new DataGrid_FB_FACT_MATCHES());
            } else if (selected == factTeamMatchesTab) {
                showView(new DataGrid_FB_FACT_TEAM_MATCHES());
            } else if (selected == aggTeamMonthTab) {
                showView(new SOChart_FB_AGG_TEAM_MONTH());
            }
            else if (selected == roundStatsTab) {
                showView(new SOChart_FB_ROUND_STATS());
            }
        });
    }

    private void showView(Component component) {
        content.removeAll();
        content.add(component);
        content.setSizeFull();
    }
}