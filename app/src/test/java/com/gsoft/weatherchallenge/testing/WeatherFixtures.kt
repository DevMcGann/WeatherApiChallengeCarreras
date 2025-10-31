package com.gsoft.weatherchallenge.testing

object WeatherFixtures {
    val validJson = """
        {"coord":{"lon":41.7208,"lat":-0.8516},
         "weather":[{"id":802,"main":"Clouds","description":"scattered clouds","icon":"03n"}],
         "base":"stations",
         "main":{"temp":298.85,"feels_like":299.67,"temp_min":298.85,"temp_max":298.85,"pressure":1012,"humidity":84,"sea_level":1012,"grnd_level":1010},
         "visibility":10000,
         "wind":{"speed":3.51,"deg":134,"gust":8.86},
         "clouds":{"all":43},
         "dt":1761673798,
         "sys":{"country":"SO","sunrise":1761619955,"sunset":1761663660},
         "timezone":10800,
         "id":63580,
         "name":"Buur Gaabo",
         "cod":200
        }
    """.trimIndent()

    //  "weather" is missing  -> should trigger IncompleteData
    val incompleteJson = """
        {"coord":{"lon":41.7208,"lat":-0.8516},
         "main":{"temp":298.85,"feels_like":299.67},
         "dt":1761673798,
         "timezone":10800,
         "name":"Somewhere"
        }
    """.trimIndent()

    val malformedJson = """{"coord": {"lon": 41.7, "lat": -0.85}, "weather": [}"""
}
