**What is this?**

This app allows you to create a workout plan.
It runs locally in your browser.

**💻 How to install**
1) Make sure you've got ``docker`` installed. Check by running ``docker --version`` in the console.
If you're on Windows and thus using Docker Desktop, launch Docker Desktop.
2) In the root directory, run ``docker compose up``
3) This will start the app under localhost:8080. You can visit the app in your browser by navigating to ``localhost:8080``
 
**👍 How to use**

The homepage (``localhost:8080``) lists all available workout plans. By default, one workoutplan ('PPLS') is already added.

You can create, view/edit and delete plans. There's no undo-redo!

Remember to save your changes by clicking the *Save* button.

**📆 Structure of a training plan**

Training plans in this app consist of training units which consist of training days, allowing you to group days together.

You can change the order of days within a unit via drag-and-drop but you cannot change the order of the units.

**💪 Exercises**

When adding an exercise to a day, you get to choose the following parameters:
1) The style of set:
   1) regular straight sets
   2) Rep match set, where you perform one set and then keep pushing until you've reached a certain rep goal
   3) Super set, where you perform multiple exercises after each other
2) The exercise. The app offers a range of calisthenics and free weight exercises.
3) The number of sets for straight sets and super sets.
4) The style of progress for when you come back to this training day:
   1) add kilos
   2) add reps
   3) add seconds

You can reorder the exercises in a day via drag-and-drop.

**🖥️ The API**

The app exposes an API at ``localhost:8080/api``. The following actions are possible:

- add another instance of PPLS to the database: ``/api/add_ppls``.
- Delete a plan by name: ``/api/del_plan_name/{name}``
- Delete a plan by ID: ``/api/del_plan_id/{id}``
- List all plans: ``/api/listplans``
- Fetch a plan: ``/api/plans/{mesoID}/{microN}/{unitN}/{dayN}``
- Fetch an exercise: ``/api/exercises/{name}``
- Fetch a set style: ``/api/technique/{technique}``
- Fetch a progress style: ``/api/progress/{progress}``
- Save a plan (put): ``/api/savemeso``
- Initialize the DB (should not be necessary): ``/api/putMusclesAndExes`` 