# REST-API-CLIENT

*COMPANY*: CODTECH IT SOLUTIONS

*NAME*: NAVEEN SAHU

*INTERN ID*: CTIS7160

*DOMAIN*: JAVA  PROGRAMING

*DURATION*: 4 WEEKS

*MENTOR*: NEELA SANTOSH

## This project is a simple Java-based Weather Information Application developed as part of my internship task at CodTech Solutions. The application fetches real-time weather data using public APIs based on user-provided geographic coordinates (latitude and longitude).

Features
Accepts user input for latitude and longitude
Validates coordinate ranges to prevent invalid inputs
Retrieves location details using reverse geocoding
Fetches current weather data including:
  Temperature 
  Wind speed 
  Wind direction 
  Humidity 
  Weather condition code
  Displays formatted output in the console
Handles exceptions for robust execution

How It Works

User enters latitude and longitude.

The application validates the input range.

It sends a request to the geocoding API to get the location name.

Then, it fetches weather data from the weather API.

Extracted data is parsed and displayed in a readable format.

## Output

Enter Latitude: 21.89

Enter Longitude: 83.38

Location     : Raigarh, Raigarh Tahsil, Raigarh, Chhattisgarh, 496001, India

Time         : 2026-04-14T03:45

Temperature  : 33.6 °C

Wind Speed   : 9.4 km/h
Wind Dir     : 83°
Humidity     : 57 %
Weather Code : 2
