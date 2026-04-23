
Weather Timezone Android Application

This project is a Java-based Android application developed using Android Studio and XML layouts. The application displays weather information, current date, and current time on a simple user interface. It also provides timezone selection through a Spinner, allowing the displayed date and time to update dynamically based on the user’s selected timezone.

The application is designed with a beginner-friendly structure while following core Android development practices such as separation of UI and logic, lifecycle-aware updates, and clean event handling. Real-time clock updates are managed using Handler and Runnable, while timezone conversion is handled using Java’s TimeZone and SimpleDateFormat APIs. Weather data is currently mocked for simplicity, but the code structure can be extended to integrate a real weather API in future versions.

The project demonstrates practical understanding of Android activity lifecycle management, XML-based UI development, periodic UI refresh, and user-driven state changes through timezone selection.

High-Level Working Diagram
+----------------------+
|     User Opens App   |
+----------+-----------+
           |
           v
+----------------------+
|   MainActivity.java  |
|   onCreate() called  |
+----------+-----------+
           |
           v
+----------------------+
| Initialize UI Views  |
| TextViews + Spinner  |
+----------+-----------+
           |
           v
+----------------------+
| Load Timezone List   |
| into Spinner         |
+----------+-----------+
           |
           v
+----------------------+
| Set Mock Weather     |
| Information          |
+----------+-----------+
           |
           v
+----------------------+
| Start Live Clock     |
| using Handler        |
+----------+-----------+
           |
           v
+----------------------+
| Update Date & Time   |
| every 1 second       |
+----------+-----------+
           |
           v
+----------------------+
| User changes         |
| Timezone from Spinner|
+----------+-----------+
           |
           v
+----------------------+
| Update selected      |
| timezone variable    |
+----------+-----------+
           |
           v
+----------------------+
| Recalculate and show |
| date & time again    |
+----------------------+
Data Flow Diagram
+------------------+       +--------------------+       +------------------+
|   User Action    | ----> |   MainActivity     | ----> |   UI Components  |
| Open app / pick  |       | Handles logic      |       | TextViews/Spinner|
| timezone         |       | and updates        |       | display output   |
+------------------+       +--------------------+       +------------------+
                                      |
                                      |
                                      v
                          +------------------------+
                          | Java Date/Time APIs    |
                          | TimeZone               |
                          | SimpleDateFormat       |
                          | Date                   |
                          +------------------------+
                                      |
                                      v
                          +------------------------+
                          | Formatted Date & Time  |
                          | based on selected TZ   |
                          +------------------------+
Timezone Configuration Flow
+---------------------------+
| App starts                |
+------------+--------------+
             |
             v
+---------------------------+
| Default timezone loaded   |
| TimeZone.getDefault()     |
+------------+--------------+
             |
             v
+---------------------------+
| Spinner is populated with |
| predefined timezone list  |
+------------+--------------+
             |
             v
+---------------------------+
| User selects a timezone   |
| from Spinner              |
+------------+--------------+
             |
             v
+---------------------------+
| currentTimezone variable  |
| is updated                |
+------------+--------------+
             |
             v
+---------------------------+
| TimeZone.getTimeZone()    |
| creates timezone object   |
+------------+--------------+
             |
             v
+---------------------------+
| SimpleDateFormat uses     |
| selected timezone         |
+------------+--------------+
             |
             v
+---------------------------+
| Updated date and time     |
| shown on screen           |
+---------------------------+
Weather Data Flow

Since your current app uses mocked weather, the flow is simple:

+----------------------+
| App starts           |
+----------+-----------+
           |
           v
+----------------------+
| updateWeather()      |
| method is called     |
+----------+-----------+
           |
           v
+----------------------+
| Mock weather string  |
| is prepared          |
| Example: 28°C Sunny  |
+----------+-----------+
           |
           v
+----------------------+
| Weather TextView     |
| is updated           |
+----------------------+



API Flow 

+----------------------+
| App starts           |
+----------+-----------+
           |
           v
+----------------------+
| API request sent to  |
| weather service      |
+----------+-----------+
           |
           v
+----------------------+
| JSON response        |
| received             |
+----------+-----------+
           |
           v
+----------------------+
| Parse temperature,   |
| condition, city      |
+----------+-----------+
           |
           v
+----------------------+
| Update weather UI    |
+----------------------+
Component-Level Diagram
+---------------------------------------------------+
|                 MainActivity                      |
|---------------------------------------------------|
| onCreate()                                        |
| setupTimezoneSpinner()                            |
| updateWeather()                                   |
| startClock()                                      |
| updateDateTime()                                  |
| onStart() / onStop()                              |
+----------------------+----------------------------+
                       |
        +--------------+--------------+
        |                             |
        v                             v
+---------------+           +----------------------+
| UI Layer      |           | Logic / Utility Use  |
|---------------|           |----------------------|
| tvWeather     |           | Handler              |
| tvDate        |           | Runnable             |
| tvTime        |           | TimeZone             |
| spinnerTZ     |           | SimpleDateFormat     |
+---------------+           +----------------------+
How the Timezone Logic Works

The timezone feature works through a simple sequence:

A predefined list of timezone IDs is loaded into the Spinner.
When the user selects a timezone, the selected value is stored in currentTimezone.
Every second, the app gets the current system time using Date.
A TimeZone object is created using the selected timezone ID.
SimpleDateFormat uses that timezone object to format the correct date and time.
The formatted values are displayed in the corresponding TextViews.

This approach ensures that the UI always reflects the currently selected timezone without restarting the app.

Simple Lifecycle Diagram
+----------------------+
| onCreate()           |
| Initialize views     |
| Setup spinner        |
| Prepare clock logic  |
+----------+-----------+
           |
           v
+----------------------+
| onStart()            |
| Start Handler        |
| Begin time updates   |
+----------+-----------+
           |
           v
+----------------------+
| App visible          |
| Time updates         |
| every second         |
+----------+-----------+
           |
           v
+----------------------+
| onStop()             |
| Remove callbacks     |
| Stop updates         |
+----------------------+
Professional Explanation for GitHub or Documentation

System Working Overview

The application begins execution in MainActivity, where all UI components are initialized and linked with their XML counterparts. A predefined list of timezone values is loaded into a Spinner, enabling user-driven timezone selection. Mock weather data is displayed through a dedicated TextView.

A Handler and Runnable combination is used to update the displayed date and time every second. During each execution cycle, the application reads the currently selected timezone, creates a corresponding TimeZone object, and formats the current system time using SimpleDateFormat. This ensures that the displayed date and time always match the selected timezone.

Lifecycle methods such as onStart() and onStop() are used to start and stop periodic updates appropriately, preventing unnecessary processing when the activity is not visible.
