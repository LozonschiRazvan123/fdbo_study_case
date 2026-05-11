package org.j4di.visualisation.datasources.locations;

public record DEPARTAMENTS_CITIES_VIEW_ALL(
        Integer idDepartament,
        String departamentName,
        String departamentCode,
        String countryName,
        String cityName,
        String idCity,
        String postalCode
) { }