# [G46 - Civic Reporter] Report

## Table of Contents

1. [Team Members and Roles](#team-members-and-roles)
2. [Summary of Individual Contributions](#summary-of-individual-contributions)
3. [Application Description](#application-description)
4. [Application UML](#application-uml)
5. [Application Design and Decisions](#application-design-and-decisions)
6. [Summary of Known Errors and Bugs](#summary-of-known-errors-and-bugs)
7. [Testing Summary](#testing-summary)
8. [Implemented Features](#implemented-features)
9. [Team Meetings](#team-meetings)
10. [Conflict Resolution Protocol](#conflict-resolution-protocol)

## Administrative

**Instruction:**

- Firebase Repository Link: <https://console.firebase.google.com/project/mygroupassignment-4c3bd/overview>
   - Confirm: [X] I have already added comp21006442@gmail.com as a Editor to the Firebase project prior to due date.
- Two user accounts for markers' access are usable on the app's APK (do not change the username and password unless there are exceptional circumstances. Note that they are not real e-mail addresses in use):
   - Username: comp2100@anu.edu.au	Password: comp2100 [X]
   - Username: comp6442@anu.edu.au	Password: comp6442 [X]

## Team Members and Roles
The key area(s) of responsibilities for each member

| UID        |      Name      |                                        Role |
|:-----------|:--------------:|--------------------------------------------:|
| [u7845504] | [Chaofan Huo]  | [Frontend and backend developer, supporter] |
| [u7803101] | [Xinwen Liang] |  [Frontend and backend developer, reporter] |
| [u7897224] | [Zihan Tang]   |    [Frontend and backend developer, tester] |                                              
| [u8158673] |   [Xinqi Li]   |            [Frontend and backend developer] |
| [u7836366] | [Yixuan Chen]  |                                    [Tester] |


## Summary of Individual Contributions

Specific details of individual contribution of each member to the project.

Each team member is responsible for writing **their own subsection**.

A generic summary will not be acceptable and may result in a significant lose of marks.

*[Summarise the contributions made by each member to the project, e.g. code implementation, code design, UI design, report writing, etc.]*

*[Code Implementation. Which features did you implement? Which classes or methods was each member involved in? Provide an approximate proportion in pecentage of the contribution of each member to the whole code implementation, e.g. 30%.]*

*you should ALSO provide links to the specified classes and/or functions*
Note that the core criteria of contribution is based on `code contribution` (the technical developing of the App).

*Here is an example: (Note that you should remove the entire section (e.g. "others") if it is not applicable)*

1. **u7845504, Chaofan Huo**  I have 30% contribution, as follows: <br>
  - **Code Contribution in the final App**
    - Designed UI of the page of ReportFragment, TrackFragment, DataPageActivity, SearchResultActivity. <br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/activity_data_page.xml?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/activity_search_data_result.xml?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/fragment_report.xml?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/fragment_track.xml?ref_type=heads><br>
    - Complete the infowindow ClickListener in the MapFragment, which is that after you click it, the app can get the maker's longitude and latitude, 
      which will show in the up of the ReportFragment page, and then will turn to the ReportFragment page to choose the type and problem.<br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/MapFragment.java?ref_type=heads#L83-115><br>
    - Fill the most problem types into ReportFragment. Make the code of function of search in the ReportFragment and design
      - **[tokenizer]**<br><https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Tokenizer.java?ref_type=heads><br>
      - **[parser]**<br><https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Parser.java?ref_type=heads><br>, which completes the basic feature
      - **[Search]**<br><https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Token.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Word.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Verb.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Noun.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Attribute.java?ref_type=heads><br>
      - And complete the function of uploading the data of problem data into the FireStore. And design that as soon as user submit the problem, they can turn into the TrackFragment page to see the problem solved progress.<br><br>
    - Designed the function in the TrackFragment. Set a list, when it is empty it will show a sentence to remind user haven't submitted the problem. 
      And also make ProblemProgress and ProBlemProgressForData Java classes to design the list view in the track fragment. 
      It will show the location and type and solved progress in the TrackFragment. And about the solved progress, 
      use a progressBar to simulate the problems solved situation. When the problems are being solved, 
      there will the blue makers corresponding to the problem location repectively. 
      Just set the whole progress 20 seconds to make it convenient for us to show what will happen after the problem solved. 
      Also design after it solved, it will add the text "Solved" on the right of the text about 30 seconds later, 
      and the blue maker corresponding to that problem will disapper in the map.<br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/TrackFragment.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ProblemProgress.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ProgressAdapter.java?ref_type=heads><br>
    - Set the user_icon to click to turn to the user page. Also set a buttom "Show the data", as soon as it is clicked and can the page will turn to the data page.
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L115-134><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/UserPageActivity.java?ref_type=heads#L58-63><br>
    - Complete the basic feature **[LoadShowData]**. 
      Get the all history data stored in the FireStore, whose collection is "dataToSaved", to show in this page. 
      And design two search bars in the top of the page. One is used to fill the date, and the other is used to fill the problem of type you want to search. 
      Build a AVLTree to insert the data in the FireStore, and use it to make it convenient when we search the data in the history. 
      After clicking the search button, the page will turn to the SearchResultActivity.<br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads><br>
    - Design the list in the SearchResultPageActivity.
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads><br>
    - Help the groupment solve a few of bugs in the UI test.
    - Design the **AVLTree** 
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/AVLTree.java?ref_type=heads> , the data will insert into the AVLTree judged by the date. The date will insert into the right node if it is later.<br><br>
    - Complete the basic feature of **[DataFiles]**. 
      Set the 2500 data and upload them into the FireStore, and its collection is "dataToSaved". And use it to store every problem submitted.<br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads><br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java#L301-309><br>
    - Set some toast when the user operate improperly.
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Tokenizer.java?ref_type=heads#L67-73><br>
    - About the basic feature of **[DataStream]**, the data page will refresh itself every 10 seconds and get the new problem submitted into the FireStore.
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads><br>
    - Add the FireBase Authentication into our login fuction.
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/LoginActivity.java?ref_type=heads#L101-118><br>
    - Creat the menu of the toolbar, and set the turn back to last page button.<br>
      - <https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L115-134><br>
    



2. **u7803101, Xinwen Liang**  I have 23.5% contribution, as follows: <br>
  - **Code and App Design:**
  - Design Patterns:
  -	Singleton Design Pattern: Applied in <br>
       - [HomepageActivity.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L32-80)
       - [UserPageActivity.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/UserPageActivity.java?ref_type=heads#L30-47)
       - [DataPageActivity.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads)
       - [SearchDataResultActivity.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads) 
       - [FireStoreSubject.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/FireStoreSubject.java?ref_type=heads)<br>
     I build only one instance of new `FireStoreSubject()`, to ensure that it is the only subject to be observed by activities observers. And the observers can use `FireStoreSubject.getInstance().addObserver(...)` to get the only instance and become its observer activity.

  - Observer Design Pattern: Applied in 
    * [Subject.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Subject.java?ref_type=heads)
    * [FireStoreSubject.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/FireStoreSubject.java?ref_type=heads)<br>
     This is the only subject in the project and it is can get the number of the data in the FireStore whose collection name is `dataToSaved`. And its number of data is observed by observers. If there is a new data uploaded, the we can detect it and show the toast on the observer. And the toast can show that there is a new data uploaded.

    * [Observer.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Observer.java?ref_type=heads)
    * [ReportFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads#L292-295)


  - Factory Method Design Pattern: many classes in `Problem` folder corresponding to the problem types, the problem factory will receive a string from the list in `ReportFragment`, and create the corresponding problem instance to return. 
  - And every class of problem type has it own way to create the `ProblemProgress` with corresponding problem sorts and pictures, and return it for the show in the `TrackFragment`. 
    
  - **UI-Layout:** 
  Design the UI of UserPageActivity and make it user_card.xml better. Also, give every problem type a picture to make it more clear and understandable.
  - [user_card.xml](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/user_card.xml?ref_type=heads)
  - [activity_user_page.xml](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/user_card.xml?ref_type=heads)<br><br>

  - **Others:** 
     1. Report and Documentation: Took primary responsibility for writing the comprehensive project report, including detailed sections on grammar design, parser implementation, data structures and so on.
     2. Produced the video showcasing the application's functionality.<br><br>

3. **u7897224, Zihan Tang**  I have 28.5% contribution, as follows: <br>
- **Code Contribution in the final App**
    - Features: Login, Google Map, Location service, UI test, Unit logic test
      - [Login] Developed the login page with Firebase authentication, homepage redirection, and issue notification setup.
        - *Classes and Methods:*
          - class LoginActivity: [LoginActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/LoginActivity.java?ref_type=heads)
      - [HomePage] Successful login redirects to the HomePage, starting with the MapFragment as the default view.
        - *Classes and Methods:*
          - class HomepageActivity: [HomepageActivity.java]
            (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L43-63)<br>
            (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L85-134)
      - [Google Map] Added Google Maps with pin-dropping support, and passed the selected coordinates to TrackFragment.
        - *Classes and Methods:*
          - class MapFragment: [MapFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/MapFragment.java?ref_type=heads)
      - [code structure] Designed the basic code structure for TrackFragment and ReportFragment.   
        - *Classes and Methods:*      
          - class TrackFragment: [TrackFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/TrackFragment.java?ref_type=heads)
          - class ReportFragment: [ReportFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads)
      - [Unit logic test] Tested components including AVLTree, Parser, ProblemFactory, and Tokenizer. (data structure logic and search functionality) test.
        - *Classes and Methods:*   
          - class AVLTreeTest: [AVLTreeTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/AVLTreeTest.java?ref_type=heads)
          - class ParserTest: [PareserTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/ParserTest.java?ref_type=heads)
          - class ProblemFactoryTest: [ProblemFactoryTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/ProblemFactoryTest.java?ref_type=heads)
          - class TokenizerTest: [TokenizerTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/TokenizerTest.java?ref_type=heads)
      - [UI test] Tested the app’s runtime behavior to ensure it worked as expected, including whether navigation and other features functioned correctly.   
        - *Classes and Methods:* 
          - class DataPageActivityTest: [DataPageActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/DataPageActivityTest.java?ref_type=heads)
          - class HomepageActivityTest: [HomepageActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/HomepageActivityTest.java?ref_type=heads)
          - class LoginActivityTest: [LoginActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/LoginActivityTest.java?ref_type=heads)
          - class LoginManagerTest: [LoginManagerTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/LoginManageTest.java?ref_type=heads)
          - class MapFragmentTest:[MapFragmentTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/MapFragmentTest.java?ref_type=heads)
- **Code and App Design** 
    - Design UI:
      1. [UI] Designed the framework and UI structure (first half of the project) 
        - *Classes and Methods:*
          - [activity_login.xml](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/activity_login.xml?ref_type=heads)
          - [activity_homepage.xml](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/activity_homepage.xml?ref_type=heads)
          - [fragment_map.xml](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/layout/fragment_map.xml?ref_type=heads)
    - Improved data structures:
      1. [AVLTree] Fixed some logical flaws in the AVLTree implementation
          - *Classes and Methods:*
          - [AVLTree.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/AVLTree.java?ref_type=heads#L66-101)
          - [AVLTree.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/AVLTree.java?ref_type=heads#L132-145)
    - Extended the applicability of the Tokenizer:
      1. [Tokenizer] Made the Tokenizer case-insensitive and tolerant of whitespace.
          - *Classes and Methods:*
          - [Tokenizer.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Tokenizer.java?ref_type=heads#L41-72)

  - **Others**:
    - Applied for a Google Maps API key via Google Cloud to enable map 
      functionality in the app.  
    - Contributed to writing the project report
    - Contributed to creating the slides.<br><br>

4. **u8158673, Xinqi Li**  I have 15% contribution, as follows: <br>
  - **Code Contribution in the final App**
    - I implemented the register and logout functionalities of the application, along with their corresponding tests. 
      - (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/ZihanTang/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/RegisterActivity.java?ref_type=heads)
    - I wrote the
      - `RegisterActivity`(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/ZihanTang/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/RegisterActivity.java?ref_type=heads), 
      - `LogoutTest`(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/ZihanTang/app/src/androidTest/java/com/example/groupproject_25s1/LogoutTest.java?ref_type=heads), and 
      - `RegisterActivityTest`(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/ZihanTang/app/src/androidTest/java/com/example/groupproject_25s1/RegisterActivityTest.java?ref_type=heads) classes, 
         and made modifications to LoginActivity and UserPageActivity.<br><br>

  - **Code and App Design** 
    - Used the Model-View-Controller (MVC) pattern to separate UI, logic, and data in the Register and Logout features. Applied basic data validation with String checks and boolean flags. 
    - Designed the UI for RegisterActivity using XML in Android Studio, focusing on clear input fields and inline error prompts. Added a logout button to UserPageActivity with smooth navigation. Used JUnit4 and Espresso for UI testing.<br><br>


5. **u7836366, Yixuan Chen**  I have 3% contribution, as follows: <br>
- **Code Contribution in the final App**
    - [UI test] Test ReportFragment, TrackFragment, UserPageActivitys' runtime behavior ensure it worked as expected
     *Classes and Methods:* 
      - [UserPageActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/UserPageActivityTest.java?ref_type=heads)
      - [TrackFragmentTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/TrackFragmentTest.java?ref_type=heads)
      - [ReportFragmentTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/ReportFragmentTest.java?ref_type=heads)


    
## Application Description

*Civic Reporter is a mobile application designed for citizens that enables residents to easily report various urban issues to municipal departments. 
Through this application, citizens can quickly record, upload and track various problems in the community, such as road damage, street light failure, illegal literring, etc., 
thereby promoting the improvement of the urban environment and the optimization of public services.*

# Civic Reporter Features

#### User Authentication

- The app uses Firebase Authentication for user to register, login and signup.
- Users can log in using email + password.

#### Problem Search

- Users can search for problems using one of the problem statement word(case-insensitive) when try to find out the specific issue.
- Users can search for data records using filtering by date and problem types.
  - The app uses AVL Tree data structure to store and retrieve problem record data efficiently.

#### Problem Listing

- Problem types are displayed through a drop-down menu with an image **generated by Doubao AI**.

#### Location Details

- Users can view detailed latitude and longitude of chosen point on GoogleMap.

#### Register, Sign-in and Log-out Settings

- There are settings activities where users can register, log in and log out of the app.

#### Data Storage

- Account(email + password) and report record data are stored in Firebase Firestore, allowing for real-time updates.


### Problem Statement

*Cities struggle with slow and ineffective urban issue reporting systems. Citizens find it difficult to report problems like broken infrastructure or safety hazards through traditional channels. Civic Reporter bridges this gap by providing a direct, easy-to-use platform connecting citizens with city administrators.*


### Application Use Cases and/or Examples

#### Use Case 1:
- **User**: Maria, a working professional walking home in the evening.
- **Goal**: To report a broken street lamp creating a safety hazard.
- **Actions**:
1. Maria notices a broken street lamp on her way home, creating a dark area in her neighborhood.
2. She click her location on GoogleMap and the latitude and longitude are automatically displayed.
3. She selects "lamp broken" from the dropdown menu.
4. Maria submits the report. The program jumps to the track page, where she can see the progress bar of the problem and receive a pop-up window with relevant information.
5. At the end of the progress, when the problem is solved then it will show "solved". 


#### Use Case 2:
- **User**: John, a concerned resident in community.
- **Goal**: To check out the municipal situation on a particular day.
- **Actions**:
1. John was curious whether there was any damage to the city street lights yesterday.
2. He logged in the Civic Reporter, clicked into user page.
3. In the data page, John used the search function to find recent reports. He tapped the "Select Problem" field and chose "lamp broken" from the dropdown menu. Then, John tapped the "Select Time" field and selected the date of yesterday.
4. Once both parameters were set, he pressed the "SEARCH" button.
5. The app processed his query and displayed all street lighting issues reported yesterday.

<hr>

### Application UML

![UML](items/UML.jpg) <br>

<hr>

## Code Design and Decisions

#### 1. Google Map Integration in MapFragment

* **Objective**: Allow users to locate and mark public issues on a map for more intuitive reporting.
* **Implementation**: Used Google Maps API in `MapFragment`(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/MapFragment.java?ref_type=heads).
* **Key Features**:
    1. Real-time map display with current location.
    2. Ability to place and confirm problem markers.
    3. Enhanced usability through visual location feedback.
* **Reasons for design**:
    1. Makes it easier for users to report exact locations of issues.
    2. Offers a familiar and interactive UI element.
    3. Helps future maintenance teams identify problem areas on a map.

#### 2. Firebase Integration for Authentication and Data Storage

* **Objective**: Provide login functionality and store reported issues persistently.
* **Implementation**: Used Firebase Authentication and Firestore in 
    - `LoginActivity`(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/LoginActivity.java?ref_type=heads) 
    - `ReportFragment`(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads).
* **Key Features**:
    1. User login using email credentials.
    2. Store report data (issue type, location, time, user) in Firebase.
    3. Enable cloud-based real-time database access.
* **Reasons for design**:
    1. Reduces server management complexity.
    2. Ensures secure and scalable data storage.
    3. Allows cross-device login and data retrieval.

#### 3. Singleton Pattern for FireStoreSubject Class
* **Objective**: To make sure there is only one subject observed by the observers.
* **Implementation**: Used in `FireStoreSubject` and be getten instance in `HomepageActivity`, `RegisterActivity`, `SearchDataResultActivity`, `UserPageActivity`.
* **Reasons for choice**:
    1. Ensure that they observe the one subject but not the other.
    2. Observers can be observe the correct subjuct and get the correct messages from the only subject.
    3. Prevent the mess between observers and subject.

#### 4. Observer Pattern for Many Activities and FireStoreSubject Class
* **Objective**: Monitor and update the number of data in the database.
* **Implementation**: Used in `FireStoreSubject`, `Subject`, `Observer`, `HomepageActivity`, `RegisterActivity`, `SearchDataResultActivity`, `UserPageActivity`.
* **Reasons for choice**:
    1. Remind user there are new problems submitted to pay attention to these problems when they go out.
    2. Ensure that the change of database can be observe by every activity to show the toast.
    3. Ensure that every activity observe the same subject and get the same change message.

#### 5. Factory Pattern for Problem and Many Classes Of every problem type and ProblemFactory
- **Objective**: To deal with many situations of submitting problems.
- **Implementation**: `ProblemFactory`,`Problem`,`ProblemFactory`, and other classes of problem types in the pacakage problem. At last we use them to deal with situations of submitting problems in `ReportFragment`.
- **Reasons for choice**:
    1. Make it convenient to return different instances types of problems.
    2. Make code clearer and readable.
    3. Implement the method creatProblemProgress() in every classes of problem types so that they can creat the ProblemProgress and set the corresponding pictures for themselves to show in the TrackFragment.



<hr>

### Data Structures

*The primary data structures used in our facility reporting application are:*

1. *AVL Tree*
    * *Objective: Used for storing and efficiently retrieving DocumentSnapshot objects from Firestore based on timestamps, enabling fast time-based search and organization of facility issue reports. (Here we refer to the design thoughts and a few codes of AVLTree in the lab04. But the content are very different. We design its DocumentSnapshot attribute and design our own method to compare the value of the node. And the way we choose is to use two methods isLarger() and isLarger2() for us to compare the "Time" record in every DocumentSnapshot. The time in the DocumentSnapshot is newer, and it is larger. And we use it to design and improve the way of inserting and rotating and finding, which can improve the efficient of searching for our function.)
*
    * *Code Locations: Defined in [AVLTree.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/AVLTree.java?ref_type=heads)*
    * *Reasons:*
        * Self-balancing Properties: The AVL tree maintains balance through rotations (`leftRotate` and `rightRotate` methods), ensuring O(log n) time complexity for search operations even as the database grows.
        * Search Optimization: The find method enables searching for reports by both date and problem type simultaneously, reducing query time for complex searches.
        * Each node stores a DocumentSnapshot, allowing direct access to Firestore documents without additional database queries once data is loaded.

2. *HashMap*
   * *Objective: Used for intelligent problem categorization and ranking based on user query frequency, improving the user experience by prioritizing commonly reported issues.*
   * *Code Locations*: 
    * Defined in [ReportFragment.java] as the static "order" HashMap
      - (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads#L62), 
      - initialization by `setTheOrder()`, recursive update based on parsed word by `changeValue()`, reset all values by `reSetOrder()`, finding highest-value entry by `bestString()`.
   * *Reasons:*
      * O(1) Access Time: Provides constant-time lookups and updates for problem type frequencies, regardless of the number of categories.
      * The `bestString` method uses the HashMap to efficiently find the most relevant problem types based on accumulated scores.
      * The `changeValue` method updates frequencies based on parsed user input, effectively implementing a simple machine learning approach that adapts to user preferences.
      * Stores only the problem types and their frequencies, avoiding redundant storage of the full problem descriptions.

3. *ArrayList and Array*
   * *Objective: Used for dynamic storage of problem types and search results, enabling flexible UI presentation and updates.*
   * *Code Locations*: 
    * Problem Type Management: [ReportFragment.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads#L121-130)
    * Data Results Management: [ReportFragment.Java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads#L61-106)
  * *Reasons:*
    * Dynamic Sizing: ArrayList's ability to grow and shrink makes it ideal for handling variable numbers of search results and problem reports.
    * Both structures provide efficient iteration, which is necessary for displaying problem types and search results in ListViews.

<hr>

### Design Patterns
     
1. *Singleton Pattern*
    * *Objective: Pay attention! This is not just FireStore. We use Singleton pattern to build this class to set our only one subject instance new FireStoreSubject instance in our Observer pattern and set its own getInstance() method for FireStoreSubject class we build. There are many other attributes like int checkout, and List<Context> listOfUIObserver.*
    * *Code Locations:
      - defined in [Class FireStoreSubject, methods getInstance()](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/FireStoreSubject.java?ref_type=heads#L91-93) 
      - and been getten instance in [Class HomepageActivity, line 45, 70] (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L45)<br>(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L70)
      - [Class UserPageActivity, line 33](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/UserPageActivity.java?ref_type=heads#L33) 
      - [Class SearchDataResultActivity, line 44](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads#L44) 
      - [Class DataPageActivity, line](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads#L54)
    * *How to use: We use Singleton pattern to build only one instance
       new FireStoreSubject() whose attribute's name is "instance". And in the classes of observer activities, they can use getInstance to get the only one subject they observe to become the observer of this subject.* 
    * *Reasons:*
        * Ensure that they observe the one subject but not the other.
        * Observers can be observe the correct subjuct and get the correct messages from the only subject.
        * Prevent the mess between observers and subject.
      

2. *Observer Pattern*
    * *Objective: Monitor and update the number of data in the database.*
    * *Code Locations: 
      - defined in [Class Observer, methods become()](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Observer.java?ref_type=heads) 
      - [Class FireStoreSubject, lines 1-96](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/FireStoreSubject.java?ref_type=heads) 
      - [Class Subject, lines 1-9](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Subject.java?ref_type=heads) 
      - [Class HomepageActivity, line 44-46, lines 68-80](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L44-46)<br>(https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L68-80) 
      - [Class UserPageActivity, line 32-34](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/UserPageActivity.java?ref_type=heads#L32-34) 
      - [Class SearchDataResultActivity, line 43-45](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads#L43-45) 
      - [Class DataPageActivity, line 53-55](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads#L53-55).
    * How to use: Set interface Observer and there are many Activities to implement this way become() to become the observers. And set interface Subject and FireStoreSubject to implement this. And in this class, there is only one subject FireStoreSubject intance = FireStoreSubject(). FireStoreSubject class can use its own attributes to saved the number of data in the FireStore and saved the every observer activity. And when the number of data in FireStore change, HomepageActivity can get its instance and use its method isChange() to judge and use sendMessage() to send every observer to show the toast on observer's context to remind that there is new problem submitted.
    * *Reasons:*
        * Remind user there are new problems submitted to pay attention to these problems when they go out.
        * Ensure that the change of database can be observe by every activity to show the toast.
        * Ensure that every activity observe the same subject and get the same change message.


3. *Factory Pattern*
    * *Objective: To deal with many situations of submitting problems.*
    * *Code Locations: 
      - defined in [Class ProblemFactory, methods creatProblem(String inTheList)](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/problem/ProblemFactory.java?ref_type=heads) 
      - [Problem, line 1-9](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/problem/Problem.java?ref_type=heads) 
      - [other .java file in the url package](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/tree/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/problem?ref_type=heads).
    * *How to use: we use the ProblemFactory to deal with every type of problem submitting and return the corresponding problem type, and every problem type has its own way to set its own ProblemProgress with its type and pictures correspondingly for the show in the TrackFragment.*
    * *Reasons:*
        * Make it convenient to return different instances types of problems.
        * Make code clearer and readable.
        * Implement the method creatProblemProgress() in every classes of problem types so that they can creat the ProblemProgress and set the corresponding pictures for themselves to show in the TrackFragment.

<hr>

### Parser

### <u>Grammar(s)</u>
*The grammar is designed to interpret user input for facility issue reporting, allowing users to describe problems with urban infrastructure and public facilities. This formal grammar helps categorize and structure user reports to ensure they are accurately classified before being processed by the reporting system.*(About the part used to design search function, here the codes and design thoughts of lab6 in this course were referred. But our content such as the Type in Token Class, grammar, Word attributes, the rules in tokenizer, many methods, implementing and so on are very different, what we design for our own search function. You can see our change and improve of them below.)

Production Rules:
```
<word> ::= <verb> | <attribute> | <noun>
<verb> ::= submit | broken | damage | blocked | occupied | failure | littering | disable | support | waste | cleaned | need | pruning | <word>
<attribute> ::= drinking | barrier-free | public | fire-fighting | pedestrian | green | urban | heating | traffic | not | up | emergency | <word>
<noun> ::= lamp | road | water | equipment | facilities | problem | points | telephone | booth | paths | space | drainage | system | elevator | sign | bus | station | fitness | electricity | light | handrail | toilet | noise | animal | surveillance | button | pollution | sidewalk | wifi
```

Advantages of this grammar design:

1. **Hierarchical Classification:** The grammar establishes a clear precedence hierarchy (verb > attribute > noun) that allows for intuitive classification of user reports.
2. **Recursive Flexibility:** By including `<word>` in the production rules, the grammar supports compound expressions and chained descriptions.
3. **Domain-Specific Vocabulary:** The terminal symbols are specifically chosen to cover common urban infrastructure and facility issues.
4. **Extensibility:** New terms can be easily added to each category without altering the fundamental grammar structure.
5. **User-Friendly Input:** The grammar accommodates natural language-like input, making the reporting process more intuitive for users.


### <u>Tokenizers and Parsers</u>

#### 1. Implementing the Tokenizer

**Purpose**

The tokenizer converts free-form text input from users into a structured sequence of tokens, categorizing each word according to predefined types (VERB, ATTRIBUTE, NOUN).

**Design Decisions**
- **Token Classification:** Implemented a comprehensive word-to-type mapping for urban facility reporting terminology.
- **Case Insensitivity:** Converts all input to lowercase for matching, allowing users to enter text naturally.
- **Context Integration:** Integrates with Android Context to provide immediate feedback through Toast messages.
- **Stream Processing:** Maintains state about the current position in the input and provides methods to advance through it.

**Implementation Details**
- **Token Structure:** Created a `Token` class with type enumeration (VERB, ATTRIBUTE, NOUN) and value.
- **Whitespace Handling:** Uses `split("\\s+")` to properly handle any amount of whitespace between words.
- **Vocabulary Recognition:** Implements predefined lists of terms for each token type through conditional checks: [Tokenizer.java] (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Tokenizer.java?ref_type=heads#L47-66)
- **Exception Handling:** Implements custom `IllegalTokenException` to handle unrecognized terms.
- **Buffer Management:** Uses string manipulation to update the buffer as tokens are processed: [Tokenizer.java] (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Tokenizer.java?ref_type=heads#L75-79)

#### 2. Implementing the Parser

**Purpose**

The parser takes tokenized input and builds a structured representation following the grammar rules, creating a hierarchical model of the reported issue.

**Design Decisions**
- **Recursive Descent Approach:** Implemented a top-down parsing technique that matches the grammar's hierarchical structure.
- **Type Hierarchy:** Created a class hierarchy with `Word` as the base class and `Verb`, `Attribute`, and `Noun` as specializations.
- **Precedence Enforcement:** Structured the parsing methods to enforce the defined precedence order(verb > attribute > noun).
- **Error Recovery:** Included mechanisms to handle and report parsing errors.

**Implementation Details**
- **Abstract Base Class:** Defined `Word` as an abstract class with common operations: [Word.java] (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Word.java?ref_type=heads#L1-18)
- **Concrete Implementations:** Created specialized classes (`Verb`, `Attribute`, `Noun`) that extend Word.
- **Parsing Methods:** Implemented separate methods for each non-terminal in the grammar: [Parser.java] (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Parser.java?ref_type=heads#L34-112)
- **Tree Construction:** Builds a tree of `Word` objects (and subclasses) that represents the parsed input structure.
- **Error Handling:** Created custom `IllegalProductionException` for parsing failures: [Parser.java] (https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Parser.java?ref_type=heads#L12-16)
- **Tree Evaluation:** The `evaluate()` method in each `Word` subclass allows for counting the number of terms in a parsed expression.

#### 3. Integration into the Application
The parser and tokenizer are integrated into the reporting functionality of the application:

- **User Input Capture:** Raw text from user input forms is fed into the tokenizer.
- **Parsing Process:** The tokenized input is parsed to create a structured representation of the report.
- **Error Feedback:** Users receive immediate feedback about invalid inputs through Toast messages.
- **Report Classification:** The parsed structure helps categorize and prioritize facility issues.

#### 4. Advantages of Current Implementation

- **Natural Language Processing:** The implementation allows users to report issues in a more natural way, without requiring rigid format adherence.
- **Modular Design:** The separation between tokenizer and parser follows good software engineering principles, allowing for independent testing and modification.
- **Robust Error Handling:** Custom exceptions and user feedback mechanisms improve the user experience when input doesn't conform to expectations.
- **Extensible Vocabulary:** The design makes it simple to add new terms to each category as needed.
- **Android Integration:** The implementation is fully integrated with Android's context system for seamless user interaction.
- **Object-Oriented Design:** The class hierarchy of Word and its subclasses provides a clean and maintainable structure that maps directly to the grammar's concepts.

#### 5. Potential Improvements

- **Learning Capabilities:** Implement a mechanism to learn and adapt to new terminology based on user input patterns.
Add fuzzy matching to handle minor spelling errors or variations.
- **Enhanced Error Recovery:** Implement more sophisticated error recovery strategies to handle partially valid inputs.
Provide more specific feedback about why certain inputs are invalid.
- **Multilingual Support:** Extend the grammar and tokenizer to support multiple languages for international deployment.
- **Performance Optimization:** (1)Add caching for frequently used tokens to improve parsing speed for common reports.
(2)Optimize token classification with more efficient data structures like hash maps instead of lengthy conditionals.



<hr>


## Implemented Features


### Basic Features
1. [LogIn]. The app support user login functionality using existing credentials. User registration (sign-up) is not required. (easy)
   * **Code:** 
     - [Class LoginActivity, methods  loginButton.setOnClickListener](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/LoginActivity.java?ref_type=heads) 
   * **Description of feature:**
     - This features integrates Firebase Authentication into the app to manage user authentication. This allows users to securely log in using their credentials, ensuring that only authenticated users can access the app's functionalities. Besides, when users attempt to log in with incorrect credentials, they will receive appropriate error notifications.   <br>
   * **Description of your implementation:**
        - Utilizes Firebase Authentication for email/password and Google Sign-In methods.
        - Includes error handling for invalid credentials.
        - Includes the two required test accounts for markers:
            1. Username: comp2100@anu.edu.au Password: comp2100
            2. Username: comp6442@anu.edu.au Password: comp6442
    <br><br>

2. [DataFiles]
   * **Code:**
     - [FireBaseFireStore](https://console.firebase.google.com/project/mygroupassignment-4c3bd/firestore/databases/-default-/data/~2FdataToSaved~2F03j254L6W2XF4CoZyVIn),
   * Description of feature: upload more than 2500 data into the FireBaseFireStore and its collection name is **"dataToSaved"**. You can see every problem submitted so far here with problem types, dates and locations. Also in the ReportFragment, every time we submit one problem, and it will be uploaded into the FireStore.
   * Link to the Firebase repo:(https://console.firebase.google.com/project/mygroupassignment-4c3bd/overview)
   <br><br>

3. [LoadShowData]
   * **Code:**
     - [Class DataPageActivity](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads).
   * **Description of feature:** 
     - Need to wait for a few seconds for it to load data.** We get the FireStore instance in this activity, and then get every DocumentSnapshot in it and add them into the list made for the DataPageActivity. You can see all datas in the activity. 
   <br><br>

4. [DataStream] Real-time Data Updates
   * **Code:**
     - [Class DataPageActivity](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads#L174-275)
       - `CountDownTimer(10_000, 10_000)`
     - [Class FireStoreSubject](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/FireStoreSubject.java?ref_type=heads#L38-60)
       - `isChange()`
       - `setCheckChange()`
     - [Class ReportFragment](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads)
     - [Class ProgressAdapterForData](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ProgressAdapterForData.java?ref_type=heads)
     - [Class AVLTree](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/AVLTree.java?ref_type=heads)
   * Description of feature:**
     - CountDownTimer in DataPageActivity pulls Firestore every 10 seconds.
     - When data returns, builds a fresh List<ProblemProgressForData>.
     - Adds each record to AVLTree so the search stays up-to-date.
   <br><br>

5. [Search] Problem Search Functionality
   * **Code:**
     - [Class ReportFragment](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads).  
     - [Class Tokenizer](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Tokenizer.java?ref_type=heads) 
     - [Class Parser](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Parser.java?ref_type=heads) 
     - [Class Word](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Word.java?ref_type=heads) 
     - [Class Verb](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Verb.java?ref_type=heads)  
     - [Class Attribute](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Attribute.java?ref_type=heads) 
     - [Class Noun](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/logic/Noun.java?ref_type=heads)
   * Description of feature: (**Note: Here we just talk about this fuction roughly. There are more details of how token and tokenizer, parser work above. And we show the whole grammar in the report Parser grammmar above**) 
     - we design our own token, tokenizer and parser. And the code of lab6 in this course was referred. We set three type in Token class VERB, ATTRIBUTE, and NOUN. 
     - In Tokenizer, we break the whole input into every single word by the space. And we set the rules in the next() method in Tokenizer that it meets words string and they will set the currentToken with corresponding type and String token. 
     - If it meets an word not obey the rules, it will show the toast to remind user there is no this type, they should change a way to input content and search. And, in the parser, and this class can get the tokenizer and parse tokenizer and return the corresponding words.

   
   <br>
   And then these classes are used in the ReportFragment. In the ReportFragment, we get the content user input into the search badge and then we use this content to build a new Tokenizer, and then use it to make a new Parser, then we use parseWord() to parse this Parser and get Word. Then we input this into a method changeValue() to give every item in the list a weight, and use bestString() method to select the best item to add to the list. The weight they have more, they will be added into the list early. And it will filter the item that has weight 0.

   <br>


6. [UXUI] Consistent UI Design
   * Code to the Data File [layout](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/tree/main/app/src/main/res/layout?ref_type=heads)
   * Description of feature: We set the UI for every activity and fragment. We use the colors we choose cannily and we set the position of each part very carefully. We use the listview, fragment, menu, icon, and cardview and so on to make the UI more beautiful.
   <br>


7. [UIFeedback] User Action Feedback
    * **Code:** Various activities:
      - [LoginActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/LoginActivity.java?ref_type=heads#L82-95)
      - [LoginActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/LoginActivity.java?ref_type=heads#L111-116)
      - [DataPageActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads#L152-158)
      - [RegisterActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/RegisterActivity.java?ref_type=heads#L85-114)
      - [ReportFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads#L342-390)
    * **Description of feature:** Provides clear and informative feedback for all user actions.
    * **Description of implementation:**
        - Uses Toast messages in multiple user flows (search, login, registration), to deliver instant, lightweight feedback.
        - Provides error messages with suggested actions for error recovery.(e.g. “Must select problem and time”, “Incorrect email or password”)
        - Shows validation errors (e.g. “Must select problem and time”, “Incorrect email or password”), let users know exactly what to fix
        - Confirms successful actions (“Login successful”, “Registration successful”) to reassure users the operation completed.


### Custom Features
Feature Category: Creating Processes
1. [Process] The app must implement a sequence of actions or steps (at least three) to follow up on a process relevant to the app's theme. (hard)<br>
   1. **Step 1:**<br>
     *Tap the map and confirm the spot of the issue*
     * Code:[MapFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/MapFragment.java?ref_type=heads#L76-129)
      - Method:
        - (onMapReady(GoogleMap))
        - (map.setOnMapClickListener)
        - (infoWindowClickListener)
     - infoWindowClickListener saves the coordinates to latLng, 
      puts a formatted string in locationNow, pushes the point into listOfLatinToRecord, and navigates to ReportFragment (replace(R.id.fragment_container, new ReportFragment())) while updating the bottom-nav selection.  
     - The location is now locked. The system carries the coordinates to the 
      next step and automatically switches to the “Report Problem” screen.

  2. **Step 2:**<br>
   *Pick a problem type and send the report*
     * Code:[ReportFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads#L260-320)
       - Method:
         - (onCreateView(…))  
         - (listView.setOnItemClickListener(…))
     * The listener:
      1. Verifies a location exists (location.getText());
      2. Builds a Problem object via ProblemFactory.creatProblem(inTheList);
      3. Calls problem.creatProblemProgress() and adds it to TrackFragment.listOfProblem;
      4. Saves Time / Location / Problem to Firestore (dataBase.collection("dataToSaved").add(...));
      5. Switches to TrackFragment (bottomNavigationView.setSelectedItemId(R.id.nav_track)) and shows a success Toast.
      - A banner pops up saying “Report submitted.” At the same time, the app 
        sends location + problem type + timestamp to the cloud and automatically navigates to “Progress Tracking.”

  3. **Step 3:** <br>
   *Watch status updates for submitted issues*
     * Code:[TrackFragment.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/TrackFragment.java?ref_type=heads#L61-89)
       - Method:
         - (onCreateView(…))
     - As soon as the fragment appears the user sees a list of ProblemProgress cards. 
       When Firestore pushes updates (via FireStoreSubject), the adapter is refreshed so status, timestamps and icons stay current.  
     - Any change in status is shown instantly, so you can monitor progress in real time.  

   4. **Step 4:**  
     *Search past reports* 
      * Code:[DataPageActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/DataPageActivity.java?ref_type=heads#L141-160)
        - Method:
          - (searchButton.setOnClickListener(…))
          - (onCreate(…))
      * Code:[SearchDataResultActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/SearchDataResultActivity.java?ref_type=heads#L39-47)
        - Method:  
          - (onCreate(…)) 
      - Lets users follow up on earlier maintenance issues
      - The app also lists previous reports that match your query, making  
        it easy to review how similar issues were handled in the past.  


*The interaction path implemented above contains three tightly-coupled, theme-relevant actions—location selection → problem submission → progress tracking—all driven by dedicated methods in their respective classes. Each method hands control (and data) to the next step, forming the required multi-step process the assignment calls for.*



2. [Process-Vis]. Set a ProgressBar to visualize the process of problem solving process (medium)
    * Code: [Class TrackFragment, listView.setAdapter(progressAdapter)](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/TrackFragment.java?ref_type=heads#L81-87) 
            [Class ProblemProgress, ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress2)](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ProgressAdapter.java?ref_type=heads#L48-88)
    * Description of your implementation: 
    * we use the progress bar to simulate the track of the process. 
      - At the beginning, the problem is in the status of dispatching task. And you can see it on the right of the problem name. 
      - If the the progress bar has run for third one progress, it means that the problem finishes dispatching. 
      - There is someone who accepts this task. So on the next two third progress. The problem gets into the status of under processing, 
      - which means that there are someone is trying to fix the problem After that worker fixes that problem, 
      - the progress bar is filled up and the  problem gets into the status of solved.
      <br>


3. [Search-Filter]. Set an AutoCompleteTextView in the ReportFragment page. You can choose the options to filter and sort the result returned from searching.(easy)
    * Code: [Class ReportFragment, filter.setOnItemClickListener](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/fragments/ReportFragment.java?ref_type=heads#L198-266)
    * Description of your implementation: 
    * On the basic function of searching, if we choose the option "damage and ascending" in the filter AutoCompleteTextView badge. 
      - The result of searching will be filtered. The problem type with "damage" can be retained, and others will be removed. 
      - And the problem type will be sorted in ascending alphabetical order. If you choose "damage and descending", the problem will be filterd in the same way as the former. 
      - But the problem retained will be sorted as in descending alphabetical. Anyway, if user doesn't choose anything in this AutoCompleteTextView badge and you click the button "GO" beside it, 
      - the screen will show a toast to tell the user that you need to select one type in it. And if the user chooses the wrong type, the user can click the clear button, 
      - which can remove the text in two badges on the screen and the list also will turn to the original status.<br>
      <br>


4. [Data-Profile] include a Profile Page for users (or any relevant entity within your app's theme) that displays an image (easy) 
   * Code:
   * [res/menu/user_icon.xml](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/res/menu/user_icon.xml?ref_type=heads)
     - The drawable user_icon.png is bound to the toolbar menu item at compile 
     time, guaranteeing an image is shown in the UI. 
     - Automatic display: When setContentView() loads the layout in 
     UserPageActivity.onCreate(), the image is rendered immediately—no extra Java code required.
   * Code:
   * [HomepageActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L115-118)
     - Method:
       - (onCreateOptionsMenu())
   - inflates (user_icon.xml)  
   - When the activity starts, Android renders the user silhouette image in 
     the top-right corner of the toolbar, satisfying the “display a media file” clause.
   * Code:
   * [HomepageActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/HomepageActivity.java?ref_type=heads#L122-134)
   * [UserPageActivity.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/main/java/com/example/groupproject_25s1/softwareconstruction/ui/UserPageActivity.java?ref_type=heads)
     - Method:
       - (onOptionsItemSelected())
   - Image also acts as navigation. Tapping the image opens UserPageActivity, 
     linking the media element to profile functionality.

*The user_icon.png drawable is a media asset permanently visible to every user (not merely loaded later via code). 
 Its declaration in user_icon.xml and inflation in HomepageActivity ensure the app always includes a profile-related page entry point that visibly displays an image, 
 fully meeting the [Data-Profile] specification.*



5. [UI-Test] The app must include comprehensive UI tests using Espresso (hard)
   * Code: [DataPageActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/DataPageActivityTest.java?ref_type=heads)
   * Test: 
     - *testSearchBasicFlow():*
       - Types a date and problem type → taps Search → checks  
       that the resulting card shows the same problem text
     - *testSearchMissingField():*    
       - Intended to leave either the date or the problem blank, 
       tap Search, and assert that the activity shows a Toast like “Must select problem and time”
     - *testClearButtonResetsFields():*    
       - Convenience actions: the "Clear" button's ability to  
       wipe both inputs in one tap.    
   * Code: [HomePageActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/HomepageActivityTest.java?ref_type=heads)
   * Test: 
     - *testInitialFragmentIsMap():*
       - Confirms that the MapFragment is shown immediately  
       after HomepageActivity starts and that the toolbar (or tab label) reads "Home".
     - *testNavigateToReport():* 
       - Taps the Report icon in the bottom navigation bar and  
       checks that the fragment's Search button is present, proving the Report screen is rendered.
     - *testNavigateToMap():*    
       - Selects the Home / Map tab and verifies the map view is 
       displayed again.
     - *testNavigateBackToMap():*
       - Goes Track → Home and checks both the "Home" title and 
       the map view, proving that sequential switches restore the correct fragment. 
     - *testToolbarTitleChanges():*
       - Rapidly switches Report → Track → Home and checks that 
       the toolbar title updates to "Report", "Track", and "Home" in turn, ensuring visual context cues stay in sync with navigation.
* Code: [LoginActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/LoginActivityTest.java?ref_type=heads)
   * Test: 
     - *testLoginButtonInitiallyDisabled()*
       - Checks that R.id.loginButton is not enabled 
     - *testLoginButtonEnabledAfterInput()*
       - Verifies that R.id.loginButton is now enabled (matches 
       (isEnabled())). This confirms form validation logic turns the button on only after both fields contain text.
     - *testSuccessfulLoginLaunchesHomepage()* 
       - Uses Espresso-Intents intended(hasComponent 
       (HomepageActivity.class.getName())) to assert that an Intent targeting HomepageActivity was fired, proving the activity navigates to the home screen when login succeeds.
   * Code: [LogoutTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/LogoutTest.java?ref_type=heads)
   * Test:
     - *logoutButton_redirectsToLoginActivity()*
       - Test that after clicking the "Logout" button, the screen 
       navigates to LoginActivity
   * Code: [MapFragmentTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/MapFragmentTest.java?ref_type=heads)
   * Test:
     - *testMapFragmentLoads()*
       - Launches HomepageActivity, checks that the MapFragment's 
       map view is rendered and visible to the user.
     - *testMapClickAddsMarker()* 
       - Simulates a single tap on the map; currentMarker is not 
       null and has a valid LatLng position, proving a red pin is dropped at the tapped location.
     - *testMarkerShowsInfoWindow()*  
       - After adding a marker (via the same tap action), calls 
       marker.showInfoWindow() and confirms: 1. the info window becomes visible, 2. the title text equals “Selected Location”.
   * Code: [RegisterActivityTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/RegisterActivityTest.java?ref_type=heads)
   * Test:
     - *testInitialButtonState()* 
       - Immediately after the screen loads the Register button is disabled,
       proving the form enforces “non-empty fields” before it can be tapped.
     - *testPasswordMismatch()*  
       - Types a valid e-mail, two different passwords, and asserts the button stays disabled; 
       the UI correctly detects that the two passwords don't match.
     - *testLoadingProgressBarVisibility()*  
       - Fills out matching e-mail + password fields, taps Register, 
       and verifies the loading progress bar appears, showing the user that account creation is underway.
   * Code: [ReportFragmentTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/androidTest/java/com/example/groupproject_25s1/ReportFragmentTest.java?ref_type=heads)
   * Test:
     - *testFragmentLaunchesSuccessfully()*
       - the fragment can be instantiated without crashing,the 
       test passes 
     - *testSearchWithValidInputFiltersList()*  
       - Verifies that a list item whose text is “Submit lamp 
       broken” is displayed, proving that the search filter returns the expected result.  
     - *testUIComponentsDisplayed()*
       - Confirms that the following views are visible:
         - R.id.search_badge (search text box)
         - R.id.search_button (search icon)
         - R.id.list_view_problem1 (problem list)
         - R.id.location (location label)

<hr>

### Surprise Feature

*Instructions:*
-  "Surprise feature is not implemented"

<br> <hr>


## Testing Summary

1. Tests for AVL Tree Data Structure
    - Code: [AVLTreeTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/AVLTreeTest.java?ref_type=heads)
    - *Number of test cases: 13*
    - *Types of tests created and descriptions:*
        - Insertion & search tests (insert records and find 
          them; verify insert(null) throws IllegalArgumentException)
        - Height & balance factor tests (check height on an empty tree and height + balance factor after inserting  a single node)
        - Rotation tests (verify correct re-balancing for RR, 
          LL, LR, and RL scenarios)
        - Helper method tests (ensure isLarger and 
          isLarger2 yield consistent, correct ordering results)
        - Edge-case find tests (ensure find on an empty tree or 
          with null inputs does not alter the result list)
        - Edge case tests (inserting null, deleting from empty 
          tree)


2. Tests for Problem Factory mapping
    - [ProblemFactoryTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/ProblemFactoryTest.java?ref_type=heads)
    - *Number of test cases: 11*
    - *Types of tests created and descriptions:*
      - Valid-problem creation tests: 9 path ccases that pass a recognised request string and assert the factory returns the correct subclass instance:
         - Submit lamp broken → LampBroken
         - Submit fire-fighting facilities → 
           FireFightingFacilities
         - Submit handrail damage → HandrailDamage
         - Submit bus station damage → BusStationDamage
         - Submit water pollution → WaterPollution
         - Submit road problem → RoadProblem
         - Submit fitness equipment damage → 
           FitnessEquipmentDamage
         - Submit barrier-free facilities damage → 
           BarrierFreeFacilitiesDamage
         - Submit public wifi damage → PublicWifiDamage
      - Unknown-string test: supplies an unrecognised 
        description ( “Submit something else” ) and asserts the factory returns null, proving graceful handling of unsupported inputs.
      - Null-input test: calls creatProblem(null) to confirm  
        the factory’s behaviour with null (edge-case coverage; implementation may throw an exception or simply return null, depending on design).


3. Tests for Parser (token → AST builder)
   - [ParserTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/ParserTest.java?ref_type=heads)
   - *Number of test cases: 14*
   - *Types of tests created and descriptions:*
     - Error-handling test: verifies parseNoun returns null  
       when the current token is a verb (wrong type)
     - Single-token parsing tests: parse a lone verb,  
       attribute, or noun and assert the correct Word subclass instance
     - Chained-token parsing tests: handle sequences of the  
       same category (multiple verbs, multiple attributes, multiple nouns) and confirm proper left-to-right nesting
     - Mixed-sequence parsing tests: check combinations across 
       categories (verb + noun, attribute + verb, verb + attribute + noun, and a deep nested structure) to ensure hierarchical parsing logic works
     - Case-insensitivity test: confirm that mixed-case input 
       strings are parsed identically to lower-case ones
     - Whitespace-robustness tests: accept an “empty” string 
       containing only whitespace and tolerate multiple consecutive spaces between tokens without affecting the resulting parse tree


4. Tests for Tokenizer
  - [TokenizerTest.java](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/app/src/test/java/com/example/groupproject_25s1/TokenizerTest.java?ref_type=heads)
  - *Number of test cases: 11*
  - *Types of tests created and descriptions:*
    - Category classification tests: supply strings containing 
      only verbs, only attributes, or only nouns and assert current() returns the correct token type.
    - Empty-input test: an empty string ("") should make 
      current() return null.
    - Cursor advancement & end-of-stream tests: call next() 
      repeatedly to ensure the cursor moves correctly and hasNext() becomes false at the end.
    - Multi-token sequence tests: verify that a mixed sequence 
      (e.g., “verb noun attribute noun”) is tokenised in the right order and categories.
    - Input-resilience tests: ignore extra spaces and treat 
      upper/lower-case spellings as the same token.
    - Duplicate token tests: feed repeated words (e.g: “road 
      road”) and confirm two equivalent token objects are produced in sequence.
<br> <hr>



## Summary of Known Errors and Bugs

*[Where are the known errors and bugs? What consequences might they lead to?]*
*List all the known errors and bugs here. If we find bugs/errors that your team does not know of, it shows that your testing is not thorough.*

*Here is an example:*

1. *Bug 1:*
    - *The logic and code is no problem. But if the internet is not good(this is a very low-probability event), after you submit a new problem in application, there will be a toast appear repeatedly. <br><br>No good WIFI will influence the obeserver pattern. Because the observers should observe the instance of FireStoreSubject to see whether the number of data in the database change. If the Wifi is not good, the number of data in FireStore cannot update fast and load to the attribute int checkChange. <br><br>This attribute is used to store the number of data in FireStore now so that if the number of data change in the future, it can be different from it and tell the observer change happen and then show the toast. But after telling of the change, it needs to get the number of data from the database and change to the same to stop showing the toast. <br><br>So if the checkChange cannot update to the same of new number of data in database quickly by good Wifi, they will keep different and show the toast repeatedly.*
    - *Also please not to click the return button on the left top in the Map, Report, and Track pages(other pages is all right). This will cause that you exit the application and you should login again. And after you login in this situation, the toast after you submit the problem will show repeatedly.*

<br> <hr>


## Team Management

### Meeting Minutes

- [Team Meeting 1](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/items/meeting-minutes1.md?ref_type=heads)
- [Team Meeting 2](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/items/meeting-minutes2.md?ref_type=heads)
- [Team Meeting 3](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/items/meeting-minutes3.md?ref_type=heads)
- [Team Meeting 4](https://gitlab.cecs.anu.edu.au/u7897224/gp-25s1/-/blob/main/items/meeting-minutes4.md?ref_type=heads)


<hr>



