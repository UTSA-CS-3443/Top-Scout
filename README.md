<h1>
  <img src="src/main/resources/edu/utsa/cs3443/topscout/images/boy_scout_logo.png" alt="Logo" width="55" height="55" align="center">
  Top Scout
</h1>
Project Repo for The Doers

## Description
***Top Scout*** is a project management application designed for Boy Scouts beginning their journey towards becoming an Eagle Scout! Our app acts as a guide for the Eagle Scout workbook, which contains a number of documents that a scout is required to complete before ranking up to Eagle. With Top Scout, scouts can keep all of these documents in one organized virtual space that visually tracks their progress as they continue working on tasks. 

The idea and motivation for this kind of app comes from our own teammate Simon's experience as a Boy Scout. He found that managing all of the documents and tasks that are required working through the Eagle workbook became a real challenge. Now, thanks to Top Scout, scouts can easily view and manage their organized documents and make their way to the Eagle rank!


## Installation

### Requirements
- Java JDK 21 or newer
- Internet access the first time you run the app. The included Maven wrapper downloads Maven, JavaFX, and Gson on the first run. After that it works offline.
- Git (only if you are cloning)

No other files or setup are needed. Maven is included in the repo.

### Get the code
Clone the repo:
```bash
git clone https://github.com/UTSA-CS-3443/Top-Scout.git
cd Top-Scout
```
Or download the zip from GitHub (Code > Download ZIP), unzip it, and open a terminal in the unzipped folder.

### Run the app
Mac or Linux:
```bash
./mvnw clean javafx:run
```
Windows:
```bash
mvnw.cmd clean javafx:run
```
If Mac or Linux says "permission denied", run `sh mvnw clean javafx:run` instead (zip downloads can lose the file's execute permission).

The first run takes a minute while the dependencies download. The Top Scout home screen opens when it is done.

### Using the app
1. Click **New Project** and name your Eagle project.
2. Open each Proposal task and fill in your answers. Dates are written MM/DD/YYYY (for example 03/07/2026).
3. Press the back arrow or the home button to save. A task's progress circle fills when all of its required fields are filled in.

### Where your data is saved
Each project is saved as its own file on your computer, in a hidden folder in your home directory: `~/.topscout/projects/` (on Windows, `C:\Users\<your name>\.topscout\projects\`). The folder is created the first time you create a project. To start fresh, delete a project from the home screen or delete that folder.

## UML Diagram
[Top Scout UML Diagram (PDF)](https://drive.google.com/file/d/1zNFish5DBugjZvJedywDZnyipdnOx2ff/view?usp=sharing)

## Video Demonstration
[Top Scout Demo](https://drive.google.com/file/d/1gp7wmvM8BYxGdNJVx901RJadCeNVd5Wq/view?usp=drive_link)


## Known Issues
- This version covers The Proposal stage of the Eagle workbook only (Contact Information, Project Description and Benefit, Supplies and Cost, Logistics and Safety, and Project Notes). The Before The Project and After The Project stages are not included.
- Projects are saved only on the computer where they were created. There is no sync or backup between computers.
- While building, Maven may print a warning about the module name ending in digits. It is harmless and the app runs normally.
- We know of no other issues.


## Contributors
- [Alanis Stewart](https://github.com/msmorissette)
- [Izabella Belman](https://github.com/izabellabelman)
- [Simon Schoppe](https://github.com/Simon-education)
- [Victoria Johnson](https://github.com/victoriamjohnson)
